# Animal Registration REST (Part 3)

Endpoints (HTTPS on port 8443):

- `POST /animals` – body: `{ "date":"2025-11-07", "weight":150, "registrationNumber":"DK-ABC-001", "origin":"Farm-42" }`
- `GET /animals/{registrationNumber}`
- `GET /animals?date=2025-11-07`
- `GET /animals?origin=Farm-42`

## SSL Setup
Generate a self-signed keystore and place it at `src/main/resources/keystore.jks`:

```
keytool -genkeypair -alias selfsigned -keyalg RSA -keysize 2048 -storetype JKS -keystore src/main/resources/keystore.jks -validity 3650 -storepass changeit -keypass changeit -dname "CN=localhost, OU=IT, O=Local, L=City, S=State, C=DK"
```

## Tests
Use Postman:
- Create a collection with the 4 endpoints.
- Disable SSL verification or import the self-signed cert.

JUnit test examples can be added to `src/test/java` if needed.
