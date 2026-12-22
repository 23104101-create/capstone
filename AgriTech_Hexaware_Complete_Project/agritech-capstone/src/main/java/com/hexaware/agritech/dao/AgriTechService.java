package com.hexaware.agritech.dao;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.List; import java.util.Map;
import com.hexaware.agritech.exception.AgriTechException;
public interface AgriTechService {
 long registerFarmer(String name,String phone,String email,String address) throws AgriTechException;
 long registerPlot(long farmerId,String name,BigDecimal acres,String soil,String location) throws AgriTechException;
 long registerCrop(String name,String variety,BigDecimal yield,BigDecimal reserve) throws AgriTechException;
 long planCropCycle(long plotId,long cropId,LocalDate start,LocalDate expectedHarvest) throws AgriTechException;
 void logInputUsage(long cycleId,long inputId,LocalDate date,BigDecimal quantity,BigDecimal unitCost) throws AgriTechException;
 long recordHarvest(long cycleId,BigDecimal quantity,LocalDate actualDate) throws AgriTechException;
 long listProduceLot(long cycleId,String code,BigDecimal quantity,BigDecimal reserve,LocalDate listedDate) throws AgriTechException;
 long recordSale(long lotId,long buyerId,LocalDate date,BigDecimal quantity,BigDecimal unitPrice,BigDecimal commissionRate) throws AgriTechException;
 BigDecimal calculateProfit(long cycleId) throws AgriTechException;
 List<Map<String,Object>> report(String reportCode) throws AgriTechException;
}
