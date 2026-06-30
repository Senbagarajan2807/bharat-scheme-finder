# Bharat Scheme Finder — Full-Stack Rebuild

A "Government Scheme Finder" web app: users enter age, income, state, and
category, and get back a list of government welfare schemes they're
eligible for.

## Tech Stack
- **Frontend:** HTML + CSS + Vanilla JavaScript (no frameworks)
- **Backend:** Java 17 + Spring Boot 3 (REST API)
- **Database:** PostgreSQL

## Project Structure

```
scheme-finder/
├── backend/                          # Spring Boot REST API
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/schemefinder/
│       │   ├── SchemeFinderApplication.java   # entry point
│       │   ├── controller/                    # REST endpoints (HTTP layer)
│       │   ├── service/                       # business logic
│       │   ├── repository/                    # JPA data access
│       │   ├── entity/                        # DB-mapped classes
│       │   ├── dto/                            # request/response shapes
│       │   └── exception/                      # centralized error handling
│       └── resources/
│           ├── application.properties          # DB connection config
│           └── data.sql                         # sample data (auto-loaded)
├── database/
│   ├── schema.sql                    # manual schema reference
│   └── sample_data.sql               # same as backend/resources/data.sql
└── frontend/
    ├── index.html                    # Page 1: search form
    ├── results.html                  # Page 2: matching schemes list
    ├── details.html                  # Page 3: single scheme details
    ├── css/style.css
    └── js/
        ├── api.js                    # all fetch() calls live here
        ├── home.js
        ├── results.js
        └── details.js
```

## How the layers fit together (Clean Architecture)

```
Browser (HTML/JS)
      │  fetch()
      ▼
Controller   →  validates HTTP request, calls Service, returns JSON
      │
      ▼
Service      →  business rules (e.g. eligibility filtering, DTO mapping)
      │
      ▼
Repository   →  Spring Data JPA — generates SQL automatically
      │
      ▼
PostgreSQL   →  schemes / users tables
```

Each layer only talks to the one directly below it. This means, for
example, you could swap PostgreSQL for MySQL by changing only
`application.properties` — controllers and services wouldn't need to change.

## Setup Instructions

### 1. Database
Install PostgreSQL locally, then either:
- Run `database/schema.sql` manually (`psql -U postgres -f schema.sql`), or
- Just let Hibernate create the tables automatically (see below) — simplest
  for learning purposes.

Create the database:
```sql
CREATE DATABASE scheme_finder_db;
```

### 2. Backend
Edit `backend/src/main/resources/application.properties` if your Postgres
username/password differ from `postgres` / `postgres`.

```bash
cd backend
mvn spring-boot:run
```
- On first run, Hibernate creates the `schemes` and `users` tables
  (`spring.jpa.hibernate.ddl-auto=update`), then `data.sql` inserts the
  12 sample schemes automatically.
- API will be live at `http://localhost:8080/api`

### 3. Frontend
No build step needed — it's plain HTML/CSS/JS.
```bash
cd frontend
python3 -m http.server 5500
```
Then open `http://localhost:5500/index.html` in your browser.

(Any static file server works — VS Code's "Live Server" extension is fine too.)

## API Reference

| Method | Endpoint               | Description                          |
|--------|------------------------|---------------------------------------|
| GET    | `/api/schemes`         | List all schemes                     |
| GET    | `/api/schemes/{id}`    | Get one scheme's full details        |
| POST   | `/api/schemes/filter`  | List schemes matching user criteria  |
| POST   | `/api/users`           | (Optional) Save a user profile       |

**POST /api/schemes/filter** request body:
```json
{
  "age": 24,
  "income": 180000,
  "state": "Tamil Nadu",
  "category": "Education"
}
```
`state` and `category` are optional — omit or send `null` to skip that filter.

## Filtering logic (implemented as a JPQL query in `SchemeRepository`)
A scheme is "eligible" for a user when **all** of these hold:
- `user.age` is between the scheme's `min_age` and `max_age`
- `user.income` is less than or equal to the scheme's `max_income`
- `user.state` matches the scheme's `state`, OR the scheme's state is `"All"`
  (i.e. a national scheme open to every state)
- `user.category` matches the scheme's `category` (skipped if not provided)

## How the frontend talks to the backend (Integration)

1. `index.html` collects age/income/state/category in a form.
2. `home.js` validates the input client-side, stores it in
   `sessionStorage`, and redirects to `results.html`.
3. `results.js` reads that stored data and calls
   `SchemeAPI.filter(criteria)` from `api.js`, which does
   `fetch("http://localhost:8080/api/schemes/filter", { method: "POST", ... })`.
4. The JSON array of matching schemes is rendered as cards. Clicking a card
   links to `details.html?id=<schemeId>`.
5. `details.js` reads `id` from the URL query string and calls
   `SchemeAPI.getById(id)` → `GET /api/schemes/{id}`.

`@CrossOrigin(origins = "*")` on the controllers allows the frontend
(served from a different port, e.g. 5500) to call the backend (port 8080)
without the browser blocking it as a cross-origin request — this is what
you'd configure more strictly (specific origin, not `*`) in production.

## Things to try extending next
- Pagination on `/api/schemes` for large datasets
- A `GET /api/users/{id}/recommendations` endpoint that re-uses the saved
  user profile instead of re-entering it each time
- Swap `ddl-auto=update` for Flyway/Liquibase migrations for production use
- Add Spring Security if user accounts/login are needed
