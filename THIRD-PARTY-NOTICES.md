# Third-Party License Decisions

This document records the license assessments, technical verifications, and risk acceptance decisions concerning third-party dependencies identified by FOSSA in the PollAI-Enhancement project.

The purpose is to document the rationale behind project-specific license issue management decisions. These decisions do not modify the original licenses of the components, nor do they change the organization's global license policy.

---

## MySQL Connector/J

- **Component:** MySQL Connector/J
- **Version:** 26.10.0
- **Maven coordinates:** `com.mysql:mysql-connector-j`
- **Copyright:** Oracle and/or its affiliates
- **License:** GPL-2.0 with Universal FOSS Exception, v1.0
- **Source code:** https://github.com/mysql/mysql-connector-j/tree/fac9201148ebe3f84a5754cb86ebbacaf1cdce7f
- **License information:** https://oss.oracle.com/licenses/universal-foss-exception
- **GPL-2.0 license text:** https://www.gnu.org/licenses/old-licenses/gpl-2.0.html

MySQL Connector/J is distributed under the GNU General Public License, version 2.0, with the Universal FOSS Exception, version 1.0. The component retains its original licensing terms and copyright notices.

### Verification and compliance assessment

The component was verified against the official Oracle distribution.

The JAR included in the application's WAR archive was extracted and compared with the corresponding official MySQL Connector/J distribution. Both files produced the same SHA-256 checksum:

`CEF70CAF532833C9AB8F41F74773CE22C08BF503FAD215C9C2EE1E9DB87E759E`

This confirms that the artifact included in the application matches the verified official distribution.

The component is a direct Maven dependency and is included in the application's distributable artifact.

### FOSSA issue management

FOSSA reports the GPL-2.0 with Universal FOSS Exception, v1.0 license as a license issue under the project's current license policy.

Following verification of the official artifact and review of the applicable licensing terms, the project maintainers have decided to accept the residual licensing risk associated with this dependency.

The issue is to be ignored in FOSSA exclusively for the `PollAI-Enhancement` project and version `26.10.0`.

This is a project-specific risk acceptance decision and does not modify the organization's global license policy or the component's original license.

### Decision and limitations

The decision to accept the issue does not mean that the component is exempt from its licensing obligations.

Redistribution must continue to respect the GPL-2.0 terms and the conditions of the Universal FOSS Exception, including applicable copyright and license notices.

The project maintainers assume responsibility for this risk acceptance. This assessment does not constitute a legal determination that every condition of the license has been satisfied.

---

## General remarks

The decisions documented above are specific to the identified components, versions, and project context.

They do not represent blanket approval of the affected licenses or a modification of the organization's license policy.

If a dependency is upgraded, its licensing metadata changes, or the distribution artifacts change, the corresponding assessment should be reviewed again.

The project maintainers remain responsible for ensuring that applicable third-party license obligations are respected.

---

## NumPy

- **Component:** NumPy
- **Version:** 2.5.5
- **Package manager:** Pip
- **Package locator:** `pip+numpy$2.5.5`
- **License issue reported by FOSSA:** Creative Commons Attribution-ShareAlike 3.0 (CC-BY-SA-3.0)
- **File associated with the license match:** `doc/neps/nep-0012-missing-data.rst`
- **Official project:** https://numpy.org/
- **PyPI package:** https://pypi.org/project/numpy/2.5.5/

NumPy is a fundamental Python library for numerical computing. FOSSA identified a CC-BY-SA-3.0 license match associated with a documentation file included in the NumPy source distribution.

### License verification and assessment

The license match reported by FOSSA was investigated to determine whether it represented the licensing terms of the NumPy software component or a separate documentation file.

The identified file, `doc/neps/nep-0012-missing-data.rst`, contains NEP 12 (Missing data functionality in NumPy). Its header explicitly identifies CC-BY-SA-3.0 as the license applicable to that document.

The match was classified by FOSSA as a **Declared License**, rather than a Discovered License. The license is therefore associated with the declaration contained in the specific documentation file.

The package metadata published on PyPI for NumPy 2.5.5 reports the following license expression:

`BSD-3-Clause AND 0BSD AND MIT AND Zlib AND CC0-1.0`

CC-BY-SA-3.0 is not included in this package-level license expression.

Additional checks were performed on the NumPy distribution artifacts:

- The NumPy 2.5.5 source archive contains the NEP 12 documentation file associated with CC-BY-SA-3.0.
- The NumPy 2.4.6 source archive was also found to contain the same documentation file.
- The installed NumPy package in the PollAI UovaService Docker image was inspected. The deployed image contained NumPy 2.4.6, and the installed package did not contain the NEP 12 documentation file.
- The public Docker image `andreapanza18/pollai-uova-service:latest` was inspected using the following image digest:

  `sha256:62355b60846305ac3e14028406d0ada04d2324e96973ecee221c4f2938764e4c`

  No NEP 12 documentation file or corresponding `doc/neps` directory was found in the inspected image.

These checks indicate that the CC-BY-SA-3.0 match originates from a documentation file included in the NumPy source distribution, rather than from the package-level license expression or the installed NumPy package inspected in the deployed Docker image.

The Docker image inspection applies only to the specific image digest examined. It does not establish that the documentation file is absent from every possible distribution or build artifact.

### FOSSA issue management

FOSSA reported CC-BY-SA-3.0 as a license issue for NumPy 2.5.5 under the project's current license policy.

Following the investigation, the project maintainers determined that the reported match concerns the NEP 12 documentation file included in the source archive, and that this file was not present in the inspected deployed Docker image.

The maintainers decided to ignore this issue in FOSSA, restricting the decision to the `PollAI-Enhancement` project and the affected NumPy version, `2.5.5`.

This is a project-specific issue management decision. It does not remove the license declaration from the original documentation file, modify NumPy's licensing terms, or change the organization's global license policy.

### Decision and limitations

The CC-BY-SA-3.0 license identified in the NEP 12 documentation remains applicable to that document.

The decision to ignore the FOSSA issue is based on the scope of the identified match and the technical verification of the inspected application image. It should not be interpreted as a general determination that CC-BY-SA-3.0 obligations are irrelevant to every possible use or redistribution of NumPy source distributions.

The project maintainers are responsible for reassessing this decision if the dependency version, distribution method, or contents of the deployed artifacts change.

This assessment is a technical license review and does not constitute a legal determination.
