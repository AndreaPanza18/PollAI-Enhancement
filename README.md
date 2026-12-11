[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)
[![FOSSA Status](https://app.fossa.com/api/projects/git%2Bgithub.com%2FAndreaPanza18%2FPollAI-Enhancement.svg?type=shield&issueType=license)](https://app.fossa.com/projects/git%2Bgithub.com%2FAndreaPanza18%2FPollAI-Enhancement?ref=badge_shield&issueType=license)
[![FOSSA Status](https://app.fossa.com/api/projects/git%2Bgithub.com%2FAndreaPanza18%2FPollAI-Enhancement.svg?type=shield&issueType=security)](https://app.fossa.com/projects/git%2Bgithub.com%2FAndreaPanza18%2FPollAI-Enhancement?ref=badge_shield&issueType=security)
[![Code Coverage](https://codecov.io/gh/AndreaPanza18/PollAI-Enhancement/branch/main/graph/badge.svg)](https://codecov.io/gh/AndreaPanza18/PollAI-Enhancement)

# 🐔 PollAI-Enhancement 🐔

PollAI-Enhancement is a software engineering project focused on improving the quality, dependability, maintainability, and sustainability of PollAI, a web-based application designed to support poultry businesses.

[**PollAI**](https://github.com/Peppe-elefante/PollAI) and [**PollAI-FIA**](https://github.com/Peppe-elefante/PollAI-FIA) are the original repository of the project that was made for the lectures "Ingegneria del Software" and "Fondamenti di Intelligenza Artificiale" at the University of Salerno.   

The platform provides tools for managing poultry farms, monitoring production, managing inventory, and forecasting egg production through an Artificial Intelligence module.

The project brings together software engineering practices and advanced development techniques to improve the overall architecture and lifecycle of the original application as request from the lectures of "Ingegneria del Software: Tecniche Avanzate", "Sustainable Software Engineering" and "Software Dependability" at the University of Salerno.

**Project Documentation:** [Google Drive – Project Documentation](https://drive.google.com/drive/folders/1Er5DO_YvrZctdJgfs0FnJ5a0eEIMODHU?usp=sharingK)

**Live Application:** [PollAI-Enhancement](https://pollai-enhancement.onrender.com/)

---

## 💾 Ingegneria del Software: Tecniche Avanzate

**TO DO**

---

## 🍃 Sustainable Software Engineering

Sustainability was addressed across four key dimensions: environmental, energy, social, and economic sustainability. The activities carried out were aligned with the following United Nations Sustainable Development Goals (SDGs):

- **SDG 2 – Zero Hunger:** Supporting more sustainable agricultural practices through AI-powered solutions.
- **SDG 7 – Affordable and Clean Energy:** Promoting energy-efficient software through performance evaluation and optimization.
- **SDG 8 – Decent Work and Economic Growth:** Supporting a healthy and sustainable development community.
- **SDG 13 – Climate Action:** Assessing and reducing the environmental impact and carbon footprint of the system.
- **SDG 15 – Life on Land:** Contributing to the protection of biodiversity through more sustainable agricultural practices.


### 🥇 Sustainability Goals

The project addressed the following goals:

#### 🌳 G1 – Environmental Sustainability

We assessed the system's carbon footprint to identify its environmental impact and the components with the greatest contribution to emissions. This analysis provided a basis for identifying potential optimization opportunities and reducing the system's overall environmental footprint.

#### 🪫 G2 – Energy Efficiency

We identified performance-critical components and subjected them to targeted performance evaluations. Benchmarking and load testing were used to assess system efficiency and identify potential performance bottlenecks.

#### 🫂 G3 – Social Sustainability

We analyzed the health of the development community by investigating potential community smells. This assessment aimed to identify organizational and collaboration issues that could negatively affect the long-term sustainability of software development.

#### 💸 G4 – Economic Sustainability and Software Licensing

We reviewed the project's third-party dependencies and their licensing requirements, assessing their compatibility and compliance. We also introduced an explicit project license to establish clear terms for software distribution and reuse.

For further details about the methodologies, tools, analyses, and results, please refer to the [**Technical Report**](https://drive.google.com/file/d/1ptpuLggPUXTm5KsKMaUBqbsOkSflHlXb/view?usp=sharing).


---

## ⛓️‍💥 Software Dependability

This section documents the activities carried out to improve the dependability and overall software quality of PollAI.

The work focuses on automated testing, continuous integration and delivery, containerization, code coverage, mutation testing, formal verification, and performance analysis.

### [**Lab 1 – CI/CD**](dependability-lab/Lab1_CICD.md)


Implementation of automated CI/CD pipelines using GitHub Actions.

The activities include:
- Automated compilation and test execution.
- Code coverage report generation and publication through Codecov.
- Automated release management based on commit messages.
- Automated Docker image building and publication to Docker Hub.
- Integration of security checks into the development workflow.

### [**Lab 2 – Docker & Containerization**](dependability-lab/Lab2_Docker.md)

Containerization of the application using Docker and Docker Compose.

The activities include:
- Development of dedicated Dockerfiles for the application, Eureka Server, and UovaService.
- Implementation of multi-stage builds to reduce runtime image size.
- Configuration of inter-service communication through Docker Compose.
- Health checks and service startup dependencies.
- Secure management of environment variables and application credentials.

### [**Lab 3 – Software Testing**](dependability-lab/Lab3_Testing.md)

Design and implementation of an automated testing strategy using JUnit 5 and Mockito.

The activities focus on:
- Unit testing of business logic and service components.
- Validation of application rules and data constraints.
- Testing of HTTP controllers.
- Isolation of application components from external dependencies.
- Regression prevention through automated test execution.

### [**Lab 4 – Code Coverage**](dependability-lab/Lab4_Coverage.md)

Analysis of test coverage using JaCoCo.

The activities focus on identifying critical application components, measuring test coverage, and integrating coverage analysis into the CI/CD pipeline to monitor the effectiveness of the testing strategy.

### [**Lab 4 – Mutation Testing**](dependability-lab/Lab4_Mutation.md)

Evaluation of test suite effectiveness through mutation testing using PIT (Pitest).

The objective is to assess whether the existing tests can detect artificially introduced defects and identify weaknesses in the testing strategy.

### [**Lab 5 – Formal Verification**](dependability-lab/Lab5_Verification.md)

Application of formal verification techniques using Java Modeling Language (JML) and OpenJML.

The activities include:
- Definition of class invariants and method contracts.
- Specification of preconditions, postconditions, and exceptional behavior.
- Extended Static Checking (ESC).
- Runtime Assertion Checking (RAC).

The goal is to verify selected correctness properties and strengthen the reliability of critical application components.

### [**Lab 6 – Benchmarking**](dependability-lab/Lab6_Benchmarking.md)

Performance evaluation through microbenchmarking using Java Microbenchmark Harness (JMH), JU2JMH, and AMBER.

The activities include:
- Identification of performance-critical methods.
- Benchmark implementation and execution.
- Analysis of execution time under different workloads.
- Comparison between standard JMH warmups and AMBER dynamic halting.
- Identification and optimization of performance bottlenecks.

### [**Lab 7 – Security**](dependability-lab/Lab7_Security.md)

### [**Lab 8 – Security and Quality**](dependability-lab/Lab8_Security_and_Quality.md)

---


# 🚀 Installation and Execution 

---

## ✨ Requirements

Before running the application, ensure that the following components are installed:

- [Git](https://git-scm.com/)
- [Docker Desktop](https://www.docker.com/products/docker-desktop/)
- Access to a MySQL database instance.

---

## 📅 Clone Project

```bash
git clone https://github.com/AndreaPanza18/PollAI-Enhancement.git
cd PollAI-Enhancement
```

---

## 📃 Create an .env file

Go to the root of the project and create a `secrets.env` file from the provided example.

**Windows (PowerShell):**

```powershell
Copy-Item secrets.env.example secrets.env
```

**Linux / macOS:**

```bash
cp secrets.env.example secrets.env
```

Open `secrets.env` and configure the database connection parameters:

```properties
SPRING_DATASOURCE_URL=jdbc:mysql://your-host:3306/your-database
SPRING_DATASOURCE_USERNAME=your_username
SPRING_DATASOURCE_PASSWORD=your_password

EUREKA_PORT=8761
UOVA_SERVICE_PORT=8050
BACKEND_PORT=8060
FRONTEND_PORT=8081
```

Replace the placeholder values with the connection details of your MySQL instance.

**Important:** The MySQL database is hosted externally and is not included in the Docker Compose configuration. Make sure the database is accessible before starting the application.

Do not commit `secrets.env` or expose database credentials in the repository.

---

## 🐳 Open Docker Desktop

From the repository root, execute:

```bash
docker compose up --build
```

Docker Compose will automatically build and start the three application services:

| Service | Description | Port |
|---|---|---|
| `webapp` | Main PollAI application | `8060` |
| `eureka` | Service discovery | `8761` |
| `uova-service` | AI prediction microservice | `8050` |

The services communicate through the Docker Compose internal network.

---

## 👁️‍🗨️ Verify the services

Check the status of the containers:

```bash
docker compose ps
```

Inspect application logs:

```bash
docker compose logs -f
```

The application endpoints are:

- **PollAI Web Application:** http://localhost:8060
- **Eureka Dashboard:** http://localhost:8761
- **UovaService Health Check:** http://localhost:8050/health

---

## 🛑 Stop the application

To stop and remove the containers and the associated Compose network, execute:

```bash
docker compose down
```

To rebuild the images after modifying the source code:

```bash
docker compose up --build 
```

---

# 📃 License

This project is distributed under the [MIT License](LICENSE).


For further details about third-party dependencies, license compatibility assessments, technical verifications, and accepted licensing decisions, please refer to the following document:
[**Third-Party License Decisions**](THIRD-PARTY-NOTICES.md)