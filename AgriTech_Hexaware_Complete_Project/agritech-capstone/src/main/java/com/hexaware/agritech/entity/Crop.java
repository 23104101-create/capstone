package com.hexaware.agritech.entity;

public class Crop {
    private Long cropId;
    private String cropName;
    private String variety;
    private java.math.BigDecimal expectedYieldPerAcre;
    private java.math.BigDecimal reservePricePerUnit;
    public Crop() {}
    public Crop(Long cropId, String cropName, String variety, java.math.BigDecimal expectedYieldPerAcre, java.math.BigDecimal reservePricePerUnit) { this.cropId = cropId; this.cropName = cropName; this.variety = variety; this.expectedYieldPerAcre = expectedYieldPerAcre; this.reservePricePerUnit = reservePricePerUnit; }
    public Long getCropId() { return cropId; }
    public void setCropId(Long value) { this.cropId = value; }
    public String getCropName() { return cropName; }
    public void setCropName(String value) { this.cropName = value; }
    public String getVariety() { return variety; }
    public void setVariety(String value) { this.variety = value; }
    public java.math.BigDecimal getExpectedYieldPerAcre() { return expectedYieldPerAcre; }
    public void setExpectedYieldPerAcre(java.math.BigDecimal value) { this.expectedYieldPerAcre = value; }
    public java.math.BigDecimal getReservePricePerUnit() { return reservePricePerUnit; }
    public void setReservePricePerUnit(java.math.BigDecimal value) { this.reservePricePerUnit = value; }
}
