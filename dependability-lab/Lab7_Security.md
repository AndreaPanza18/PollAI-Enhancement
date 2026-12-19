# Lab 7: Security

PollAI-Enhancement integrates automated security analysis into the SDLC using a **Shift Left Security** approach via GitHub security features and third-party tools across CI/CD.

## Code Scanning – CodeQL

Static Application Security Testing (SAST) runs via **GitHub CodeQL** in `.github/workflows/codeql.yml` on pushes and PRs to `main` using `github/codeql-action` with minimal permissions (read repo contents, publish results) and the `security-and-quality` suite across:

* **Java/Kotlin**: Manual build (JDK 21 Eclipse Temurin, Maven).
* **Python**: No extra build.
* **JavaScript/TypeScript**: No extra build.

Alerts and resolutions:

* **Overly permissive regular expression range**: Closed as false positive (regex worked as intended).
* **Useless parameter**: Unused function parameters removed.
* **Unread local variable**: Retained; JML requires assignment to verify non-null saved variables.
* **Missing catch of NumberFormatException**: Fixed around `Integer.parseInt`.
* **Duplicate character in character class**: Addressed.
* **Log Injection**: Unsanitized user input in logs can forge entries; sanitize before logging.

## Secret Scanning

Secret detection uses **GitGuardian** (`GitGuardian/ggshield-action`) with `GITGUARDIAN_API_KEY` in GitHub Actions Secrets. Additional safeguards:

* Environment credentials kept out of version control.
* `secrets.env` ignored in `.gitignore`; `secrets.env.example` documents structure.
* CI/CD credentials stored in GitHub Actions Secrets.
 
Result: No alerts after implementation.

## Dependency Management – Dependabot

Configured in `.github/dependabot.yml`: Maven ecosystem, root (`/`), target `main`, daily updates, max 10 open PRs, maintainer assignee, `deps:` prefix. PRs are reviewed and tested before merge to prevent regressions. 

Alerts covered updating **Selenium**, **pitest**, and **HTTP Client 5**.

## CI/CD Security Integration

`.github/workflows/ci.yml` (*CI/CD Pipeline with Security Checks*) runs:

1. **Build and Test**: Maven compile/test on JDK 21.
2. **Dependabot Alerts**: GitHub API check; fails on unresolved alerts.
3. **GitGuardian**: Repository secret scan.
4. **Snyk**: Dependency scan (high+ severity), `continue-on-error` for external/network outages.
5. **SonarCloud**: Static code quality and security analysis.
6. **CodeQL**: Java static security analysis.

## Security Policy

* **Critical/High**: Immediate investigation and remediation.
* **Medium/Low**: Impact-based triage in planned maintenance.
* **Dependabot PRs**: Individual review + automated tests before merge.
* **Exposed credentials**: Immediate revoke/rotate and replace with managed secrets.
* **False positives**: Investigated and documented before dismissal.
Re-executed automatically on pushes to `main` and PRs.

## Security Metrics and Limitations

Baseline metrics as of [YYYY-MM-DD] (update after CodeQL, secret checks, and Dependabot):

* **Code scanning alerts:** Critical `[0]` | High `[0]` | Medium `[0]` | Low `[0]` | Note `[0]`
* **Secret scanning alerts:** Open `[0]` | Resolved `[0]`
* **Dependabot alerts:** Critical `[0]` | High `[0]` | Medium `[0]` | Low `[0]`
* **MTTR:** Critical/High `[TBD]` | Medium/Low `[TBD]`
