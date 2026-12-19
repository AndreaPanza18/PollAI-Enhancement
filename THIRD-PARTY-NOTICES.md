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
 
## NumPy
 
- **Component:** NumPy
- **Version:** 2.2.6 (pinned in `modulo-AI/UovaService/requirements.txt`)
- **Package manager:** Pip
- **Package locator:** `pip+numpy$2.2.6`
- **License issue reported by FOSSA:** Creative Commons Attribution-ShareAlike 3.0 (CC-BY-SA-3.0)
- **File associated with the license match:** `doc/neps/nep-0012-missing-data.rst`
- **Official project:** https://numpy.org/
- **PyPI package:** https://pypi.org/project/numpy/2.2.6/
 
NumPy is a fundamental Python library for numerical computing. FOSSA identified a CC-BY-SA-3.0 license match associated with a documentation file included in the NumPy source distribution.
 
> **Version history:** this assessment was first written for NumPy 2.5.5 and later checked against the NumPy 2.4.6 found in a deployed image. The dependency set is now frozen in `requirements.txt` with NumPy 2.2.6, and the checks below were repeated for that version. The FOSSA "Ignore" action must therefore be applied (or re-applied) to the `pip+numpy$2.2.6` locator.
 
### License verification and assessment
 
The license match reported by FOSSA was investigated to determine whether it represented the licensing terms of the NumPy software component or a separate documentation file.
 
The identified file, `doc/neps/nep-0012-missing-data.rst`, contains NEP 12 (Missing data functionality in NumPy). Its header explicitly identifies CC-BY-SA-3.0 as the license applicable to that document (`:License: CC By-SA 3.0`, copyright Enthought, Inc., 2011).
 
The match was classified by FOSSA as a **Declared License**, rather than a Discovered License. The license is therefore associated with the declaration contained in the specific documentation file.
 
The package-level license information for NumPy is BSD-3-Clause for the NumPy code itself, with the third-party components bundled in the distribution listed in the `LICENSE.txt` file shipped in the wheel (see the "Python dependencies" section below). CC-BY-SA-3.0 is not part of that package-level license information.
 
Additional checks were performed on the NumPy distribution artifacts:
 
- The NumPy 2.2.6 source archive (`numpy-2.2.6.tar.gz`) contains the NEP 12 documentation file associated with CC-BY-SA-3.0 (verified against the archive published on PyPI).
- The NumPy 2.2.6 binary wheel (`manylinux2014_x86_64`, CPython 3.11, the platform used by the `python:3.11-slim` base image of the UovaService) was inspected. It does not contain the NEP 12 file nor any `doc/neps` directory.
- For the previously deployed image, the following evidence was collected (it refers to an earlier dependency set, with NumPy 2.4.6, and is kept for traceability): the public Docker image `andreapanza18/pollai-uova-service:latest`, image digest `sha256:62355b60846305ac3e14028406d0ada04d2324e96973ecee221c4f2938764e4c`, contained no NEP 12 documentation file or `doc/neps` directory.
 
These checks indicate that the CC-BY-SA-3.0 match originates from a documentation file included in the NumPy source distribution, rather than from the package-level license or from the installed NumPy package. The UovaService `Dockerfile` installs NumPy through `pip install -r requirements.txt`, which resolves to the binary wheel on the base image's platform.
 
The inspections apply only to the specific artifacts examined. They do not establish that the documentation file is absent from every possible distribution or build artifact. The image built from the current `requirements.txt` has not been inspected yet and should be re-inspected after the next image publication.
 
### FOSSA issue management
 
FOSSA reported CC-BY-SA-3.0 as a license issue for NumPy under the project's current license policy.
 
Following the investigation, the project maintainers determined that the reported match concerns the NEP 12 documentation file included in the source archive, and that this file is not present in the binary wheel installed in the application image.
 
The maintainers decided to ignore this issue in FOSSA, restricting the decision to the `PollAI-Enhancement` project and the affected NumPy version, `2.2.6`.
 
This is a project-specific issue management decision. It does not remove the license declaration from the original documentation file, modify NumPy's licensing terms, or change the organization's global license policy.
 
### Decision and limitations
 
The CC-BY-SA-3.0 license identified in the NEP 12 documentation remains applicable to that document.
 
The decision to ignore the FOSSA issue is based on the scope of the identified match and the technical verification of the inspected artifacts. It should not be interpreted as a general determination that CC-BY-SA-3.0 obligations are irrelevant to every possible use or redistribution of NumPy source distributions.
 
The project maintainers are responsible for reassessing this decision if the dependency version, distribution method, or contents of the deployed artifacts change.
 
This assessment is a technical license review and does not constitute a legal determination.
 
---
 
## Python dependencies of the UovaService (direct and transitive)
 
The Python dependencies of `modulo-AI/UovaService` are frozen in `modulo-AI/UovaService/requirements.txt`, which now lists both the direct dependencies and all their transitive dependencies with exact versions. They are installed in the Docker image through `pip install -r requirements.txt` (base image `python:3.11-slim`). All the packages listed below are therefore distributed in the UovaService image.
 
The licenses were taken from the metadata published on PyPI for the exact pinned versions (SPDX `license_expression`, `License` field or trove classifiers). For NumPy, SciPy, pandas and scikit-learn, the binary wheels (`manylinux`, CPython 3.11) were also downloaded and their bundled license files were inspected. License identifiers are those declared by the upstream projects; no comprehensive review of the license texts has been performed.
 
### Direct dependencies
 
The packages below are imported by the service code (`flask_app.py`, `uova_model.py`) or are needed to load the serialized model `uova_model.pkl`.
 
| Package | Version | License | Notes |
|---|---:|---|---|
| Flask | 3.1.3 | BSD-3-Clause | Web framework |
| NumPy | 2.2.6 | BSD-3-Clause (plus bundled components, see below) | See the dedicated NumPy section for the CC-BY-SA-3.0 finding |
| pandas | 2.3.3 | BSD-3-Clause (plus bundled components, see below) | |
| scikit-learn | 1.7.2 | BSD-3-Clause (plus bundled components, see below) | Needed to unpickle the model; wheel bundles `libgomp` |
| joblib | 1.6.0 | BSD-3-Clause | Used to load the model |
| py_eureka_client | 0.13.3 | MIT | Eureka client |
 
### Transitive dependencies
 
| Package | Version | License | Required by | Notes |
|---|---:|---|---|---|
| anyio | 4.16.0 | MIT | httpx | |
| blinker | 1.9.0 | MIT | Flask | |
| certifi | 2026.11.20 | **MPL-2.0** | httpx, httpcore | Weak (file-level) copyleft, see below |
| click | 8.5.1 | BSD-3-Clause | Flask | |
| cloudpickle | 3.1.3 | BSD-3-Clause | joblib | |
| dnspython | 2.9.2 | ISC | py_eureka_client | |
| exceptiongroup | 1.3.2 | MIT | anyio (only for Python < 3.11) | Explicitly pinned, so installed even if not needed by the Python 3.11 runtime |
| h11 | 0.16.0 | MIT | httpcore | |
| httpcore | 1.0.9 | BSD-3-Clause | httpx | |
| httpx | 0.29.0 | BSD-3-Clause | py_eureka_client | |
| idna | 3.22 | BSD-3-Clause | httpx, anyio | |
| ifaddr | 0.2.0 | MIT | py_eureka_client | |
| itsdangerous | 2.2.0 | BSD-3-Clause | Flask | |
| Jinja2 | 3.1.6 | BSD-3-Clause | Flask | |
| MarkupSafe | 3.0.4 | BSD-3-Clause | Flask, Jinja2, Werkzeug | |
| python-dateutil | 3.0.0 | Apache-2.0 OR BSD-3-Clause (dual license) | pandas | The dual license is declared in the package metadata (both trove classifiers) |
| pytz | 2026.6 | MIT | pandas | |
| six | 1.17.0 | MIT | python-dateutil | |
| SciPy | 1.15.3 | BSD-3-Clause (plus bundled components, see below) | scikit-learn | |
| threadpoolctl | 3.8.0 | BSD-3-Clause | scikit-learn | |
| typing_extensions | 4.16.0 | PSF-2.0 | anyio | |
| tzdata | 2026.6 | Apache-2.0 | pandas, python-dateutil | Time zone data |
| Werkzeug | 3.1.9 | BSD-3-Clause | Flask | |
 
The "Required by" column is derived from the dependency metadata published on PyPI for the pinned versions and explains why each package is present; the authoritative source for the resolved set is `requirements.txt`.
 
### Components requiring specific attention
 
**certifi (MPL-2.0).** certifi is distributed under the Mozilla Public License 2.0, a file-level (weak) copyleft license. The package is used unmodified, as installed from PyPI. The MPL-2.0 obligations apply to the covered files (including the CA bundle `cacert.pem`) if they are modified or redistributed: the license text and notices must be preserved, and the source of the covered files must remain available (the upstream source is available at https://github.com/certifi/python-certifi). The MPL-2.0 does not extend to the rest of the application. The package must not be modified without re-assessing this point.
 
**NumPy and SciPy native libraries.** The NumPy and SciPy binary wheels bundle compiled libraries, whose licenses are listed in the `LICENSE.txt` file of each wheel:
 
- OpenBLAS (`libscipy_openblas*`): BSD-3-Clause.
- LAPACK (compiled into the OpenBLAS library): BSD-3-Clause-Attribution as reported by the SciPy and NumPy license files.
- GCC runtime library (`libgfortran`): GPL-3.0 with the GCC Runtime Library Exception.
- `libquadmath`: LGPL-2.1-or-later. The library is shipped as a separate shared object (`*.libs/libquadmath*.so`) and is dynamically linked.
- Additional bundled components: for NumPy, lapack-lite (BSD-3-Clause), dragon4 (MIT), libdivide (Zlib); for SciPy, Qhull, ARPACK, pocketfft and uarray (permissive BSD-style licenses as shipped in the wheel).
 
**scikit-learn native library.** The scikit-learn wheel bundles the GCC OpenMP runtime (`libgomp`), licensed under GPL-3.0 with the GCC Runtime Library Exception. The wheel also includes `array_api_compat` and `array_api_extra` under their own (permissive) licenses.
 
**pandas bundled components.** The pandas wheel includes, in its `LICENSE` file, the notices of the code it vendors or derives from (among others: Bottleneck, dateutil, haven, klib, musl libc math code, and code under the PSF and Apache-2.0 licenses). These notices travel with the package and must not be removed.
 
**Regarding the GPL/LGPL components.** The GPL-3.0 components (`libgfortran`, `libgomp`) are covered by the GCC Runtime Library Exception, which permits their use with non-GPL programs. `libquadmath` (LGPL-2.1-or-later) is distributed unmodified as a dynamically linked shared library, as shipped by the upstream wheels. These components are not modified by the project. The project maintainers should re-check this point if the packages are repackaged, statically linked, or if the wheels are replaced by custom builds. FOSSA may report these licenses as issues under the project's license policy; this would not change the nature of the components, and the corresponding decision should be recorded here when FOSSA's output for the pinned versions is reviewed.
 
### Redistribution notes
 
- Each package keeps its original license and copyright notices; in the Docker image they are available in the `*.dist-info` directories of the installed packages (`LICENSE`, `LICENSE.txt`, `licenses/`), which are not removed by the `Dockerfile`.
- The `python:3.11-slim` base image contains the Python runtime (PSF license) and Debian system packages with their own licenses. The base image is outside the scope of this assessment.
- No Python package listed above is modified by the project.
 
### Limitations
 
- The license information is the one declared by upstream projects for the pinned versions. It was not independently verified file by file, except for the NumPy, SciPy, pandas and scikit-learn wheels mentioned above.
- The transitive dependency list reflects the current `requirements.txt`. If the file is regenerated or a version changes, this table and the NumPy assessment must be updated.
- This is a technical license review and does not constitute a legal determination.
 
---
 
## JMH and JUnit – Test and Benchmark Dependencies
 
### Components involved
 
FOSSA reports licensing issues for the following components:
 
| Component | Version reported by FOSSA | License detected |
|---|---:|---|
| JMH Core | 1.37 | GPL-2.0 WITH Oracle OpenJDK Classpath Exception 2.0; GPL-2.0-only; GPL-2.0-with-classpath-exception |
| JMH Generator Annotation Processor | 1.37 | GPL-2.0 WITH Oracle OpenJDK Classpath Exception 2.0; GPL-2.0-only; GPL-2.0-with-classpath-exception |
| JUnit | 4.13.2 | EPL-1.0 |
| JUnit Vintage Engine | 6.2.0-M1 | EPL-2.0 |
 
### Dependency scope and usage verification
 
The Maven configuration and dependency trees were inspected to establish how these components are used.
 
**JUnit 4 and JUnit Vintage Engine**
 
Both dependencies are declared in `webapp/pom.xml` with Maven `test` scope.
 
The dependency tree confirms:
 
- `junit:junit:4.13.2` is a test dependency.
- `org.junit.vintage:junit-vintage-engine:6.0.3` is a test dependency.
 
The effective POM also confirms version `6.0.3` for JUnit Vintage Engine.
 
**Version discrepancy:** FOSSA reports JUnit Vintage Engine `6.2.0-M1`, whereas the local Maven effective POM and dependency tree resolve `6.0.3`. The reported version could not be reconciled with the checked-out Maven configuration. This discrepancy is recorded rather than assuming that the two versions are equivalent.
 
**JMH Core and Generator Annotation Processor**
 
JMH is used for performance benchmarking, not as part of the application's runtime functionality.
 
The `amber` profile in `webapp/pom.xml` declares JMH Core with `test` scope and configures the annotation processor for benchmark generation.
 
The separate `webapp/benchmarks` module declares:
 
- JMH Core 1.37 with `compile` scope.
- JMH Generator Annotation Processor 1.37 with `provided` scope.
 
This module is explicitly excluded in `.fossa.yml` through both the path exclusion and the Maven target exclusion.
 
### Distribution verification
 
The locally generated artifact `webapp/target/WebApp-1.0.0.war` was inspected using:
 
`jar tf .\webapp\target\WebApp-1.0.0.war`
 
No JMH or JUnit JARs were found under `WEB-INF/lib`.
 
This confirms that the inspected WAR does not package these dependencies as application libraries.
 
The verification concerns the specific local WAR examined; it does not constitute a guarantee about every possible build profile or distribution artifact.
 
### FOSSA findings and interpretation
 
The detected licenses are associated with the respective upstream projects and are not being classified as false positives.
 
The relevant distinction is the role of these dependencies in this repository:
 
- JUnit is used for automated testing.
- JUnit Vintage provides compatibility for running JUnit 3/4 tests on the JUnit Platform.
- JMH is used for performance benchmarking.
- The inspected production WAR does not contain these libraries.
 
The FOSSA findings therefore concern development, testing, and benchmarking dependencies rather than libraries packaged in the inspected production WAR.
 
### Decision
 
The licensing findings are accepted as known development/test/benchmark dependency findings.
 
The decision is to use FOSSA's **Ignore** action for the relevant issues, scoped to the `PollAI-Enhancement` project and the specific package versions reported.
 
This is a risk-management decision to prevent development-only dependencies from being treated as production-distribution findings. It does not modify the dependencies, change their licenses, or establish that their licenses are generally irrelevant in every distribution scenario.
 
The JUnit Vintage version discrepancy remains documented and should be rechecked if the dependency configuration or FOSSA analysis changes.
 
### Limitations
 
- No claim is made that the detected licenses are incorrect.
- No comprehensive legal review of the upstream license texts has been performed.
- The packaging verification applies only to the inspected WAR artifact.
- A future change that introduces these dependencies into a production artifact requires a new distribution and license assessment.
 
---
 
## General remarks
 
The decisions documented above are specific to the identified components, versions, and project context.
 
They do not represent blanket approval of the affected licenses or a modification of the organization's license policy.
 
If a dependency is upgraded, its licensing metadata changes, or the distribution artifacts change, the corresponding assessment should be reviewed again.
 
The project maintainers remain responsible for ensuring that applicable third-party license obligations are respected.
 