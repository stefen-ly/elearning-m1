# E-learning BFF gateway

The gateway runs on port `8181`, forwards `/api/**` to the e-learning service
on port `8282`, and forwards all other requests to the Next.js application on
port `3000`.

## Keycloak configuration

The gateway does not contact Keycloak during application startup. Login still
requires Keycloak and the `rentiq-app` realm to be available. Configure the
OAuth client with environment variables:

```text
KEYCLOAK_BASE_URL=http://localhost:8889
KEYCLOAK_REALM=rentiq-app
BFF_KEYCLOAK_CLIENT_ID=rentiq-client
BFF_KEYCLOAK_CLIENT_SECRET=<client-secret>
```

The Keycloak client must allow this redirect URI:

```text
http://localhost:8181/login/oauth2/code/keycloak
```

Start Keycloak before testing login. The local Keycloak container is defined
in `../e-learning-service/docker-compose.yaml`.
