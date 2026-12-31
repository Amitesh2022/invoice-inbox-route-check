# Invoice Inbox Route Check

Help finance teams confirm fictional test invoices reach the intended accounting queue before signing off a routing check.

## Live demo

[Watch the walkthrough](docs/demo.webm). Run both services below to try it locally. There is no hosted version.

## Screenshots

![Routing checks queue](docs/screenshot.png)
![Routing check editor](docs/editor.png)

## Main features

- Search by title, team, notes or reference, filter by destination queue and progress, and sort by date, title, recorded value or work left.
- Create and edit items with unique references and two checked values.
- Review completed evidence and export it as CSV.

## Technology used

Vue, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. In the project folder run `npm ci`, then `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Help finance teams confirm fictional test invoices reach the intended accounting queue before signing off a routing check. [Official background](https://einvoice.belgium.be/en/FAQ/general-questions-about-peppol).

## Key workflows

Compare the intended destination with the observed test inbox. Use only fixture IDs and team names, not real invoice data. Confirm a check once all expected destinations have been matched and the result is noted. This app does not connect to Peppol or send invoices. Open Confirmed routes to read and export the evidence.

## Framework highlights

Vue uses the Composition API, computed values and keyed templates.

## Java backend highlights

`GET /api/records` lists and searches records and supports a stage filter. `POST /api/records` creates, `PUT /api/records/{id}` updates, and `GET /api/health` reports service health. The backend checks the completion rule and rejects duplicate references.

## Architecture and state flow

The queue, editor, guide and results have separate hash routes. The frontend calls Spring Boot through the development proxy, displays the saved response and keeps records in H2 through a controller, service and JDBC data layer.

## Accessibility and responsive behaviour

The interface labels fields, shows keyboard focus, announces saves and errors, and stacks the queue on small screens.

## Verification commands

- `npm test`, `npm run lint --if-present` and `npm run build`.
- In `backend/`, run `mvn verify`.

## Structure

- `src/`: interface, state and frontend tests.
- `backend/`: Java API, rules, database and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

This sample uses fictional records in a single workspace without accounts or live integrations.

## Roadmap

Attach a redacted test manifest and compare routes across accounting environments.
