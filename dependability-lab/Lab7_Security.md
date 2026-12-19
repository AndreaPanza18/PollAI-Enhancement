# Lab 7: Security

Security is an essential aspect of PollAI-Enhancement. The objective of this lab is to integrate automated security analysis into the software development lifecycle, adopting a **Shift Left Security** approach.

The project uses GitHub security features and third-party tools to identify vulnerabilities, detect exposed secrets, monitor dependencies, and enforce security checks through the CI/CD pipeline.

## Code Scanning – CodeQL

Static Application Security Testing (SAST) is performed using **GitHub CodeQL**, configured through `.github/workflows/codeql.yml`.

The workflow is triggered by pushes and pull requests targeting the `main` branch. It analyzes three language groups:

- **Java/Kotlin**: Manual build using JDK 21 (Eclipse Temurin) and Maven.
- **Python**: No additional build required.
- **JavaScript/TypeScript**: No additional build required.

The `security-and-quality` query suite is enabled to detect security vulnerabilities and code quality issues.

The workflow uses the official `github/codeql-action` and grants only the permissions required to read repository contents and publish security analysis results.

The Code Scanning alerts emerged were about:
- **Overly permissive regular expression range**: closed as false positive, the regular expression worked anyway.
- **Useless parameter**: parameter not used in functions were deleted. 
- **Unread local variable**: to verify that a variable to be saved is not null, JML requires it to be assigned; therefore, the local variables must remain, even if those are not used.
- **Missing catch of NumberFormatException**: the previous call to Integer.parseInt did not catch the exception, so it was fixed.
- **Duplicate character in character class**
- **Log Injection**: if unsanitized user input is written to a log entry, a malicious user may be able to forge new log entries. User input should be suitably sanitized before it is logged.

## Secret Scanning

Secret detection is integrated into the CI/CD pipeline through **GitGuardian**, using the `GitGuardian/ggshield-action`.

The workflow scans the repository using the `GITGUARDIAN_API_KEY` stored in GitHub Actions Secrets. This helps identify accidentally committed credentials, API keys, and other sensitive information.

Additional precautions are adopted for credential management:

- Environment-specific credentials are stored outside version control.
- `secrets.env` is excluded through `.gitignore`.
- A `secrets.env.example` file provides the required configuration structure without exposing actual credentials.
- CI/CD credentials are managed through GitHub Actions Secrets.

After the implementation, no Secret Scanning alerts were found. 

## Dependency Management – Dependabot

Dependency vulnerability monitoring is configured through `.github/dependabot.yml`.

The current configuration includes:

- **Package ecosystem**: Maven.
- **Directory**: Repository root (`/`).
- **Target branch**: `main`.
- **Update frequency**: Daily.
- **Maximum open pull requests**: 10.
- **Assignee**: Repository maintainer.
- **Commit message prefix**: `deps:`.

Dependabot automatically checks dependencies for known vulnerabilities and outdated versions, proposing updates through pull requests.

Each update must be reviewed and tested before merging to ensure that it does not introduce regressions or compatibility issues.

The Dependabot's alerts that emerged were about updating versions of this tools:
- **Selenium**
- **Phi**
- **HTTP Client 5**

## CI/CD Security Integration

Security analysis is integrated into `.github/workflows/ci.yml`, named *CI/CD Pipeline with Security Checks*.

The pipeline executes the following checks:

1. **Build and Test**: Maven compilation and test execution using JDK 21.
2. **Dependabot Alerts**: Checks for open vulnerability alerts through the GitHub API. The job fails if unresolved alerts are found.
3. **GitGuardian**: Scans the repository for exposed secrets.
4. **Snyk**: Performs dependency vulnerability analysis, reporting vulnerabilities with high severity or above. The step uses `continue-on-error` to avoid blocking the pipeline when the external service encounters execution or connectivity problems.
5. **SonarCloud**: Performs static code quality and security analysis.
6. **CodeQL**: Executes static security analysis on the Java code.

## Security Policy

The project adopts the following vulnerability management policy:

- **Critical and High vulnerabilities**: Prioritized for immediate investigation and remediation.
- **Medium and Low vulnerabilities**: Evaluated according to their impact and addressed in planned maintenance activities.
- **Dependabot pull requests**: Reviewed individually, followed by automated tests before merging.
- **Exposed credentials**: Immediately revoked or rotated and replaced with securely managed secrets.
- **False positives**: Investigated and documented before being dismissed.

Security checks are repeated through automated workflows whenever changes are pushed to `main` or submitted through pull requests.

## Security Metrics and Limitations

Baseline metrics as of [YYYY-MM-DD] (update after running CodeQL, secret checks, and Dependabot):
- **Code scanning alerts (by severity):** Critical: `[0]` | High: `[0]` | Medium: `[0]` | Low: `[0]` | Note: `[0]`
- **Secret scanning alerts:** Open: `[0]` | Resolved: `[0]`
- **Dependabot alerts (by severity):** Critical: `[0]` | High: `[0]` | Medium: `[0]` | Low: `[0]`
- **Time to remediate vulnerabilities:** Critical/High: `[TBD]` | Medium/Low: `[TBD]`
