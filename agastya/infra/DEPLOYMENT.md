# Deployment checklist

1. Set a strong database password and deploy PostgreSQL privately.
2. Deploy backend behind HTTPS/reverse proxy and configure CORS narrowly for your domain.
3. Add migrations (Flyway/Liquibase) and remove `ddl-auto:update`.
4. Implement authenticated admin roles; restrict `/api/volunteers` GET and all content write endpoints.
5. Add provider-specific donation order and webhook signature validation. Never mark a donation successful based on browser callbacks alone.
6. Add email notifications, privacy notice, consent, data retention, spam controls and backups.
7. Replace sitemap placeholder `example.org` with the final domain; set canonical URLs and social metadata.
8. Review and verify all trust registration, impact numbers, images, donation/ tax claims and permissions.
