# Travel Booking API

A travel booking REST API built with Java and Spring Boot. This is a personal learning project and is in progress.

## Features

- List trips and get a trip by ID
- Create and delete trips
- Search by destination, with an optional maximum price
- Error responses for missing (404) and duplicate (409) trips

Trips are stored in PostgreSQL.

## Tech stack

Java 17, Spring Boot 4, Spring Data JPA, PostgreSQL, Maven

## Run it

You need JDK 17 or later and a PostgreSQL server on `localhost:5432`.

Create the database:

```bash
psql -d postgres -c "CREATE DATABASE travel;"
```

The app logs in with your operating system username and no password. To use another account, set the `DB_USER` and `DB_PASSWORD` environment variables.

Then start the app:

```bash
./mvnw spring-boot:run
```

The app starts on `http://localhost:8080`.

## Endpoints

| Method | Path | Description | Success |
|---|---|---|---|
| GET | `/trips` | List all trips | 200 |
| GET | `/trips/{id}` | Get one trip | 200 |
| GET | `/trips/search?destination=Goa&maxPrice=20000` | Search trips (`maxPrice` is optional) | 200 |
| POST | `/trips` | Create a trip | 201 |
| DELETE | `/trips/{id}` | Delete a trip | 204 |

Example:

```bash
curl -i -X POST http://localhost:8080/trips \
  -H 'Content-Type: application/json' \
  -d '{"id":4,"destination":"Kerala","price":8000}'
```

## Tests

```bash
./mvnw test
```

## Roadmap

- [x] Store trips in PostgreSQL
- [ ] Bookings and cancellation
- [ ] Validation and tests
- [ ] Login with JWT
- [ ] AI travel agent
- [ ] Deployment
