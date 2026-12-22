USE agritech_db;
-- R1: Yield per acre per crop (harvest quantity / plot area).
SELECT c.crop_name, ROUND(SUM(cc.harvested_quantity)/NULLIF(SUM(p.area_acres),0),2) AS yield_per_acre,
       SUM(cc.harvested_quantity) AS total_yield, SUM(p.area_acres) AS total_acres
FROM crop_cycle cc JOIN crop c ON c.crop_id=cc.crop_id JOIN plot p ON p.plot_id=cc.plot_id
WHERE cc.status IN ('Harvested','Sold') GROUP BY c.crop_id,c.crop_name ORDER BY yield_per_acre DESC;
-- R2: Cost versus revenue per crop cycle.
SELECT cycle_id,farmer_name,crop_name,input_cost,revenue,commission,profit FROM v_crop_cycle_profit ORDER BY cycle_id;
-- R3: Most profitable crops.
SELECT crop_name,SUM(revenue) AS revenue,SUM(input_cost) AS input_cost,SUM(commission) AS commission,
       SUM(profit) AS total_profit FROM v_crop_cycle_profit GROUP BY crop_name ORDER BY total_profit DESC;
