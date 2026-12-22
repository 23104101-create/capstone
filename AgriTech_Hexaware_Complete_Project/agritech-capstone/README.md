# AgriTech Precision Farming and Farm-to-Market Platform

**Hexaware Final Capstone | Java 21 + MySQL 8.4 | Console application**

## 1. Project scope
This project implements the supplied Hexaware case study: farmer/plot/crop registration, crop-cycle planning, input-cost tracking, harvest and produce-lot listing, buyer sales with commission, crop-cycle profit, and reports R1–R3. It is a layered console application; no GUI, web page or REST API is included.

## 2. Technology
- JDK 21 or later
- Maven 3.9+
- MySQL 8.0+ (tested SQL syntax targets MySQL 8.4)
- JDBC / MySQL Connector/J 9.2.0
- JUnit 5

## 3. Database setup
1. Start MySQL and open MySQL Workbench.
2. Run scripts in order: `sql/01_schema.sql`, `sql/02_sample_data.sql`, `sql/03_reports.sql`.
3. The schema creates `agritech_db`, nine relational entities, foreign keys, checks, indexes and view `v_crop_cycle_profit`.
4. Update `src/main/resources/db.properties` with your local MySQL host, port, database, username and password. Never commit real credentials.

## 4. Run
From this folder:
```bash
mvn clean test
mvn exec:java
```
Use menu choices 1–12. IDs for existing master records can be found in MySQL Workbench; sample records use IDs 1–5. Register records first when testing new workflows.

## 5. Functional requirements
| Ref | Implementation |
|---|---|
| FR1 | Register farmer, plot and crop |
| FR2 | Plan crop cycle and log input usage/cost |
| FR3 | Record harvest and list produce lots |
| FR4 | Record sale to buyer; apply commission and decrement available quantity in one transaction |
| FR5 | Calculate net crop-cycle profit from revenue minus input cost and commission |

## 6. Business rules
- BR1: overlapping crop cycles on the same plot are rejected.
- BR2: restricted pesticide usage on or after the 14-day cutoff before expected harvest is rejected; it must be earlier than `expected_harvest_date - 14 days`.
- BR3: a lot cannot exceed harvested quantity.
- BR4: sale unit price cannot be below the lot reserve price.

Each violation raises a project-specific exception. SQL uses prepared statements. Sale creation and inventory update are committed together or rolled back together.

## 7. Reports
- R1: yield per acre per crop.
- R2: input cost versus revenue, commission and profit per crop cycle.
- R3: crops ranked by total profit.

The report SQL is in `sql/03_reports.sql`; the application also exposes all three through the menu.

## 8. Project structure
```
src/main/java/com/hexaware/agritech/
  entity/       9 JavaBean entity classes
  dao/          AgriTechService interface and JDBC implementation
  exception/   base and specific checked exceptions
  util/         property reader and JDBC connection
  main/         menu-driven MainModule
src/test/java/  JUnit tests (17 test cases)
sql/            schema, sample data, report queries
 docs/          ER diagram
```

## 9. Assumptions
1. Commission is captured as a percentage on each sale; the default seed examples use 2%.
2. `input_usage` is the associative table for the crop-cycle/farm-input many-to-many relationship and stores application date, quantity and unit cost.
3. The yield report aggregates harvested quantity divided by the sum of plot acres for the crop's harvested cycles. For a production-grade analytics definition, weighted yield per acre can instead be calculated per cycle then aggregated.
4. A crop cycle is considered sold when all produce lots associated with it have zero available quantity.
5. The project supports the Farmer, Buyer and Agronomist roles as domain actors; authentication/role-based access was not required by the supplied case study.
6. MongoDB activity logging is not implemented because it applies only to the Python track.
7. The Java track is implemented with MySQL as required by the track mapping.

## 10. Unit tests
Run `mvn test`. `BusinessRulesTest` contains 17 tests for BR1–BR4, commission, profit, lifecycle ordering and numeric validation. These are focused rule/calculation tests; database integration tests should be run against a separate test schema before production deployment.

## 11. Demo guide (10 minutes)
1. Show the ER diagram and explain `input_usage` as the junction table.
2. Show schema constraints and the profit view in Workbench.
3. Register a farmer, plot and crop; plan a cycle.
4. Log normal input usage. Attempt restricted pesticide within 14 days of expected harvest and show the exception.
5. Record harvest. Attempt to list more than harvested quantity and show rejection.
6. List a valid lot. Attempt a sale below reserve price and show rejection.
7. Record a valid sale and explain transaction/rollback and commission.
8. Run profit calculation and reports R1–R3.
9. Run `mvn clean test` and show the passing JUnit report.

## 12. AI assistance disclosure
AI assistance was used to draft project scaffolding and documentation. The candidate must review, run, test, and be able to explain all submitted code, in line with the case-study instructions.
