# Travel Booking API

A travel booking REST API built with Java and Spring Boot. This is a personal learning project and is in progress.

## Features

- List trips and get a trip by ID
- Create and delete trips
- Search by destination, with an optional maximum price
- Error responses for missing (404) and duplicate (409) trips

Trips are stored in memory, so changes are lost when the app restarts.

## Tech stack

Java 17, Spring Boot 4, Maven

## Run it

You need JDK 17 or later.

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

- [ ] Store data in PostgreSQL
- [ ] Bookings and cancellation
- [ ] Validation and tests
- [ ] Login with JWT
- [ ] AI travel agent
- [ ] Deployment
