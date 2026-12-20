
# AST Final Lab Project - Part A

## Shopping Cart Behaviour-Driven Development

This project uses Cucumber to perform Behaviour-Driven
Development testing on a Java-based shopping cart system.

## Requirements

- Java 17 or above
- Apache Maven
- Cucumber 7
- JUnit 5

## Setup

Open the project in IntelliJ IDEA as a Maven project
and allow Maven to download the required dependencies.

## Run Tests

Execute the following command in the project terminal:

    mvn test


## Running Tests Using Tags

The scenarios are organised into three groups:
smoke, regression and negative.

### Run Smoke Tests

    mvn test "-Dcucumber.filter.tags=@smoke"

### Run Regression Tests

    mvn test "-Dcucumber.filter.tags=@regression"

### Run Negative Tests

    mvn test "-Dcucumber.filter.tags=@negative"

### Exclude Negative Tests

    mvn test "-Dcucumber.filter.tags=not @negative"

### Run All Tests

    mvn clean test

## Configuration

The junit-platform.properties file contains the
default Cucumber configuration, including glue,
reporting output and tag filtering.




## Test Reports

Cucumber generates HTML and JSON reports automatically
after test execution.

To generate the reports, run:

    mvn clean test

Generated reports:

- HTML Report: reports/cucumber-report.html
- JSON Report: reports/cucumber-report.json

The HTML report can be opened in any web browser
to view scenario results, steps and execution status.





## Dependency Injection and Exception Testing

Cucumber PicoContainer is used for dependency injection.

The World class stores the shared Cart object and caught
exception. CartSteps and ExceptionSteps receive the same
World object through constructor injection.

Exception testing verifies the following exact messages:

- Quantity must be at least 1
- Maximum quantity is 10
- Invalid code

Exceptions are caught in When steps and their exact
messages are verified in Then steps.

The Before and After hooks ensure that each scenario
starts with a fresh cart and cleans up its state after
execution.
