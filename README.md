# Hero Cycle Pricing Engine

## Project Overview

Hero Cycle Pricing Engine is a Full Stack web application developed to help sales teams manage bicycle parts and calculate pricing efficiently. The application replaces manual Excel-based pricing with an interactive system where users can add, update, delete, and view parts while instantly calculating the final selling price.

## Features

- Add a new bicycle part
- View all available parts
- Update existing part details
- Delete parts
- Calculate final price
- Input validation
- Exception handling
- Interactive web interface

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- HTML
- CSS
- JavaScript
- Maven

## Project Structure

src/main/java
- controller
- service
- repository
- entity
- dto
- exception

src/main/resources
- templates
- static/css
- static/js

## How to Run

1. Clone the repository.
2. Open the project in Eclipse.
3. Configure PostgreSQL.
4. Update `application.properties`.
5. Run the Spring Boot application.
6. Open `http://localhost:8080`.

## API End points

- POST /parts
- GET /parts
- PUT /parts/{id}
- DELETE /parts/{id}
- POST /pricing

## Future Improvements

- User authentication
- Multiple cycle configurations
- Price history tracking
- Search and filter
- Responsive UI

## Screenshots

Screenshots are available in the screenshots folder.