# Agastya Trust Production Platform Starter

A deployment-oriented starter for Agastya Gramina Kala Shikshanas Seva Trust (R), based on the supplied design.

## Modules
- `frontend/`: responsive static frontend, bilingual UI toggle, volunteer form, gallery/news management demo, donation UI, SEO metadata, admin UI demo.
- `backend/`: Kotlin + Spring Boot REST API starter, PostgreSQL persistence, volunteer/news/gallery endpoints, donation-order placeholder.
- `infra/`: Docker Compose PostgreSQL and application configuration notes.

## Run frontend
```bash
cd frontend
python3 -m http.server 8000
```
Open `http://localhost:8000`.

## Run backend
Requires JDK 21 and Gradle (or use the Gradle wrapper when added).
```bash
cd backend
# create/use Gradle wrapper, then:
./gradlew bootRun
```
API default port: 8080. Configure database values from environment.

## Docker
```bash
docker compose -f infra/docker-compose.yml up -d postgres
```

## Production work required
- Configure trusted admin authentication/authorization (OAuth2/JWT), HTTPS, secrets management, rate limiting and backups.
- Configure Razorpay/other payment provider credentials, verify signatures and webhooks; no payment keys are included.
- Connect mail/SMS service for volunteer and contact submissions.
- Verify trust details, impact statistics, financial/registration compliance and donation eligibility before publishing.
- Admin demo stores data in localStorage only. Backend CRUD endpoints are scaffolded, but admin integration/auth is not complete.
