package com.hexaware.agritech.entity;

public class Plot {
    private Long plotId;
    private Long farmerId;
    private String plotName;
    private java.math.BigDecimal areaAcres;
    private String soilType;
    private String location;
    public Plot() {}
    public Plot(Long plotId, Long farmerId, String plotName, java.math.BigDecimal areaAcres, String soilType, String location) { this.plotId = plotId; this.farmerId = farmerId; this.plotName = plotName; this.areaAcres = areaAcres; this.soilType = soilType; this.location = location; }
    public Long getPlotId() { return plotId; }
    public void setPlotId(Long value) { this.plotId = value; }
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long value) { this.farmerId = value; }
    public String getPlotName() { return plotName; }
    public void setPlotName(String value) { this.plotName = value; }
    public java.math.BigDecimal getAreaAcres() { return areaAcres; }
    public void setAreaAcres(java.math.BigDecimal value) { this.areaAcres = value; }
    public String getSoilType() { return soilType; }
    public void setSoilType(String value) { this.soilType = value; }
    public String getLocation() { return location; }
    public void setLocation(String value) { this.location = value; }
}
