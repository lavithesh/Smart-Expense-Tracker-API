# AI_NOTES.md

# AI Usage Notes

## AI Tool Used

- ChatGPT

## AI-Assisted Sections

I used ChatGPT as a development assistant during the implementation of this project. AI was mainly used for:

- Discussing the overall project structure.
- Getting suggestions for REST API design.
- Reviewing and improving some service and controller methods.
- Assistance with Swagger/OpenAPI integration.
- Help in creating JUnit test cases.
- Assistance in preparing the README documentation.

## What I Implemented and Validated

The majority of the implementation, integration, debugging, and testing was completed by me.

I personally:

- Created the Spring Boot project and configured dependencies.
- Implemented the Expense model.
- Developed the service layer using an in-memory ArrayList for data storage.
- Implemented all required REST endpoints.
- Added request validation using Jakarta Validation.
- Integrated and configured Swagger/OpenAPI.
- Fixed compilation issues and return type mismatches.
- Tested every API using Swagger to verify correct functionality.
- Wrote, executed, and verified the JUnit test cases.
- Verified that all tests pass successfully.
- Organized the project according to the required submission structure.

## AI Suggestions I Did Not Use

- AI suggested using an H2 database for persistence.
- I chose not to use a database because the assignment explicitly stated that in-memory storage or a local JSON file was sufficient.
- AI suggested adding additional features beyond the assignment scope. I kept the implementation focused on the required functionality and selected Swagger/OpenAPI as the optional bonus feature.