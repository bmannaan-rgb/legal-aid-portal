# Legal Aid & Rights Awareness Portal — Spring Boot Backend

A beginner-friendly, well-structured **Java 17 + Spring Boot + MySQL** REST API backend for the **Legal Aid & Rights Awareness Portal (India)**.

> **Awareness Scope Disclaimer:** This platform provides general legal awareness and verified official resource links only. It does **not** provide personalised legal advice, automatically decide legal-aid eligibility, or directly connect users with lawyers.

---

## 1. Architecture & Request Flow (Frontend to Database)

The backend follows the standard **Controller → Service → Repository → Model → MySQL** layered architecture:

1. **Frontend (`HTML / CSS / JavaScript`)** sends an HTTP request using `fetch()` (e.g., `GET http://localhost:8080/api/rights/category/Consumer%20Rights`).
2. **`CorsConfig`** verifies that the frontend origin is permitted and allows `GET`, `POST`, and `OPTIONS` requests.
3. **Controller (`com.legalaid.controller`)** receives the HTTP request, binds path/query/JSON parameters, validates inputs (`@Valid`), and delegates to the Service layer.
4. **Service (`com.legalaid.service`)** runs business logic (input trimming/validation, throwing `ResourceNotFoundException` when IDs are missing, aggregating search results, or matching chatbot rules).
5. **Repository (`com.legalaid.repository`)** executes parameterized JPQL/JPA queries via Hibernate (preventing SQL injection).
6. **MySQL (`legal_aid_portal`)** stores and returns rows mapped to **Entity (`com.legalaid.model`)** objects.
7. **GlobalExceptionHandler (`com.legalaid.exception`)** catches errors (`404`, `400`, `500`) and returns clean JSON without exposing stack traces or database internals.

### Package & Class Summary

| Package | Class | Purpose |
|---|---|---|
| `com.legalaid` | `LegalAidApplication` | Spring Boot entry point (`main` method). |
| `com.legalaid.model` | `LegalRight`, `LegalAidInfo`, `OfficialResource`, `FAQ` | JPA entities mapped to `legal_rights`, `legal_aid_services`, `official_resources`, and `faqs`. |
| `com.legalaid.repository` | `RightsRepository`, `LegalAidRepository`, `ResourceRepository`, `FAQRepository` | Spring Data JPA repositories with parameterized keyword search queries. |
| `com.legalaid.service` | `RightsService`, `LegalAidService`, `ResourceService`, `FAQService`, `SearchService`, `ChatbotService` | Business logic for each module, multi-table keyword search, and rule-based chatbot replies. |
| `com.legalaid.controller` | `RightsController`, `LegalAidController`, `ResourceController`, `FAQController`, `SearchController`, `ChatbotController`, `HealthController` | Read-only REST endpoints (`GET`), `POST /api/chatbot/message`, and `GET /api/health`. |
| `com.legalaid.dto` | `ChatbotRequest`, `ChatbotResponse`, `SearchResponse`, `ApiErrorResponse` | Request/response payloads for chatbot, global search, and structured errors. |
| `com.legalaid.config` | `CorsConfig` | Configures CORS for the HTML/CSS/JS frontend. |
| `com.legalaid.exception` | `ResourceNotFoundException`, `GlobalExceptionHandler` | Centralised HTTP error responses (`404`, `400`, `405`, `500`). |

---

## 2. Prerequisites & MySQL Setup

### Prerequisites
- **Java 17** or later
- **Maven 3.8+**
- **MySQL 8.x** (running locally on port `3306`)

### Database Setup
Option A — **Automatic table & sample-data creation (Recommended):**
1. Ensure MySQL is running.
2. Create the database (or let `createDatabaseIfNotExist=true` in `application.properties` create it automatically):
   ```sql
   CREATE DATABASE IF NOT EXISTS legal_aid_portal
     CHARACTER SET utf8mb4
     COLLATE utf8mb4_unicode_ci;
   ```
3. Set your MySQL credentials as environment variables (do not hardcode passwords in git):
   - **Windows PowerShell:**
     ```powershell
     $env:DB_USERNAME="root"
     $env:DB_PASSWORD="your_mysql_password"
     ```
   - **macOS / Linux:**
     ```bash
     export DB_USERNAME=root
     export DB_PASSWORD=your_mysql_password
     ```
4. On startup, Hibernate creates/updates the 4 tables and `src/main/resources/data.sql` seeds verified sample records using `INSERT IGNORE`.

Option B — **Manual SQL setup:**
Run `database/mysql_setup.sql` followed by `src/main/resources/data.sql` in MySQL Workbench or the MySQL CLI:
```bash
mysql -u root -p < database/mysql_setup.sql
mysql -u root -p legal_aid_portal < src/main/resources/data.sql
```

---

## 3. Running the Backend Locally

From inside `backend/`:

```bash
mvn spring-boot:run
```

Or run without MySQL using the built-in H2 profile (MySQL compatibility mode):
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Or build and run the JAR:
```bash
mvn clean package
java -jar target/legal-aid-backend-1.0.0.jar
```

The server starts on **`http://localhost:8080`** (override with `SERVER_PORT`).

To run the automated integration test suite (uses H2 in-memory DB, no running MySQL required):
```bash
mvn test
```

---

## 4. API Endpoint Documentation

> **Read-only Data Integrity:** Public `POST`/`PUT`/`DELETE` endpoints for modifying official legal records are intentionally omitted so users cannot alter legal information.

### System Health Check (`/api/health`)
- `GET /api/health` — Returns service and database connectivity status (`200 OK` when reachable, `503 Service Unavailable` otherwise)

### Module 1: Legal Rights (`/api/rights`)
- `GET /api/rights` — Retrieve all legal rights (`200 OK`)
- `GET /api/rights/{id}` — Retrieve one legal right by ID (`200 OK`, `404 Not Found`)
- `GET /api/rights/categories` — Retrieve all distinct legal-right categories (`200 OK`)
- `GET /api/rights/category/{category}` — Filter by category (`Fundamental Rights`, `Consumer Rights`, `Women's Rights`, `Children's Rights`, `Senior Citizens' Rights`, `Workers' Rights`, `Rights related to police and legal procedures`)
- `GET /api/rights/search?keyword=...` — Keyword search (`200 OK`, `400 Bad Request` if blank)

### Module 2: Free Legal Aid (`/api/legal-aid`)
- `GET /api/legal-aid` — Retrieve all general free legal-aid entries (`200 OK`)
- `GET /api/legal-aid/{id}` — Retrieve one entry by ID (`200 OK`, `404 Not Found`)

### Module 3: Official Resources (`/api/resources`)
- `GET /api/resources` — Retrieve all official resources (NALSA, KSLSA, DLSAs, India Code, Department of Justice)
- `GET /api/resources/{id}` — Retrieve one official resource by ID (`200 OK`, `404 Not Found`)
- `GET /api/resources/search?keyword=...` — Search organisations (`200 OK`, `400 Bad Request` if blank)

### Module 4: FAQs (`/api/faqs`)
- `GET /api/faqs` — Retrieve all FAQs (`200 OK`)
- `GET /api/faqs/{id}` — Retrieve one FAQ by ID (`200 OK`, `404 Not Found`)
- `GET /api/faqs/search?keyword=...` — Search FAQs (`200 OK`, `400 Bad Request` if blank)

### Module 5: Global Search (`/api/search`)
- `GET /api/search?q=...` — Searches across Legal Rights, Free Legal Aid, Official Resources, and FAQs.

**Example Response (`GET /api/search?q=consumer rights`):**
```json
{
  "query": "consumer rights",
  "totalResults": 2,
  "results": [
    {
      "id": 3,
      "title": "Six Core Consumer Rights and Redressal",
      "description": "Consumers are protected against defective goods, deficient services, unfair trade practices, and misleading advertisements.",
      "category": "Consumer Rights",
      "contentType": "Legal Right",
      "pageIdentifier": "know-your-rights",
      "resourceEndpoint": "/api/rights/3"
    }
  ]
}
```

### Module 6: Chatbot Assistant (`/api/chatbot/message`)
- `POST /api/chatbot/message`

**Request:**
```json
{
  "message": "What is free legal aid?"
}
```

**Response (`200 OK`):**
```json
{
  "reply": "Free legal aid refers to legal assistance provided to eligible persons under the Legal Services Authorities Act, 1987 (guided by Article 39A of the Constitution)...",
  "topic": "Free Legal Aid",
  "disclaimer": "This chatbot provides general legal information only and does not provide professional legal advice.",
  "suggestedQuestions": [
    "What services are included in free legal aid?",
    "How do I contact NALSA or KSLSA?",
    "What is Article 39A of the Constitution?"
  ],
  "relatedPage": "free-legal-aid",
  "officialSourceUrl": "https://nalsa.gov.in"
}
```

### Error Response Example (`404` or `400`)
```json
{
  "timestamp": "2026-12-10T18:30:00Z",
  "status": 404,
  "error": "Not Found",
  "message": "Legal right not found with ID: 9999",
  "path": "/api/rights/9999",
  "validationErrors": null
}
```

---

## 5. Testing with Postman

Import **`postman/Legal_Aid_Portal.postman_collection.json`** directly into Postman (`File → Import`).
All requests use the collection variable `{{baseUrl}}` set to `http://localhost:8080`.

Recommended verification checklist:
1. Run `Get All Legal Rights`, `Get Legal Right by ID`, `Get Legal Rights by Category`, and `Search Legal Rights by Keyword`.
2. Run `Invalid - Missing Legal Right ID (404)` to confirm clean error JSON.
3. Run `Get All Free Legal Aid Information` and `Get Legal Aid Service by ID`.
4. Run `Get All Official Resources` and `Search Official Resources`.
5. Run `Get All FAQs` and `Search FAQs`.
6. Run `Search Across All Content` (`?q=consumer rights`) and `Invalid - Empty Search Query (400)`.
7. Run `Ask About Free Legal Aid`, `Ask About Police Arrest Rights`, and `Invalid - Empty Chatbot Message (400)`.

---

## 6. Connecting the Existing HTML/CSS/JS Frontend

Set a shared `API_BASE_URL` constant in your frontend JavaScript file (e.g., `js/api.js`):

```javascript
const API_BASE_URL = "http://localhost:8080/api";

// 1. Know Your Rights & Category Filter
async function loadRights(category = "All") {
  const url = category === "All"
    ? `${API_BASE_URL}/rights`
    : `${API_BASE_URL}/rights/category/${encodeURIComponent(category)}`;
  const response = await fetch(url);
  if (!response.ok) throw new Error("Failed to load legal rights");
  return response.json();
}

// 2. Free Legal Aid Page
async function loadLegalAidServices() {
  const response = await fetch(`${API_BASE_URL}/legal-aid`);
  if (!response.ok) throw new Error("Failed to load legal aid information");
  return response.json();
}

// 3. Contact & Resources Page
async function loadOfficialResources() {
  const response = await fetch(`${API_BASE_URL}/resources`);
  if (!response.ok) throw new Error("Failed to load official resources");
  return response.json();
}

// 4. FAQ Accordion
async function loadFaqs() {
  const response = await fetch(`${API_BASE_URL}/faqs`);
  if (!response.ok) throw new Error("Failed to load FAQs");
  return response.json();
}

// 5. Global Search Bar
async function searchPortal(query) {
  const response = await fetch(`${API_BASE_URL}/search?q=${encodeURIComponent(query)}`);
  if (!response.ok) {
    const err = await response.json();
    throw new Error(err.message || "Search failed");
  }
  return response.json();
}

// 6. Chatbot Widget
async function sendChatbotMessage(userMessage) {
  const response = await fetch(`${API_BASE_URL}/chatbot/message`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ message: userMessage })
  });
  if (!response.ok) {
    const err = await response.json();
    throw new Error(err.message || "Chatbot request failed");
  }
  return response.json();
}
```
