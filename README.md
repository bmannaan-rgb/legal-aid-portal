# Legal Aid & Rights Awareness Portal (India)

A full-stack citizen legal-literacy and public-resource portal explaining basic Indian legal rights in plain English and guiding users to official free legal-aid authorities (**NALSA**, **KSLSA**, **DLSAs**, **India Code**, **NCH**, **NCW**, and **NCPCR**).

> **Awareness Scope Disclaimer:** This platform provides general legal awareness information and verified official resource links only. It does **not** provide personalised legal advice, automatically decide free legal-aid eligibility, or directly connect users with lawyers.

---

## Project Structure

```text
Legal-Aid And Right Awarness Portal/
├── backend/                          # Java 17+ / Spring Boot 3.4 REST API
│   ├── database/mysql_setup.sql      # Optional manual MySQL schema setup
│   ├── postman/                      # Postman API collection
│   ├── src/main/java/com/legalaid/   # Controllers, Services, Repositories, Models, Config, Exceptions
│   ├── src/main/resources/
│   │   ├── application.properties    # Default MySQL configuration (env-variable driven)
│   │   ├── application-h2.properties # Optional local H2 (MySQL-compatible) profile
│   │   └── data.sql                  # Verified seed dataset (INSERT IGNORE)
│   ├── src/test/                     # Spring Boot + MockMvc integration tests
│   ├── .env.example                  # Sample environment variables (no real secrets)
│   ├── pom.xml
│   └── README.md                     # Detailed backend API & architecture guide
├── frontend/                         # Responsive HTML5 / CSS3 / Vanilla JS Frontend
│   ├── assets/                       # Logo & civic-justice SVG illustrations
│   ├── css/style.css                 # Light & dark theme styling
│   ├── js/
│   │   ├── api.js                    # Centralized REST API client & error handler
│   │   ├── search.js                 # Global & hero keyword search (/api/search)
│   │   ├── chatbot.js                # Rule-based Rights Assistant (/api/chatbot/message)
│   │   ├── main.js                   # Dynamic page controllers (Rights, Legal Aid, Resources, FAQ)
│   │   └── theme.js                  # Light/Dark mode persistence
│   ├── index.html                    # Home page & global search
│   ├── rights.html                   # Know Your Rights (category filter, keyword search, detail modal)
│   ├── legal-aid.html                # Free Legal Aid guide & official programmes
│   ├── resources.html                # Official government portals & contacts
│   └── faq.html                      # Searchable & filterable FAQs
├── .gitignore
└── README.md
```

---

## Tech Stack

- **Frontend:** HTML5, CSS3, Vanilla JavaScript (`fetch` API), SVG assets, Light/Dark theme
- **Backend:** Java 17+, Spring Boot 3.4.3, Spring Web, Spring Data JPA (Hibernate), Bean Validation
- **Database:** MySQL 8.x (default) or H2 In-Memory DB in MySQL compatibility mode (`h2` profile)

---

## Prerequisites

- **Java 17** or later
- **Maven 3.8+**
- **MySQL 8.x** (optional if running with the `h2` profile)
- Any static HTTP server for the frontend (e.g., Python `http.server`, VS Code Live Server, or Node `serve`)

---

## Setup & Running Locally

### Quick Start (Windows)

Run `start-portal.bat` (or `.\start-portal.ps1`) from the repository root to start both the Spring Boot backend (`http://localhost:8080`) and the frontend (`http://localhost:5500`).

> If MySQL is not running on `localhost:3306` and no custom `DB_URL` or Spring profile is set, `LegalAidApplication` automatically falls back to the embedded `h2` profile (MySQL compatibility mode) and seeds the verified data so the app works immediately out of the box.

### 1. Start the Backend (`http://localhost:8080`)

#### Option A: With MySQL (Recommended for persistent DB)
1. Ensure MySQL is running on port `3306`.
2. Copy `backend/.env.example` values into your environment variables (never commit `.env` files):
   ```powershell
   $env:DB_USERNAME="root"
   $env:DB_PASSWORD="your_mysql_password"
   ```
3. Run the Spring Boot backend:
   ```bash
   cd backend
   mvn spring-boot:run
   ```
   Hibernate creates/updates the schema automatically (`createDatabaseIfNotExist=true`), and `data.sql` seeds the verified records.

#### Option B: Quick Local Run Without MySQL (`h2` Profile)
Run with the built-in H2 database in MySQL compatibility mode:
```bash
cd backend
mvn spring-boot:run -Dspring-boot.run.profiles=h2
```

Verify the backend health check at `http://localhost:8080/api/health`.

### 2. Start the Frontend (`http://localhost:5500`)

Serve the `frontend/` directory with any static web server (CORS is pre-configured in `CorsConfig.java` for `http://localhost:*` and `http://127.0.0.1:*`):

```bash
cd frontend
python -m http.server 5500
```

Then open **`http://localhost:5500`** in your browser.

> **API Base URL:** Configured in `frontend/js/api.js` (defaults to `http://localhost:8080/api`, or `/api` when served on port `8080`). Override with `<meta name="api-base-url" content="...">` or `window.PORTAL_API_BASE_URL` if deploying to another host.

---

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/health` | Service and database health check |
| `GET` | `/api/rights` | List all legal rights |
| `GET` | `/api/rights/{id}` | Get a legal right by ID |
| `GET` | `/api/rights/categories` | List distinct legal-right categories |
| `GET` | `/api/rights/category/{category}` | Filter legal rights by category |
| `GET` | `/api/rights/search?keyword=...` | Search legal rights by keyword |
| `GET` | `/api/legal-aid` | List free legal-aid programmes & guidance |
| `GET` | `/api/legal-aid/{id}` | Get legal-aid entry by ID |
| `GET` | `/api/resources` | List verified official resources |
| `GET` | `/api/resources/{id}` | Get official resource by ID |
| `GET` | `/api/resources/search?keyword=...` | Search official resources |
| `GET` | `/api/faqs` | List all FAQs |
| `GET` | `/api/faqs/{id}` | Get FAQ by ID |
| `GET` | `/api/faqs/search?keyword=...` | Search FAQs |
| `GET` | `/api/search?q=...` | Global keyword search across all modules |
| `POST` | `/api/chatbot/message` | Rule-based awareness assistant (`{ "message": "..." }`) |

---

## Running Automated Tests

```bash
cd backend
mvn test
```
Runs the full Spring Boot + MockMvc integration suite against H2 (`PortalApiIntegrationTest`).
