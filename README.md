# Full-Stack E-Commerce Platform

A graduate course project built with Angular 19 and Java 17 / Spring Boot. ECO demonstrates product browsing, a reactive shopping cart, customer authentication, order history, discount calculation, and Stripe payment processing.

## Deployment

- **Frontend (Vercel):** [anugular.vercel.app](https://anugular.vercel.app)
- **Backend (Google Cloud Run):** [angular-eco-backend](https://angular-eco-backend-556247673452.us-east1.run.app)
- **Database:** TiDB Cloud (MySQL-compatible)

These are the original deployment addresses; availability and parity with the final source code may vary.

## Features
- Product catalog with keyword search, category filters, pagination, and product details.
- Reactive cart and checkout forms with country/state selection.
- Okta OAuth 2.0 / OIDC authentication with protected order history and bearer-token interception.
- Stripe PaymentIntent-based checkout, backed by Spring Boot and persistent orders.
- Customer-type discounts implemented with the Strategy and Factory patterns (regular, student and VIP).
- JUnit tests for discount strategies, factory selection and discount service behavior.

## Architecture
- **Frontend:** Angular 19, TypeScript, RxJS, Angular Reactive Forms.
- **Backend:** Spring Boot, Java 17, Spring Data JPA/REST, Spring Security, Maven.
- **Database:** TiDB Cloud (MySQL-compatible) with a relational schema; sanitized demo catalog and reference data.
- **Integrations:** Okta and Stripe (test mode for development).

## Repository layout

```text
angular-eco/
  src/                     Angular application
  public/                  Static frontend files
  backend/                 Spring Boot application and tests
  database/schema-and-seed.sql  Sanitized schema and demo data
```

## Local setup

Prerequisites: Node.js compatible with Angular 19, npm, Java 17, MySQL, and your own Okta SPA and Stripe test credentials.

1. Create an empty MySQL database named `full-stack-ecommerce` and import `database/schema-and-seed.sql`. The script contains no customer, address or order records.
2. Configure the backend environment variables: `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `OKTA_CLIENT_ID`, `OKTA_ISSUER`, `STRIPE_SECRET_KEY`. The local frontend origin defaults to `https://localhost:4200`.
3. Generate a local PKCS12 keystore and set `SSL_KEYSTORE` (a file URI), `SSL_KEYSTORE_PASSWORD`, and optionally `SSL_KEY_ALIAS` (default: luv2code). Keep the keystore outside Git.
4. From `backend/`, run `./mvnw spring-boot:run` (Windows: `mvnw.cmd spring-boot:run`). The local API uses `https://localhost:8443/api`.
5. Set your own Okta issuer and SPA client ID in `src/app/config/my-app-config.ts`. Set your Stripe **publishable test key** and API URL in both `src/environments/environment*.ts` files. Register `https://localhost:4200/login/callback` in your Okta SPA.
6. Generate a trusted local TLS certificate and private key at `ssl-localhost/localhost.crt` and `ssl-localhost/localhost.key` (both ignored by Git).
7. In the repository root, run:

```bash
npm ci
npm start
```

Open https://localhost:4200. Trust your own local development certificates through your normal local development setup.

## Tests and builds

- Frontend: `npm test` and `npm run build`
- Backend: from `backend/`, run `./mvnw test` (Windows: `mvnw.cmd test`). Integration tests may require a configured database and authentication/payment settings.

The backend also includes a `prod` Spring profile for environment-based deployment configuration. Configure the frontend API URL and Okta redirect URI for your deployment.

## Security and demo data

This public version intentionally excludes private keys, local certificates, real service credentials, IDE metadata, and customer/order records. Never commit database passwords, Stripe secret keys or private certificates. Use your own test credentials and local configuration.
