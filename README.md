# Candidate Matcher Application

## The epic 
A backend system for a recruitment platform helping companies match candidates to relevant skills and technologies. 
Users can browse, create, update, and delete candidates and skills, view their market insights, and analyze top talent.


## Tech stack
The system exposes REST endpoints via Javalin, uses JPA/Hibernate for persistence, 
integrates with an external Skill Stats API, and includes JWT-based authentication and REST testing.
Also, Sl4j and logback for logging; lombok for boilerplate; Hartmannsolution for JWT generation and security; 
bCrypt for password hashing and salting; 
Maven shaders included in to get fat jar (.class files + pom.xml dependencies in one), in case of deployment.


## Non-functional requirements

| Category | Requirement | Key Components / Technologies | Status |
| :--- | :--- | :--- | :---: |
| **Architecture & Technology** | The backend must be built using Java, Javalin, and JPA/Hibernate. | `Java`, `Javalin`, `JPA`, `Hibernate` | [ ] |
| **Data Persistence** | Entities and DAOs must use JPA annotations and connect through a Hibernate configuration. | `JPA Annotations`, `Hibernate Config`, `Entity`, `DAO` | [ ] |
| **DTO Usage** | All REST communication must use DTOs to decouple internal entities from exposed data. | `DTO`, `REST`, `Decoupling` | [ ] |
| **API Design** | The system must expose RESTful endpoints that conform to standard HTTP methods. | `REST`, `HTTP Methods (GET, POST, PUT, DELETE)` | [ ] |
| **Error Handling & Validation** | All exceptions must be returned as structured JSON objects with appropriate HTTP status codes. | `JSON Error Objects`, `HTTP Status Codes`, `Input Validation` | [ ] |
| **External Integration** | The system must consume an external Skill Stats API to enrich candidates’ skills with market data. | `External API Consumption`, `HTTP Client` | [ ] |
| **Testing** | Each REST endpoint must be tested using JUnit and Rest Assured, including data setup and teardown. | `JUnit`, `Rest Assured`, `Integration Testing` | [ ] |
| **Security** | The system must implement JWT authentication, support role-based access control, and secure all endpoints except login and register. | `JWT`, `Role-Based Access Control (RBAC)` | [ ] |
| **Documentation** | The system must include a clear README.md with a status overview and notes about any important design decisions. | `README.md`, `Project Status`, `Design Decisions` | [ ] |
| **Maintainability** | Code should be modular, with a clean separation between layers (Controller, DAO, DTO, Entity, Routes). | `Layered Architecture`, `Modularity`, `Separation of Concerns` | [ ] |
| **Reliability** | Unit and integration tests must be performed for all critical business logic and API endpoints. | `Unit Testing`, `Integration Testing`, `Test Coverage` | [ ] |
| **Data Integrity** | Deleting a candidate or skill must handle cascading relationships correctly and safely. | `Cascading Operations`, `Data Safety`, `Foreign Keys` | [ ] |


## Project User Stories & Implementation Notes

### US-1: Configure Database and Entities
> **As a** system administrator,
> **I want to** configure the database connection and entity management using Hibernate,
> **so that** the application can persist and retrieve candidate and skill data reliably.

**Acceptance Criteria:**
- The system must include entities for `Candidate`, `Skill`, and the join table `CandidateSkill`.
- The system must initialize with sample data via a `Populator` class.

**Notes & Suggestions:**
- **Candidate:** `name`, `phone`, `education background`.
- **Skill:** `name`, `category` (enum), `description`, `slug`.
- **Relationship:** Many-to-Many between `Candidate` and `Skill`.
- **Suggested Skill Categories:**
  | Enum Value | Example Skills | Description |
  | :--- | :--- | :--- |
  | `PROG_LANG` | Java, Python, C#, JavaScript | General-purpose programming languages |
  | `DB` | PostgreSQL, MySQL, MongoDB | Databases and data storage technologies |
  | `DEVOPS` | Docker, Kubernetes, GitHub Actions | Tools and practices for CI/CD |
  | `FRONTEND` | HTML, CSS, TypeScript, Vue.js | Front-end and UI-related technologies |
  | `TESTING` | JUnit, Cypress, Jest | Tools and frameworks for testing |
  | `DATA` | Pandas, TensorFlow, Power BI | Data science and machine learning tools |
  | `FRAMEWORK` | Spring Boot, React, Angular | Application frameworks and libraries |

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-2: Implement Data Access Objects (DAOs)
> **As a** developer,
> **I want to** create, read, update, and delete candidate and skill records through DAOs,
> **so that** I can manage data consistently across the application.

**Acceptance Criteria:**
- `CandidateDAO` implements CRUD and allows linking candidates and skills.
- `SkillDAO` implements basic CRUD as needed.
- DTOs are used for all data exchange between layers.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-3: Create Candidate REST Endpoints
> **As a** REST API consumer,
> **I want to** manage candidates using HTTP endpoints,
> **so that** I can perform standard CRUD operations and attach skills to candidates.

**Acceptance Criteria:**
- `GET /candidates` returns all candidates.
- `GET /candidates/{id}` returns candidate details including skills.
- `POST /candidates` creates a candidate.
- `PUT /candidates/{id}` updates a candidate.
- `DELETE /candidates/{id}` deletes a candidate.
- `PUT /candidates/{candidateId}/skills/{skillId}` links an existing skill to a candidate.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-4: Filter Candidates by Skill Category
> **As a** recruiter,
> **I want to** view and filter candidates by skill category,
> **so that** I can find candidates with specific expertise areas.

**Acceptance Criteria:**
- `GET /candidates?category={category}` filters candidates based on their skills’ category using JPA or streams.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-5: Enrich Skills with External Market Data
> **As a** recruiter,
> **I want to** see market insights (popularity and salary) for each candidate’s skills,
> **so that** I can assess how valuable their skill set is.

**Acceptance Criteria:**
- When retrieving a candidate by ID, the response must include enriched skill data from the external Skill Stats API.
- Each skill in the response must include `popularityScore` and `averageSalary`.
- If a candidate has no skills, enrichment returns an empty list.
- If a skill is unknown in the external API, it is returned without enrichment data.

**External API Details:**
- **Endpoint:** `https://apiprovider.cphbusinessapps.dk/api/v1/skills/stats?slugs={slug1},{slug2}`
- **Sample Response:**
  ```json
  {
    "data": [
      { "slug": "java", "popularityScore": 93, "averageSalary": 120000 },
      { "slug": "spring-boot", "popularityScore": 88, "averageSalary": 115000 }
    ]
  }
  ```
- **Note:** Remember to configure `ObjectMapper` for `ZonedDateTime` if needed.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-6: Report Top Candidate by Popularity
> **As an** analyst,
> **I want to** see the candidate with the highest average popularity score,
> **so that** I can identify top talent.

**Acceptance Criteria:**
- Endpoint `GET /reports/candidates/top-by-popularity` returns JSON with the candidate’s ID and average popularity score.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-7: Create Automated Tests for Endpoints
> **As a** tester,
> **I want** automated tests for all REST endpoints,
> **so that** the application’s functionality is verified and regressions are avoided.

**Acceptance Criteria:**
- Each endpoint has corresponding unit/integration tests.
- Tests set up mock data and verify JSON responses and status codes.
- Candidate-by-ID tests confirm enrichment data is included.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---
### US-8: Secure API with JWT
> **As a** secure API consumer,
> **I want to** log in and access protected endpoints using a JWT token,
> **so that** only authorized users can modify or view sensitive data.

**Acceptance Criteria:**
- `POST /login` authenticates and returns a JWT.
- Protected endpoints validate the token and enforce roles.
- Unauthorized requests return `401 Unauthorized`.
- Tests verify secure access behavior.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

---

### Option 2: Collapsible Sections Layout

This format is excellent for a `README.md` file, as it keeps the document clean and easy to navigate. Readers can expand only the sections they are interested in.

<details>
<summary><strong>US-1: Configure Database and Entities</strong></summary>

> **As a** system administrator,
> **I want to** configure the database connection and entity management using Hibernate,
> **so that** the application can persist and retrieve candidate and skill data reliably.

**Acceptance Criteria:**
- The system must include entities for `Candidate`, `Skill`, and the join table `CandidateSkill`.
- The system must initialize with sample data via a `Populator` class.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-2: Implement Data Access Objects (DAOs)</strong></summary>

> **As a** developer,
> **I want to** create, read, update, and delete candidate and skill records through DAOs,
> **so that** I can manage data consistently across the application.

**Acceptance Criteria:**
- `CandidateDAO` implements CRUD and allows linking candidates and skills.
- `SkillDAO` implements basic CRUD as needed.
- DTOs are used for all data exchange between layers.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-3: Create Candidate REST Endpoints</strong></summary>

> **As a** REST API consumer,
> **I want to** manage candidates using HTTP endpoints,
> **so that** I can perform standard CRUD operations and attach skills to candidates.

**Acceptance Criteria:**
- `GET /candidates` returns all candidates.
- `GET /candidates/{id}` returns candidate details including skills.
- `POST /candidates` creates a candidate.
- `PUT /candidates/{id}` updates a candidate.
- `DELETE /candidates/{id}` deletes a candidate.
- `PUT /candidates/{candidateId}/skills/{skillId}` links an existing skill to a candidate.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-4: Filter Candidates by Skill Category</strong></summary>

> **As a** recruiter,
> **I want to** view and filter candidates by skill category,
> **so that** I can find candidates with specific expertise areas.

**Acceptance Criteria:**
- `GET /candidates?category={category}` filters candidates based on their skills’ category.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-5: Enrich Skills with External Market Data</strong></summary>

> **As a** recruiter,
> **I want to** see market insights (popularity and salary) for each candidate’s skills,
> **so that** I can assess how valuable their skill set is.

**Acceptance Criteria:**
- When retrieving a candidate by ID, the response must include enriched skill data from the external Skill Stats API.
- Each skill in the response must include `popularityScore` and `averageSalary`.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-6: Report Top Candidate by Popularity</strong></summary>

> **As an** analyst,
> **I want to** see the candidate with the highest average popularity score,
> **so that** I can identify top talent.

**Acceptance Criteria:**
- Endpoint `GET /reports/candidates/top-by-popularity` returns JSON with the candidate’s ID and average popularity score.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-7: Create Automated Tests for Endpoints</strong></summary>

> **As a** tester,
> **I want** automated tests for all REST endpoints,
> **so that** the application’s functionality is verified and regressions are avoided.

**Acceptance Criteria:**
- Each endpoint has corresponding unit/integration tests.
- Tests verify JSON responses, status codes, and enrichment data.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>

<details>
<summary><strong>US-8: Secure API with JWT</strong></summary>

> **As a** secure API consumer,
> **I want to** log in and access protected endpoints using a JWT token,
> **so that** only authorized users can modify or view sensitive data.

**Acceptance Criteria:**
- `POST /login` authenticates and returns a JWT.
- Protected endpoints validate the token and enforce roles.
- Unauthorized requests return `401 Unauthorized`.

**Implementation Notes:**
> _(Your notes on what was done, design decisions, or challenges faced go here.)_

</details>


