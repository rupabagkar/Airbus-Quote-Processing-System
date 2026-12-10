# Security Audit Report

**Status:** PASSED_WITH_WARNINGS  
**Blocking:** no  
**Compliance policies applied:** owasp  
**OWASP profile:** OWASP Top 10 (2021)  
**Files scanned:** 195  
**Dependency audit:** completed  

## Summary

| Severity | Count |
|---|---|
| CRITICAL | 0 |
| HIGH | 0 |
| MEDIUM | 3 |
| LOW | 0 |
| INFO | 0 |

## Gate Decision

- **Gate:** V3_SECURITY
- **Result:** PASS
- **Reason:** 3 non-blocking finding(s) reported; no CRITICAL/HIGH findings.

## Findings

### SEC-0002 — Sensitive data stored client-side (MEDIUM)

- **OWASP category:** A02:2021-Cryptographic Failures
- **File:** c:\Users\a823496\Documents\Demo\Airbus-Working\Airbus-Quote-Processing-System\airbus-quote-processing-system-frontend\src\services\apiClient.ts:24
- **Blocking:** no
- **Description:** A password/token/secret/credential-like value is written to localStorage/sessionStorage, which is readable by any script on the page (XSS-exfiltrable) and persists beyond the session.
- **Evidence:** `localStorage.setItem(TOKEN_KEY, token`
- **Recommendation:** Store tokens in an httpOnly cookie or in-memory only; never persist credentials in Web Storage.

### SEC-0001 — Sensitive data stored client-side (MEDIUM)

- **OWASP category:** A02:2021-Cryptographic Failures
- **File:** airbus-quote-processing-system-frontend/src/services/apiClient.ts:24
- **Blocking:** no
- **Description:** A password/token/secret/credential-like value is written to localStorage/sessionStorage, which is readable by any script on the page (XSS-exfiltrable) and persists beyond the session.
- **Evidence:** `localStorage.setItem(TOKEN_KEY, token`
- **Recommendation:** Store tokens in an httpOnly cookie or in-memory only; never persist credentials in Web Storage.

### SEC-0007 — Vulnerable dependency: i18next (MEDIUM)

- **OWASP category:** A06:2021-Vulnerable and Outdated Components
- **File:** package.json
- **Blocking:** no
- **Description:** npm audit reports a moderate-severity advisory affecting "i18next": i18next deepExtend recurses into inherited built-ins, allowing corruption of shared built-in objects (DoS) (https://github.com/advisories/GHSA-6jcc-5g8w-32mx)
- **Evidence:** `i18next`
- **Recommendation:** Run "npm audit fix" or upgrade the affected package to a patched version.
