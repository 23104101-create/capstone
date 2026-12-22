package com.hexaware.agritech.entity;

public class CropCycle {
    private Long cycleId;
    private Long plotId;
    private Long cropId;
    private java.time.LocalDate startDate;
    private java.time.LocalDate expectedHarvestDate;
    private java.time.LocalDate actualHarvestDate;
    private String status;
    private java.math.BigDecimal harvestedQuantity;
    public CropCycle() {}
    public CropCycle(Long cycleId, Long plotId, Long cropId, java.time.LocalDate startDate, java.time.LocalDate expectedHarvestDate, java.time.LocalDate actualHarvestDate, String status, java.math.BigDecimal harvestedQuantity) { this.cycleId = cycleId; this.plotId = plotId; this.cropId = cropId; this.startDate = startDate; this.expectedHarvestDate = expectedHarvestDate; this.actualHarvestDate = actualHarvestDate; this.status = status; this.harvestedQuantity = harvestedQuantity; }
    public Long getCycleId() { return cycleId; }
    public void setCycleId(Long value) { this.cycleId = value; }
    public Long getPlotId() { return plotId; }
    public void setPlotId(Long value) { this.plotId = value; }
    public Long getCropId() { return cropId; }
    public void setCropId(Long value) { this.cropId = value; }
    public java.time.LocalDate getStartDate() { return startDate; }
    public void setStartDate(java.time.LocalDate value) { this.startDate = value; }
    public java.time.LocalDate getExpectedHarvestDate() { return expectedHarvestDate; }
    public void setExpectedHarvestDate(java.time.LocalDate value) { this.expectedHarvestDate = value; }
    public java.time.LocalDate getActualHarvestDate() { return actualHarvestDate; }
    public void setActualHarvestDate(java.time.LocalDate value) { this.actualHarvestDate = value; }
    public String getStatus() { return status; }
    public void setStatus(String value) { this.status = value; }
    public java.math.BigDecimal getHarvestedQuantity() { return harvestedQuantity; }
    public void setHarvestedQuantity(java.math.BigDecimal value) { this.harvestedQuantity = value; }
}
