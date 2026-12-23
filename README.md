# REST Assured Contact List Tests

Automated API tests for the Contact List application using REST Assured and JUnit 5.

## Test Suite

| Test | Test method | Endpoint | Expected result                                                                   |
|---|---|---|-----------------------------------------------------------------------------------|
| Create a new user | `createUser` | `POST /users` | Returns `201`; the response contains the created user's first name and last name. |
| Reject an existing email | `userAlreadyExists` | `POST /users` | Returns `400` when the email is already in use.                                   |

## Running the Tests

The API base URL is configured in `src/test/resources/config.properties`.

From the project root, run:

```bash
mvn test
```
