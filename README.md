# Toolshop Test Automation Framework

Test automation framework for https://practicesoftwaretesting.com/ (Toolshop).
EPAM Automated Testing in Java course task. Based on my previous WebDriver task.

## Run

Java 21 and Maven.

    mvn test

Parameters:
- `-Dbrowser` – chrome (default), firefox, edge
- `-Denvironment` – dev (default), qa
- `-Dsuite` – regression (default), smoke

Example:

    mvn test -Dsuite=smoke -Dbrowser=firefox -Denvironment=qa

## Logs and screenshots

Logs: console and `logs/toolshop.log` (new file every day).
Screenshots of failed tests: `target/screenshots/`.

## Jenkins

Pipeline is in `Jenkinsfile`. It shows a test results graph and saves screenshots and logs as artifacts.

## Scenarios

### 1. Thor Hammer limit
1. Open the home page
2. Set sorting, category Hammer and max price
3. Verify that Thor Hammer is in the list
4. Open Thor Hammer, set quantity to 2, click Add to cart
5. Verify the error message and that the cart icon is not shown

### 2. Registration
1. Register a new user with a random email
2. Log in
3. Verify the user name in the header
4. Open Profile and verify first name, last name, email and phone

### 3. Contact message
Precondition: a new user is registered and logged in
1. Open Contact, choose a subject, enter a message, click Send
2. Verify the success message
3. Open My messages and verify the subject
4. Open Details and verify the message text

## Notes

It is a public demo site. Other users can change data on the site, so tests can fail because of it.