# demoemail

Projekt demonstracyjny (2019): wysyłanie maili ze Spring Boot (`JavaMailSender` + szablon Thymeleaf) oraz czystym JavaMail API (`SendMail`).

## Konfiguracja

Dane konta SMTP podawane są wyłącznie przez zmienne środowiskowe (nie trzymaj ich w repozytorium):

| Zmienna | Opis |
| --- | --- |
| `MAIL_USERNAME` | login konta SMTP (np. adres Gmail) |
| `MAIL_PASSWORD` | hasło aplikacji (Gmail: "App password") |
| `MAIL_TO` | (opcjonalnie) odbiorca dla `SendMail`, domyślnie `MAIL_USERNAME` |

## Uruchomienie

```bash
export MAIL_USERNAME=... MAIL_PASSWORD=...
./mvnw spring-boot:run
```

Testy wysyłające prawdziwe maile uruchamiają się tylko, gdy ustawiono `MAIL_PASSWORD`.
