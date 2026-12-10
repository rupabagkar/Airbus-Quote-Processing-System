package com.airbusquoteprocessingsystem.api.support;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** The story's own rules on records: a list's Filter Values, and actions on one record. */
public final class StoryRules {
  private StoryRules() {}

  /**
   * The story's own Filter Values (storyListFilters.mjs): [{ param, values: { value: rule } }]. A value
   * whose rule is "all" keeps every row; a span keeps the rows whose date field is in it (from the start
   * of today to n units ahead, or the n units before now for a "last" value); a category keeps the rows
   * whose field holds its words (a stem match: "approvals" ~ "Approval" ~ "approved"). A value with no
   * rule is matched as text. Several values sent comma-separated keep a row any of them keeps.
   */
  public static List<Map<String, Object>> byStoryFilters(List<Map<String, Object>> rows, Object filters, Map<String, String> query) {
    if (rows == null || filters == null || query == null) return rows;
    List<Map<String, Object>> out = rows;
    for (Map<String, Object> filter : ContractData.list(filters)) {
      String sent = query.get(String.valueOf(filter.get("param")));
      // a list named for a group always applies its own value
      if ((sent == null || sent.isBlank()) && filter.get("fixed") != null) sent = String.valueOf(filter.get("fixed"));
      if (sent == null || sent.isBlank()) continue;
      Map<String, Object> values = ContractData.map(filter.get("values"));
      String lower = sent.trim().toLowerCase(Locale.ROOT);
      List<String> chosen = new ArrayList<>();
      if (values.containsKey(lower)) chosen.add(lower);
      else for (String part : lower.split(",")) if (!part.isBlank()) chosen.add(part.trim());
      boolean all = false;
      for (String c : chosen) if (values.get(c) != null && Boolean.TRUE.equals(ContractData.map(values.get(c)).get("all"))) all = true;
      if (all) continue;
      List<Map<String, Object>> kept = new ArrayList<>();
      for (Map<String, Object> row : out) {
        // a group's rule cannot judge a record without its field (a sub-list's own sample rows): kept
        if (filter.get("fixed") != null && unjudged(row, values, chosen)) { kept.add(row); continue; }
        for (String c : chosen) {
          if (keepsStoryValue(row, values.get(c) == null ? null : ContractData.map(values.get(c)), c)) { kept.add(row); break; }
        }
      }
      out = kept;
    }
    return out;
  }

  private static boolean unjudged(Map<String, Object> row, Map<String, Object> values, List<String> chosen) {
    for (String c : chosen) {
      Object field = values.get(c) == null ? null : ContractData.map(values.get(c)).get("field");
      if (field == null || row.containsKey(String.valueOf(field))) return false;
    }
    return !chosen.isEmpty();
  }

  /** Whether the request sends a value for any of the story's filters (a page is then cut after them). */
  public static boolean storyFilterAsked(Object filters, Map<String, String> query) {
    if (filters == null || query == null) return false;
    for (Map<String, Object> f : ContractData.list(filters)) {
      String sent = query.get(String.valueOf(f.get("param")));
      if (sent != null && !sent.isBlank()) return true;
      if (f.get("fixed") != null) return true;
    }
    return false;
  }

  /** The query without these parameters (the store never matches a story filter's value as a field). */
  public static Map<String, String> withoutParams(Map<String, String> query, List<String> params) {
    if (query == null || params == null || params.isEmpty()) return query;
    Map<String, String> out = new LinkedHashMap<>(query);
    for (String p : params) out.remove(p);
    return out;
  }

  private static boolean keepsStoryValue(Map<String, Object> row, Map<String, Object> rule, String text) {
    if (rule == null) {
      StringBuilder all = new StringBuilder();
      for (Object v : row.values()) all.append(v == null ? "" : String.valueOf(v)).append(' ');
      String joined = all.toString().toLowerCase(Locale.ROOT);
      for (String t : text.split("\\s+")) if (!t.isEmpty() && !joined.contains(t)) return false;
      return true;
    }
    Object value = row.get(String.valueOf(rule.get("field")));
    if (rule.get("span") != null) {
      Map<String, Object> span = ContractData.map(rule.get("span"));
      Instant at = instantOf(value);
      if (at == null) return false;
      long n = span.get("n") instanceof Number num ? num.longValue() : 0;
      String unit = String.valueOf(span.get("unit"));
      Instant now = Instant.now();
      if (Boolean.TRUE.equals(span.get("back"))) return !at.isBefore(shift(now, -n, unit)) && !at.isAfter(now);
      Instant today = now.truncatedTo(java.time.temporal.ChronoUnit.DAYS);
      return !at.isBefore(today) && !at.isAfter(shift(now, n, unit));
    }
    List<String> own = new ArrayList<>();
    for (String w : String.valueOf(value == null ? "" : value).replaceAll("([a-z0-9])([A-Z])", "$1 $2").toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
      if (!w.isEmpty()) own.add(filterStem(w));
    }
    // a narrower value's records ("Non-RFQ" when "RFQ" is asked) are not this value's
    if (rule.get("not") instanceof Collection<?> narrower) {
      for (Object n : narrower) if (n instanceof Collection<?> group && !group.isEmpty() && holdsStems(own, group)) return false;
    }
    Object stems = rule.get("stems");
    if (!(stems instanceof Collection<?> list)) return false;
    return holdsStems(own, list);
  }

  private static boolean holdsStems(List<String> own, Collection<?> stems) {
    for (Object s : stems) {
      String want = String.valueOf(s);
      boolean found = false;
      for (String w : own) {
        if (Math.min(w.length(), want.length()) >= 4 ? (w.startsWith(want) || want.startsWith(w)) : w.equals(want)) { found = true; break; }
      }
      if (!found) return false;
    }
    return true;
  }

  private static final String[] STEM_SUFFIXES = { "ations", "ation", "ions", "ion", "ings", "ing", "als", "al", "ed", "es", "s" };

  static String filterStem(String word) {
    for (String suffix : STEM_SUFFIXES) {
      if (word.endsWith(suffix) && word.length() - suffix.length() >= 4) return word.substring(0, word.length() - suffix.length());
    }
    return word;
  }

  private static Instant shift(Instant from, long n, String unit) {
    java.time.ZonedDateTime z = from.atZone(java.time.ZoneOffset.UTC);
    return switch (unit) {
      case "hour" -> from.plusSeconds(n * 3600);
      case "week" -> from.plusSeconds(n * 7 * 86400);
      case "month" -> z.plusMonths(n).toInstant();
      case "year" -> z.plusYears(n).toInstant();
      default -> from.plusSeconds(n * 86400);
    };
  }

  /** A stored date or date-time as an instant (a date alone is its start, UTC); null when it is neither. */
  static Instant instantOf(Object value) {
    String s = value == null ? "" : String.valueOf(value).trim();
    try {
      if (s.matches("\\d{4}-\\d{2}-\\d{2}")) return LocalDate.parse(s).atStartOfDay(java.time.ZoneOffset.UTC).toInstant();
      if (s.matches("\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(:\\d{2}(\\.\\d+)?)?")) return LocalDateTime.parse(s).toInstant(java.time.ZoneOffset.UTC);
      if (s.matches("\\d{4}-\\d{2}-\\d{2}T.+")) return java.time.OffsetDateTime.parse(s).toInstant();
    } catch (java.time.DateTimeException e) {
      return null;
    }
    return null;
  }

  /**
   * An action on one record (POST /{resource}/{id}/<action>, storyRecordActions.mjs): the record of the id
   * (by its id, else by the field the path names; while the table holds none, the sample its read by id
   * answers, stored), the request's fields onto it, its status the state the request's choice stands for,
   * its moments now, its actors the request's (else "System"); a record of the action added to the table the
   * story writes it to; the answer the response's fields from the record. No record: "not found" (404).
   */
  public static Map<String, Object> recordAction(Store store, String id, Map<String, Object> body, Map<String, Object> spec,
      Map<String, Object> sample, List<Map<String, Object>> lookups, Store audit, String label) {
    String keyField = String.valueOf(spec.get("keyField"));
    Map<String, Object> existing = id == null ? null : store.findById(id);
    if (existing == null && id != null) existing = store.findByField(keyField, id);
    // the table's sample rows (seed data) are its records once anything acts on them: the id may be one of them
    if (existing == null && id != null && spec.get("table") != null && store.mockWhenEmpty() && store.findAll(Map.of()).isEmpty()) {
      SampleData.storeInto(store, String.valueOf(spec.get("table")));
      existing = store.findById(id);
      if (existing == null) existing = store.findByField(keyField, id);
    }
    // (an id the design's rows show is a sample record too, once others are stored)
    if (existing == null && id != null && sample != null && !sample.isEmpty() && store.mockWhenEmpty()
        && (store.findAll(Map.of()).isEmpty() || !DesignData.lookup(lookups == null ? List.of() : lookups, id).isEmpty())) {
      Map<String, Object> seed = new LinkedHashMap<>(sample);
      seed.putAll(DesignData.lookup(lookups == null ? List.of() : lookups, id));
      seed.remove("id");
      seed.put(keyField, id);
      existing = store.create(seed);
    }
    if (existing == null) return ApiResults.fail(label + " not found");
    Map<String, Object> in = body == null ? Map.of() : body;
    String now = Instant.now().toString();
    Map<String, Object> change = new LinkedHashMap<>();
    for (String f : ContractData.strings(spec.get("allowed"))) if (sent(in, f) != null) change.put(f, in.get(f));
    Map<String, Object> status = ContractData.map(spec.get("status"));
    Object choice = status.get("choiceField") == null ? null : sent(in, String.valueOf(status.get("choiceField")));
    String state = null;
    if (!status.isEmpty()) {
      Map<String, Object> map = ContractData.map(status.get("map"));
      String key = choice == null ? "" : String.valueOf(choice).trim().toLowerCase(Locale.ROOT);
      state = map.get(key) != null ? String.valueOf(map.get(key)) : (status.get("fixed") == null ? null : String.valueOf(status.get("fixed")));
      if (state != null) for (String f : ContractData.strings(status.get("fields"))) change.put(f, state);
    }
    for (String f : ContractData.strings(spec.get("now"))) change.put(f, now);
    for (Map<String, Object> a : ContractData.list(spec.get("actors"))) {
      Object from = a.get("from") == null ? null : sent(in, String.valueOf(a.get("from")));
      change.put(String.valueOf(a.get("field")), from != null ? from : "System");
    }
    // the stated window ("within 15 minutes"): its yes / no field, from the record's first start moment
    Map<String, Object> window = ContractData.map(spec.get("window"));
    if (window.get("field") != null && window.get("ms") instanceof Number ms) {
      Map<String, Object> rec = new LinkedHashMap<>(existing);
      rec.putAll(change);
      long nowMs = Instant.parse(now).toEpochMilli();
      Long start = null;
      for (String f : ContractData.strings(window.get("start"))) { start = momentOf(rec.get(f), nowMs); if (start != null) break; }
      if (start != null) change.put(String.valueOf(window.get("field")), nowMs - start <= ms.longValue());
    }
    // the rows a read under the record lists (storyRecordActions.mjs actionRowsSpec): the stated state on each
    // but the excluded ones; the response's counts from what was done
    Map<String, Object> rowsSpec = ContractData.map(spec.get("rows"));
    if (!rowsSpec.isEmpty()) {
      String storedAs = String.valueOf(rowsSpec.get("storedAs"));
      String field = String.valueOf(rowsSpec.get("statusField"));
      String newState = String.valueOf(rowsSpec.get("state"));
      List<String> left = new ArrayList<>();
      for (String v : ContractData.strings(rowsSpec.get("exclude"))) left.add(v.trim().toLowerCase(Locale.ROOT));
      List<Map<String, Object>> kept = existing.get(storedAs) instanceof List<?> ? ContractData.list(existing.get(storedAs)) : ContractData.list(rowsSpec.get("sample"));
      List<Map<String, Object>> rows = new ArrayList<>();
      int changed = 0;
      int skipped = 0;
      for (Map<String, Object> row : kept) {
        String v = row.get(field) == null ? "" : String.valueOf(row.get(field)).trim().toLowerCase(Locale.ROOT);
        Map<String, Object> copy = new LinkedHashMap<>(row);
        if (left.contains(v)) skipped++;
        else if (!v.equals(newState.trim().toLowerCase(Locale.ROOT))) { copy.put(field, newState); changed++; }
        rows.add(copy);
      }
      change.put(storedAs, rows);
      for (String f : ContractData.strings(rowsSpec.get("changed"))) change.put(f, changed);
      for (String f : ContractData.strings(rowsSpec.get("skipped"))) change.put(f, skipped);
    }
    Map<String, Object> updated = store.update(String.valueOf(existing.get("id")), change);
    if (updated == null) return ApiResults.fail(label + " not found");
    // the rows of other tables that carry this record's key show its new status (their sample rows stored first)
    Object ownKey = updated.get(keyField) != null ? updated.get(keyField) : id;
    if (state != null && ownKey != null) for (Map<String, Object> m : ContractData.list(spec.get("mirrors"))) {
      String table = String.valueOf(m.get("table"));
      Store other = Stores.of(table);
      if (other.mockWhenEmpty() && other.findAll(Map.of()).isEmpty()) SampleData.storeInto(other, table);
      for (Map<String, Object> r : other.findAll(Map.of())) {
        if (String.valueOf(ownKey).equals(String.valueOf(r.get(keyField)))) other.update(String.valueOf(r.get("id")), new LinkedHashMap<>(Map.of(String.valueOf(m.get("field")), state)));
      }
    }
    Map<String, Object> auditSpec = ContractData.map(spec.get("audit"));
    if (!auditSpec.isEmpty() && audit != null) {
      Map<String, Object> entry = new LinkedHashMap<>();
      for (Map<String, Object> p : ContractData.list(auditSpec.get("fields"))) {
        String f = String.valueOf(p.get("field"));
        Object actor = p.get("actor") == null ? null : sent(in, String.valueOf(p.get("actor")));
        switch (String.valueOf(p.get("from"))) {
          case "record" -> { if (updated.get(f) != null) entry.put(f, updated.get(f)); }
          case "key" -> entry.put(f, updated.get(keyField) != null ? updated.get(keyField) : id);
          case "request" -> { if (sent(in, f) != null) entry.put(f, in.get(f)); }
          case "now" -> entry.put(f, now);
          case "actor" -> entry.put(f, actor != null ? actor : "System");
          case "actorType" -> {
            Object given = p.get("request") == null ? null : sent(in, String.valueOf(p.get("request")));
            entry.put(f, given != null ? given : (actor != null ? "Human" : "System"));
          }
          case "action" -> entry.put(f, choice != null ? String.valueOf(choice) : String.valueOf(auditSpec.get("actionLabel")));
          case "outcome" -> entry.put(f, state != null ? state : (choice != null ? String.valueOf(choice) : "Success"));
          default -> { }
        }
      }
      Map<String, Object> written = audit.create(entry);
      Map<String, Object> ownId = ContractData.map(auditSpec.get("ownId"));
      if (written != null && ownId.get("field") != null && ownId.get("template") != null && written.get(String.valueOf(ownId.get("field"))) == null) {
        String field = String.valueOf(ownId.get("field"));
        List<Object> taken = new ArrayList<>();
        for (Map<String, Object> r : audit.findAll(Map.of())) taken.add(r.get(field));
        String next = nextOwnId(String.valueOf(ownId.get("template")), taken);
        if (next != null) audit.update(String.valueOf(written.get("id")), new LinkedHashMap<>(Map.of(field, next)));
      }
    }
    Map<String, Object> answer = new LinkedHashMap<>();
    for (String f : ContractData.strings(spec.get("answer"))) answer.put(f, updated.get(f));
    if (answer.containsKey(keyField) && answer.get(keyField) == null) answer.put(keyField, updated.get(keyField) != null ? updated.get(keyField) : id);
    return ApiResults.ok(answer.isEmpty() ? updated : answer);
  }

  private static final Pattern CLOCK_TIME = Pattern.compile("^(\\d{1,2}):(\\d{2})(?::(\\d{2}))?\\s*([ap]\\.?m\\.?)?(?:\\s*(?:UTC|GMT|Z))?$", Pattern.CASE_INSENSITIVE);
  private static final String ZONE = "\\s*(Z|UTC|GMT|[+-]\\d{2}:?\\d{2})?$";
  private static final Pattern ISO_MOMENT = Pattern.compile("^(\\d{4})-(\\d{1,2})-(\\d{1,2})(?:[T ](\\d{1,2}):(\\d{2})(?::(\\d{2})(?:[.,](\\d+))?)?)?" + ZONE, Pattern.CASE_INSENSITIVE);
  private static final Pattern DAY_MONTH = Pattern.compile("^(?:[a-z]{3,9}\\.?,?\\s+)?(\\d{1,2})\\.?\\s+([a-z]{3,9})\\.?,?\\s+(\\d{4})(?:,?\\s+(?:at\\s+)?(\\d{1,2}):(\\d{2})(?::(\\d{2}))?)?" + ZONE, Pattern.CASE_INSENSITIVE);
  private static final Pattern MONTH_DAY = Pattern.compile("^(?:[a-z]{3,9}\\.?,?\\s+)?([a-z]{3,9})\\.?\\s+(\\d{1,2}),?\\s+(\\d{4})(?:,?\\s+(?:at\\s+)?(\\d{1,2}):(\\d{2})(?::(\\d{2}))?)?" + ZONE, Pattern.CASE_INSENSITIVE);

  private static int num(String s) { return s == null || s.isEmpty() ? 0 : Integer.parseInt(s); }

  /**
   * A moment a value states (storyRecordActions.mjs runClock's momentOf): epoch milliseconds or seconds; an ISO
   * date(-time) with or without zone ("2026-01-05T09:15:00", "2026-01-05 09:15"; no zone: UTC); a date written for
   * people ("05 Jan 2026, 09:15 UTC", "Jan 5, 2026 9:15"); a time of day ("09:15", "9:15 pm") today (UTC); else null.
   */
  static Long momentOf(Object v, long nowMs) {
    if (v == null) return null;
    if (v instanceof Number n) { double x = n.doubleValue(); return x > 1e11 ? (Long) n.longValue() : x > 1e9 ? (Long) (n.longValue() * 1000) : null; }
    String s = String.valueOf(v).trim();
    if (s.matches("^\\d{10,13}$")) return s.length() >= 12 ? Long.parseLong(s) : Long.parseLong(s) * 1000;
    try {
      int[] p = null; String zone = null; String frac = null;
      Matcher iso = ISO_MOMENT.matcher(s);
      if (iso.matches()) {
        p = new int[] { num(iso.group(1)), num(iso.group(2)), num(iso.group(3)), num(iso.group(4)), num(iso.group(5)), num(iso.group(6)) };
        frac = iso.group(7); zone = iso.group(8);
      } else {
        Matcher dm = DAY_MONTH.matcher(s);
        Matcher md = MONTH_DAY.matcher(s);
        String[] w = dm.matches() ? new String[] { dm.group(3), dm.group(2), dm.group(1), dm.group(4), dm.group(5), dm.group(6), dm.group(7) }
            : md.matches() ? new String[] { md.group(3), md.group(1), md.group(2), md.group(4), md.group(5), md.group(6), md.group(7) } : null;
        int at = w == null || w[1].length() < 3 ? -1 : "janfebmaraprmayjunjulaugsepoctnovdec".indexOf(w[1].substring(0, 3).toLowerCase());
        if (w != null && at >= 0 && at % 3 == 0) { p = new int[] { num(w[0]), at / 3 + 1, num(w[2]), num(w[3]), num(w[4]), num(w[5]) }; zone = w[6]; }
      }
      if (p != null) {
        java.time.ZoneOffset offset = zone == null || zone.matches("(?i)Z|UTC|GMT") ? java.time.ZoneOffset.UTC
            : java.time.ZoneOffset.of(zone.length() == 5 ? zone.substring(0, 3) + ":" + zone.substring(3) : zone);
        long ms = java.time.LocalDateTime.of(p[0], p[1], p[2], p[3], p[4], p[5]).toInstant(offset).toEpochMilli();
        if (frac != null) ms += Integer.parseInt((frac + "000").substring(0, 3));
        return ms;
      }
    } catch (RuntimeException e) {
      return null;
    }
    Matcher c = CLOCK_TIME.matcher(s);
    if (!c.matches()) return null;
    int hour = Integer.parseInt(c.group(1));
    if (c.group(4) != null) hour = hour % 12 + (c.group(4).toLowerCase().startsWith("p") ? 12 : 0);
    java.time.ZonedDateTime day = Instant.ofEpochMilli(nowMs).atZone(java.time.ZoneOffset.UTC)
        .withHour(hour).withMinute(Integer.parseInt(c.group(2))).withSecond(c.group(3) == null ? 0 : Integer.parseInt(c.group(3))).withNano(0);
    return day.toInstant().toEpochMilli();
  }

  /**
   * A read's clock (storyRecordActions.mjs runClock): its start the record's first start moment (none:
   * now, kept on the record), due that start plus the stated window, the time remaining up to the
   * moment an action stopped it, and the state the window passing with no action leaves.
   */
  public static Map<String, Object> runClock(Map<String, Object> data, Map<String, Object> record, Store store, Map<String, Object> clock) {
    if (clock == null || clock.isEmpty() || !(clock.get("ms") instanceof Number ms)) return data;
    long nowMs = System.currentTimeMillis();
    Long start = null;
    for (String f : ContractData.strings(clock.get("start"))) { start = momentOf(record == null ? null : record.get(f), nowMs); if (start != null) break; }
    String startField = clock.get("startField") == null ? null : String.valueOf(clock.get("startField"));
    if (start == null) {
      start = nowMs;
      if (startField != null && record != null && store != null && record.get("id") != null) store.update(String.valueOf(record.get("id")), new LinkedHashMap<>(Map.of(startField, Instant.ofEpochMilli(start).toString())));
    }
    long due = start + ms.longValue();
    if (startField != null) data.put(startField, Instant.ofEpochMilli(start).toString());
    if (clock.get("dueField") != null) data.put(String.valueOf(clock.get("dueField")), Instant.ofEpochMilli(due).toString());
    Long stop = null;
    for (String f : ContractData.strings(ContractData.map(clock.get("stoppedBy")).get("fields"))) { stop = momentOf(data.get(f), nowMs); if (stop != null) break; }
    long at = stop == null ? nowMs : stop;
    if (clock.get("remainingField") != null) {
      long secs = Math.max(0, (due - at) / 1000);
      data.put(String.valueOf(clock.get("remainingField")), "m".equals(clock.get("remainingUnit")) ? secs / 60 : secs);
    }
    if (clock.get("stateField") != null && stop == null) {
      Object breach = clock.get("breach");
      data.put(String.valueOf(clock.get("stateField")), nowMs > due && breach != null ? breach : clock.get("running"));
    }
    return data;
  }

  private static Object sent(Map<String, Object> body, String field) {
    Object v = body.get(field);
    return v == null || String.valueOf(v).isBlank() ? null : v;
  }

  /** The next own id in a sample's format ("AUD-2026-004815" -> "AUD-2026-004816"), after the highest taken. */
  static String nextOwnId(String template, List<Object> taken) {
    Matcher m = Pattern.compile("(\\d+)(?!.*\\d)").matcher(template);
    if (!m.find()) return null;
    String head = template.substring(0, m.start());
    String tail = template.substring(m.end());
    long top = Long.parseLong(m.group(1));
    for (Object v : taken) {
      String s = v == null ? "" : String.valueOf(v);
      if (!s.startsWith(head) || !s.endsWith(tail) || s.length() <= head.length() + tail.length()) continue;
      String digits = s.substring(head.length(), s.length() - tail.length());
      if (digits.matches("\\d{1,18}")) top = Math.max(top, Long.parseLong(digits));
    }
    return head + String.format("%0" + m.group(1).length() + "d", top + 1) + tail;
  }
}
