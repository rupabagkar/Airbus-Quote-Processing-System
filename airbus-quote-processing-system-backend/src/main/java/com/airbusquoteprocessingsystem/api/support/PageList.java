// agent-studio-fingerprint: 1a977aa0e67d3c529fd1eec7be9ae76a447d829d52e7358cb00cc11bff3c6b96
package com.airbusquoteprocessingsystem.api.support;

import java.util.AbstractList;
import java.util.List;

/**
 * One page of a list, cut in the database: its records (a List as any other) and the
 * total the query matched, so the answer's headers count the whole result, not the page.
 */
public final class PageList<T> extends AbstractList<T> {
  private final List<T> items;
  private final long total;
  private final int page;
  private final int pageSize;

  public PageList(List<T> items, long total, int page, int pageSize) {
    this.items = List.copyOf(items);
    this.total = total;
    this.page = page;
    this.pageSize = pageSize;
  }

  @Override
  public T get(int index) {
    return items.get(index);
  }

  @Override
  public int size() {
    return items.size();
  }

  /** The records the query matched, over every page. */
  public long total() {
    return total;
  }

  /** This page's number (from 1). */
  public int page() {
    return page;
  }

  /** The page size asked for. */
  public int pageSize() {
    return pageSize;
  }
}
