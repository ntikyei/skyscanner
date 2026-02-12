# Hoenn Search Service

Dropwizard microservice for searching hotels and car rentals for cities in the Hoenn Archipelago.

## Java Version

- Build and run with Java `17` through `25` (Java `25` supported).

## API

- `POST /search`

Example:

```bash
curl -X POST "http://localhost:8080/search" \
  -H "Content-Type: application/json" \
  -d "{\"city\":\"petalborough\"}"
```

Response shape (array of `SearchResult`):

```json
[
  { "city": "petalborough", "kind": "hotel", "title": "Petalborough Gardens Hotel" },
  { "city": "petalborough", "kind": "rental_car", "title": "Petalborough Drive Co." }
]
```

## Run in IntelliJ IDEA

1. Open the project as a Maven project.
2. Use main class `com.skyscanner.hoenn.HoennSearchApplication`.
3. Program arguments:

```text
server config.yml
```

Application port: `8080`  
Admin/health port: `8081`

## Data Sources

- `src/main/resources/hotels.json`
- `src/main/resources/rental_cars.json`

You can override source locations in `config.yml`:

```yaml
hotelsSource: classpath:hotels.json
rentalCarsSource: classpath:rental_cars.json
```

`classpath:` and filesystem paths are both supported.
