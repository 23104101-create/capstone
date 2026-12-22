# AgriTech ER Diagram

```mermaid
erDiagram
 FARMER ||--o{ PLOT : owns
 PLOT ||--o{ CROP_CYCLE : hosts
 CROP ||--o{ CROP_CYCLE : planted_as
 CROP_CYCLE ||--o{ INPUT_USAGE : consumes
 FARM_INPUT ||--o{ INPUT_USAGE : used_in
 CROP_CYCLE ||--o{ PRODUCE_LOT : produces
 PRODUCE_LOT ||--o{ SALE : sold_through
 BUYER ||--o{ SALE : purchases
 FARMER { bigint farmer_id PK }
 PLOT { bigint plot_id PK bigint farmer_id FK }
 CROP { bigint crop_id PK }
 CROP_CYCLE { bigint cycle_id PK bigint plot_id FK bigint crop_id FK }
 FARM_INPUT { bigint input_id PK }
 INPUT_USAGE { bigint usage_id PK bigint cycle_id FK bigint input_id FK }
 PRODUCE_LOT { bigint lot_id PK bigint cycle_id FK }
 BUYER { bigint buyer_id PK }
 SALE { bigint sale_id PK bigint lot_id FK bigint buyer_id FK }
```

`input_usage` is the junction/associative entity implementing the many-to-many relationship between crop cycles and farm inputs. It also stores date, quantity and cost for each application.
