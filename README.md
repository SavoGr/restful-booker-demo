# Booker Demo Automation Project

This project demonstrates API automation for the [Restful Booker API](https://restful-booker.herokuapp.com/) using **Java**, **TestNG**, **RestAssured**, and **Allure** reports.

---

## Table of Contents

* [Project Overview](#project-overview)
* [Technologies](#technologies)
* [Project Structure](#project-structure)
* [Setup](#setup)
* [Running Tests](#running-tests)
* [Generating Allure Reports](#generating-allure-reports)
* [Notes](#notes)

---

## Project Overview

The project automates testing of the booker API, covering CRUD operations for bookings.


Test data is read from JSON files located in `src/test/resources`.

---

## Technologies

* Java 17
* Maven
* TestNG
* RestAssured (API testing)
* Jackson (JSON parsing)
* Allure TestNG (Reporting)
* Log4j + SLF4J (Logging)

---

## Project Structure

```
booker-demo/
├─ src/
│  ├─ main/
│  │  └─ java/...
│  ├─ test/
│  │  ├─ java/com/booker/demo/tests/
│  │  │  ├─ BaseTest.java
│  │  │  └─ BookingTests.java
│  │  └─ resources/
│  │     ├─ bookingData.json
│  │     └─ getBookingByIdData.json
├─ pom.xml
└─ README.md
```

---

## Setup

1. Clone the repository:

```bash
git clone <repository-url>
cd booker-demo
```

2. Make sure you have Java 17 and Maven installed.

3. Install project dependencies:

```bash
mvn clean install
```

---

## Running Tests

To run all tests with Maven:

```bash
mvn clean test
```

This will execute all TestNG tests under `src/test/java`.

---

## Generating Allure Reports

1. Ensure Allure TestNG listener is configured in `pom.xml`.
2. Run tests and generate Allure results:

```bash
mvn clean test "-Dallure.results.directory=target/allure-results"
```

3. Serve the Allure report in a browser:

```bash
mvn allure:serve
```

> This will open an interactive report showing test execution results.

---

## Notes

* Test data is stored in JSON files under `src/test/resources`.
* The project uses a **BaseTest** class to initialize the Booking client, Auth client, and test data.
* The `BookingTests` class contains all CRUD operations tests for bookings.
* Make sure the API server (`https://restful-booker.herokuapp.com`) is accessible when running tests.

---

## Authors

* Savo G

---

## License

This project is for demonstration purposes only.
