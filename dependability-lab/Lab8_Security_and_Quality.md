# Security and Quality Report — PollAI-Enhancement

## Tool Integration
To complement GitHub-native security controls (CodeQL, Secret Scanning, and Dependabot), we integrated three third-party analysis tools into `.github/workflows/ci.yml` on `push` and `pull_request` events targeting `main`:
- **GitGuardian (`GitGuardian/ggshield/action@v1`):** Runs automated secret scanning on commits using `GITGUARDIAN_API_KEY` and `GITHUB_TOKEN` to catch leaked credentials, API keys, and tokens before deployment.
- **Snyk (`snyk/actions/maven@v1`):** Analyzes Maven dependencies (`pom.xml`) for known CVEs using `SNYK_TOKEN`, configured with `--severity-threshold=high` to fail the pipeline on high- or critical-severity dependency vulnerabilities.
- **SonarQube Cloud (`SonarSource/sonarqube-scan-action@v8`):** Performs static code quality and security analysis using `SONAR_TOKEN`, `sonar.projectKey`, and `sonar.organization` against `https://sonarcloud.io`. Repository checkout uses `fetch-depth: 0` so SonarQube Cloud can evaluate full Git history and new-code metrics accurately.

All credentials are stored securely in **GitHub Repository Settings → Secrets and variables → Actions** rather than hardcoded in workflow files.

## Security Findings
After running the updated CI/CD pipeline and reviewing the external dashboards, the findings were as follows:
- **GitGuardian (Secret Scanning):** `[0]` exposed secrets detected in the repository perimeter and commit history (or describe any flagged test/config secrets, how they were removed from source control, and rotated).
- **Snyk (Dependency Vulnerabilities):** Detected `[358]` total issues (Critical: `[22]`, High: `[72]`, Medium: `[142]`, Low: `[122]`). High- and critical-severity vulnerabilities—if present—were remediated by upgrading vulnerable Maven dependencies in `pom.xml` to patched versions and re-running `mvn clean test` to confirm compatibility.
- **SonarQube Security Hotspots / Vulnerabilities:** `[11]` open security vulnerabilities and `[0]` security hotspots reviewed and resolved/validated in SonarQube Cloud.

## Code Quality Metrics
Summary of code quality indicators reported by SonarQube Cloud for `PollAI-Enhancement`:
- **Quality Gate Status:** `[Passed]`
- **Reliability (Bugs):** `[20]` (Rating: `[D]`)
- **Security (Vulnerabilities):** `[11]` (Rating: `[D]`)
- **Maintainability (Code Smells):** `[21]` (Rating: `[A]`, Technical Debt: `[2h 10m]`)
- **Test Coverage:** `[94.3%]`
- **Code Duplication:** `[4.5%]`

Key improvements made based on SonarQube feedback included `[e.g., refactoring complex methods to reduce cognitive complexity, removing unused imports/variables, tightening exception handling, and improving unit test coverage on core business logic]`.

## Lessons Learned
Integrating automated secret scanning, dependency vulnerability checks, and static code quality gates directly into CI/CD reinforces **shift-left dependability**:
- **Preventing irreversible leaks:** Tools like GitGuardian catch sensitive strings at commit/PR time before credentials persist in Git history or reach production artifacts.
- **Managing transitive risk:** Modern Java applications rely heavily on third-party Maven libraries; Snyk surfaces transitive CVEs early and enforces clear severity thresholds (`--severity-threshold=high`).
- **Sustaining long-term maintainability:** Continuous feedback from SonarQube Cloud keeps technical debt, code smells, and test coverage visible on every pull request, ensuring security and code quality evolve together alongside new features.