CREATE DATABASE IF NOT EXISTS agritech_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE agritech_db;

CREATE TABLE IF NOT EXISTS farmer (
 farmer_id BIGINT PRIMARY KEY AUTO_INCREMENT, full_name VARCHAR(100) NOT NULL,
 phone VARCHAR(20) NOT NULL UNIQUE, email VARCHAR(120) UNIQUE, address VARCHAR(255), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
CREATE TABLE IF NOT EXISTS plot (
 plot_id BIGINT PRIMARY KEY AUTO_INCREMENT, farmer_id BIGINT NOT NULL, plot_name VARCHAR(80) NOT NULL,
 area_acres DECIMAL(10,2) NOT NULL CHECK(area_acres > 0), soil_type VARCHAR(60), location VARCHAR(150),
 CONSTRAINT fk_plot_farmer FOREIGN KEY(farmer_id) REFERENCES farmer(farmer_id), UNIQUE(farmer_id,plot_name)
);
CREATE TABLE IF NOT EXISTS crop (
 crop_id BIGINT PRIMARY KEY AUTO_INCREMENT, crop_name VARCHAR(80) NOT NULL UNIQUE, variety VARCHAR(80),
 expected_yield_per_acre DECIMAL(12,2) NOT NULL DEFAULT 0 CHECK(expected_yield_per_acre >= 0),
 reserve_price_per_unit DECIMAL(12,2) NOT NULL DEFAULT 0 CHECK(reserve_price_per_unit >= 0)
);
CREATE TABLE IF NOT EXISTS crop_cycle (
 cycle_id BIGINT PRIMARY KEY AUTO_INCREMENT, plot_id BIGINT NOT NULL, crop_id BIGINT NOT NULL,
 start_date DATE NOT NULL, expected_harvest_date DATE NOT NULL, actual_harvest_date DATE,
 status ENUM('Planned','Sown','Harvested','Sold') NOT NULL DEFAULT 'Planned', harvested_quantity DECIMAL(14,2) NOT NULL DEFAULT 0 CHECK(harvested_quantity >= 0),
 CONSTRAINT fk_cycle_plot FOREIGN KEY(plot_id) REFERENCES plot(plot_id), CONSTRAINT fk_cycle_crop FOREIGN KEY(crop_id) REFERENCES crop(crop_id),
 CHECK(expected_harvest_date > start_date)
);
CREATE TABLE IF NOT EXISTS farm_input (
 input_id BIGINT PRIMARY KEY AUTO_INCREMENT, input_name VARCHAR(100) NOT NULL UNIQUE,
 input_type ENUM('Fertilizer','Pesticide','Seed','Water','Other') NOT NULL,
 restricted_pesticide BOOLEAN NOT NULL DEFAULT FALSE, unit VARCHAR(30) NOT NULL
);
CREATE TABLE IF NOT EXISTS input_usage (
 usage_id BIGINT PRIMARY KEY AUTO_INCREMENT, cycle_id BIGINT NOT NULL, input_id BIGINT NOT NULL,
 usage_date DATE NOT NULL, quantity DECIMAL(12,2) NOT NULL CHECK(quantity > 0), unit_cost DECIMAL(12,2) NOT NULL CHECK(unit_cost >= 0),
 total_cost DECIMAL(14,2) GENERATED ALWAYS AS (quantity * unit_cost) STORED,
 CONSTRAINT fk_usage_cycle FOREIGN KEY(cycle_id) REFERENCES crop_cycle(cycle_id), CONSTRAINT fk_usage_input FOREIGN KEY(input_id) REFERENCES farm_input(input_id)
);
CREATE TABLE IF NOT EXISTS buyer (
 buyer_id BIGINT PRIMARY KEY AUTO_INCREMENT, buyer_name VARCHAR(100) NOT NULL, phone VARCHAR(20) NOT NULL UNIQUE,
 email VARCHAR(120), buyer_type VARCHAR(50) DEFAULT 'Retailer'
);
CREATE TABLE IF NOT EXISTS produce_lot (
 lot_id BIGINT PRIMARY KEY AUTO_INCREMENT, cycle_id BIGINT NOT NULL, lot_code VARCHAR(40) NOT NULL UNIQUE,
 quantity DECIMAL(14,2) NOT NULL CHECK(quantity > 0), available_quantity DECIMAL(14,2) NOT NULL CHECK(available_quantity >= 0),
 reserve_price DECIMAL(12,2) NOT NULL CHECK(reserve_price >= 0), listed_date DATE NOT NULL,
 CONSTRAINT fk_lot_cycle FOREIGN KEY(cycle_id) REFERENCES crop_cycle(cycle_id), CHECK(available_quantity <= quantity)
);
CREATE TABLE IF NOT EXISTS sale (
 sale_id BIGINT PRIMARY KEY AUTO_INCREMENT, lot_id BIGINT NOT NULL, buyer_id BIGINT NOT NULL,
 sale_date DATE NOT NULL, quantity DECIMAL(14,2) NOT NULL CHECK(quantity > 0), unit_price DECIMAL(12,2) NOT NULL CHECK(unit_price >= 0),
 commission_rate DECIMAL(5,2) NOT NULL DEFAULT 2.00 CHECK(commission_rate BETWEEN 0 AND 100),
 revenue DECIMAL(16,2) GENERATED ALWAYS AS (quantity * unit_price) STORED,
 commission_amount DECIMAL(16,2) GENERATED ALWAYS AS (quantity * unit_price * commission_rate / 100) STORED,
 CONSTRAINT fk_sale_lot FOREIGN KEY(lot_id) REFERENCES produce_lot(lot_id), CONSTRAINT fk_sale_buyer FOREIGN KEY(buyer_id) REFERENCES buyer(buyer_id)
);

CREATE INDEX idx_cycle_plot_dates ON crop_cycle(plot_id,start_date,expected_harvest_date);
CREATE INDEX idx_usage_cycle_date ON input_usage(cycle_id,usage_date);
CREATE INDEX idx_sale_date ON sale(sale_date);

CREATE OR REPLACE VIEW v_crop_cycle_profit AS
SELECT cc.cycle_id, f.farmer_id, f.full_name AS farmer_name, p.plot_name, p.area_acres,
 c.crop_name, cc.status, cc.harvested_quantity,
 COALESCE(ic.input_cost,0) AS input_cost, COALESCE(sr.revenue,0) AS revenue,
 COALESCE(sr.commission,0) AS commission,
 COALESCE(sr.revenue,0)-COALESCE(ic.input_cost,0)-COALESCE(sr.commission,0) AS profit
FROM crop_cycle cc JOIN plot p ON p.plot_id=cc.plot_id JOIN farmer f ON f.farmer_id=p.farmer_id
JOIN crop c ON c.crop_id=cc.crop_id
LEFT JOIN (SELECT cycle_id,SUM(total_cost) input_cost FROM input_usage GROUP BY cycle_id) ic ON ic.cycle_id=cc.cycle_id
LEFT JOIN (SELECT pl.cycle_id,SUM(s.revenue) revenue,SUM(s.commission_amount) commission FROM produce_lot pl JOIN sale s ON s.lot_id=pl.lot_id GROUP BY pl.cycle_id) sr ON sr.cycle_id=cc.cycle_id;
