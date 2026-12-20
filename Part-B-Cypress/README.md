# Cypress End-to-End Testing

## Project Overview

This project uses Cypress to perform functional testing of the SauceDemo website.

Website: https://www.saucedemo.com/

## Requirements

- Node.js
- npm
- Cypress

## Installation

Run the following command:

`npm install`

## Running Tests

To open Cypress in interactive mode:

`npx cypress open`

To execute all tests in the terminal:

`npx cypress run`

## Task 1 — Functional Testing

Six test cases were implemented:

- Valid login
- Invalid login
- Empty login fields
- Menu navigation
- Multiple page navigation
- Checkout form submission

All test files are located inside the cypress/e2e directory.
## Task 2 — Assertions, Aliases and Custom Commands

Task 2 covers advanced Cypress testing features:

- Visibility, text and attribute assertions.
- Negative assertions using not.exist.
- Aliases for reusing web elements.
- A custom login command.
- A beforeEach hook for repeated test setup.

The custom login command is implemented in cypress/support/commands.js.

### Running Task 2 Tests

To execute all tests:

`npx cypress run`

To execute only Task 2 tests:

`npx cypress run --spec "cypress/e2e/assertions.cy.js,cypress/e2e/negative-assertion.cy.js,cypress/e2e/alias.cy.js,cypress/e2e/custom-command.cy.js"`