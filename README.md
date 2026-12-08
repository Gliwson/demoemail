# demoemail

Demo Spring Boot (2.2, Java 8+) wysylajace e-mail HTML (szablon Thymeleaf) przez SMTP.

## Konfiguracja

Dane SMTP przekazuj tylko przez zmienne srodowiskowe (zob. `.env.example`):
`MAIL_USERNAME`, `MAIL_PASSWORD` (dla Gmaila haslo aplikacji), `MAIL_TO`, opcjonalnie `MAIL_HOST`, `MAIL_PORT`, `MAIL_FROM`, `MAIL_REPLY_TO`.

## Uruchomienie

```bash
export MAIL_USERNAME=... MAIL_PASSWORD=... MAIL_TO=...
./mvnw spring-boot:run
curl -X POST http://localhost:8080/   # wysyla wiadomosc na MAIL_TO
./mvnw test
```
