USE agritech_db;
INSERT IGNORE INTO farmer(farmer_id,full_name,phone,email,address) VALUES
(1,'Arun Kumar','9000000001','arun@example.com','Chennai'),(2,'Meena Devi','9000000002','meena@example.com','Kanchipuram'),(3,'Ravi Shankar','9000000003','ravi@example.com','Tiruvallur'),(4,'Lakshmi','9000000004','lakshmi@example.com','Vellore'),(5,'Suresh','9000000005','suresh@example.com','Villupuram');
INSERT IGNORE INTO plot(plot_id,farmer_id,plot_name,area_acres,soil_type,location) VALUES
(1,1,'North Field',2.50,'Clay','Chennai'),(2,1,'South Field',1.25,'Loamy','Chennai'),(3,2,'Green Farm',3.00,'Sandy loam','Kanchipuram'),(4,3,'River Plot',2.00,'Alluvial','Tiruvallur'),(5,4,'East Plot',1.75,'Red','Vellore');
INSERT IGNORE INTO crop(crop_id,crop_name,variety,expected_yield_per_acre,reserve_price_per_unit) VALUES
(1,'Rice','ADT- R 47',2200,28),(2,'Tomato','Arka Rakshak',8000,18),(3,'Groundnut','VRI 8',900,65),(4,'Sugarcane','CO 86032',35000,3.5),(5,'Millet','CO 7',700,32);
INSERT IGNORE INTO farm_input(input_id,input_name,input_type,restricted_pesticide,unit) VALUES
(1,'Organic Compost','Fertilizer',FALSE,'kg'),(2,'Urea','Fertilizer',FALSE,'kg'),(3,'Neem Oil','Pesticide',FALSE,'litre'),(4,'Restricted X-Guard','Pesticide',TRUE,'litre'),(5,'Certified Seeds','Seed',FALSE,'kg');
INSERT IGNORE INTO buyer(buyer_id,buyer_name,phone,email,buyer_type) VALUES
(1,'FreshMart','9110000001','fresh@example.com','Retailer'),(2,'City Wholesale','9110000002','city@example.com','Wholesaler'),(3,'Green Basket','9110000003','green@example.com','Retailer'),(4,'Market Link','9110000004','market@example.com','Distributor'),(5,'Anbu Stores','9110000005','anbu@example.com','Retailer');
INSERT IGNORE INTO crop_cycle(cycle_id,plot_id,crop_id,start_date,expected_harvest_date,actual_harvest_date,status,harvested_quantity) VALUES
(1,1,1,'2026-01-01','2026-05-01','2026-05-02','Sold',5000),(2,2,2,'2026-01-10','2026-04-10','2026-04-09','Sold',9000),(3,3,3,'2026-02-01','2026-06-01','2026-06-02','Sold',2500),(4,4,4,'2026-01-15','2026-10-15','2026-10-14','Sold',60000),(5,5,5,'2026-03-01','2026-07-01','2026-07-02','Harvested',1200);
INSERT IGNORE INTO input_usage(usage_id,cycle_id,input_id,usage_date,quantity,unit_cost) VALUES
(1,1,1,'2026-01-05',100,8),(2,1,2,'2026-02-01',50,30),(3,1,3,'2026-03-01',5,250),
(4,2,1,'2026-01-12',80,8),(5,2,2,'2026-02-10',30,30),(6,2,3,'2026-03-10',8,250),
(7,3,1,'2026-02-05',90,8),(8,3,5,'2026-02-06',40,100),(9,3,3,'2026-04-01',4,250),
(10,4,1,'2026-01-20',200,8),(11,4,2,'2026-03-01',100,30),(12,4,3,'2026-05-01',10,250),
(13,5,1,'2026-03-05',60,8),(14,5,5,'2026-03-06',25,100),(15,5,2,'2026-04-01',20,30);
INSERT IGNORE INTO produce_lot(lot_id,cycle_id,lot_code,quantity,available_quantity,reserve_price,listed_date) VALUES
(1,1,'RICE-001',5000,0,28,'2026-05-03'),(2,2,'TOM-001',9000,0,18,'2026-04-10'),(3,3,'GND-001',2500,0,65,'2026-06-03'),(4,4,'SGC-001',60000,0,3.5,'2026-10-15'),(5,5,'MIL-001',1200,1200,32,'2026-07-03');
INSERT IGNORE INTO sale(sale_id,lot_id,buyer_id,sale_date,quantity,unit_price,commission_rate) VALUES
(1,1,1,'2026-05-04',1000,30,2),(2,1,2,'2026-05-05',1500,29,2),(3,1,3,'2026-05-06',2400,31,2),
(4,2,1,'2026-04-11',2000,20,2),(5,2,2,'2026-04-12',3000,19,2),(6,2,3,'2026-04-13',3900,21,2),
(7,3,2,'2026-06-04',1000,70,2),(8,3,4,'2026-06-05',1000,68,2),(9,3,5,'2026-06-06',450,72,2),
(10,4,1,'2026-10-16',20000,4,2),(11,4,2,'2026-10-17',20000,3.8,2),(12,4,4,'2026-10-18',20000,4.2,2),
(13,1,5,'2026-05-07',100,31,2),(14,2,5,'2026-04-14',100,22,2),(15,3,1,'2026-06-07',50,72,2);
