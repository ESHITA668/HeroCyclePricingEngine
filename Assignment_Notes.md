# Hero Cycle Pricing Engine - Assignment Notes

## 1. Questions Considered

- Should the system allow adding new bicycle parts?
- Can an existing part be updated?
- Should duplicate parts be allowed?
- How should the final price be calculated?
- What should happen if an invalid Part ID is entered?
- Should the UI be simple for sales users?
- How should pricing be displayed to the user?

## 2. Assumptions

- Every part has a unique ID.
- Each part belongs to one category.
- Price values are positive.
- Sales users only need basic CRUD operations.
- Final price is calculated using tax and discount.
- PostgreSQL stores all part information.

## 3. Solution Approach

- Create REST APIs using Spring Boot.
- Store data using PostgreSQL and Spring Data JPA.
- Build a simple HTML/CSS/JavaScript interface.
- Implement CRUD operations.
- Add pricing calculation.
- Handle invalid requests using exception handling.

## 4. Pseudocode

START

Load application

IF user adds part
    Save part to database
ENDIF

IF user requests all parts
    Fetch all parts
ENDIF

IF user updates part
    Update database
ENDIF

IF user deletes part
    Delete record
ENDIF

IF user calculates price
    Fetch selected part
    Apply tax
    Apply discount
    Display final price
ENDIF

END

## 5. Challenges

- Connecting frontend with backend.
- Handling exceptions.
- Integrating PostgreSQL.
- Building a simple interactive UI.

## 6. Future Improvements

- Login system
- Search functionality
- Multiple cycle configurations
- Price history
- Better dashboard