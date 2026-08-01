# AI_NOTES.md

# AI Usage Notes

## 1. Which parts of the code were AI-generated vs. written by me

### AI-assisted
- Initial project structure suggestions.
- Sample controller and service method implementations.
- Swagger/OpenAPI integration guidance.
- Sample JUnit test cases.
- README template and documentation suggestions.

### Written and implemented by me
- Created the Spring Boot project and configured dependencies.
- Implemented the Expense model.
- Developed the complete service layer using an in-memory ArrayList.
- Implemented all REST API endpoints.
- Added request validation using Jakarta Validation.
- Integrated Swagger into the project.
- Fixed compilation and return type issues.
- Tested every API using Swagger.
- Executed and verified all JUnit tests.
- Organized the project structure and finalized the implementation.

---

## 2. What I validated, tested, or changed in the AI's output, and why

- Corrected method return types that caused compilation errors.
- Updated endpoint mappings to match the assignment requirements.
- Added validation annotations to improve input validation.
- Fixed service logic after testing with Swagger.
- Verified every endpoint manually using Swagger.
- Executed JUnit tests and confirmed all tests passed successfully.
- Reviewed the generated code and modified it where necessary to ensure it met the assignment requirements.

---

## 3. AI suggestions I decided not to use, and why

- AI suggested using an H2 database for storing expenses.
  - I did not use it because the assignment explicitly stated that an in-memory collection or local JSON file was sufficient.

- AI suggested implementing additional features beyond the assignment.
  - I chose to keep the project focused on the required functionality and implemented Swagger/OpenAPI as my optional bonus feature.
