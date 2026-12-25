# REST Assured Contact List Tests

Automated API tests for the Contact List application using REST Assured and JUnit 5.

The tests are running against a free hosted application available at [https://thinking-tester-contact-list.herokuapp.com](https://thinking-tester-contact-list.herokuapp.com).
## Test Suite

| Test | Test method | Endpoint | Expected result |
|---|---|---|---|
| Create a new user | `createUser` | `POST /users` | Returns `201`; the response contains the created user's data and a token. |
| Reject an existing email | `userAlreadyExists` | `POST /users` | Returns `400` when the email is already in use. |
| Reject a user without a first name | `createUserWithoutName` | `POST /users` | Returns `400` when `firstName` is omitted. |
| Reject a user without a last name | `createUserWithoutLastName` | `POST /users` | Returns `400` when `lastName` is omitted. |
| Reject a user without a password | `createUserWithoutPassword` | `POST /users` | Returns `400` when `password` is omitted. |
| Reject a user without an email | `createUserWithoutEmail` | `POST /users` | Returns `400` when `email` is omitted. |

## Running the Tests

The API base URL is configured in `src/test/resources/config.properties` using an environment-specific key, such as `base.uri.hml`. The `env` system property selects the environment; it defaults to `hml`.

From the project root, run:

```bash
mvn test -Denv=hml
```
