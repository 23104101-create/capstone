package com.hexaware.agritech.entity;

public class InputUsage {
    private Long usageId;
    private Long cycleId;
    private Long inputId;
    private java.time.LocalDate usageDate;
    private java.math.BigDecimal quantity;
    private java.math.BigDecimal unitCost;
    public InputUsage() {}
    public InputUsage(Long usageId, Long cycleId, Long inputId, java.time.LocalDate usageDate, java.math.BigDecimal quantity, java.math.BigDecimal unitCost) { this.usageId = usageId; this.cycleId = cycleId; this.inputId = inputId; this.usageDate = usageDate; this.quantity = quantity; this.unitCost = unitCost; }
    public Long getUsageId() { return usageId; }
    public void setUsageId(Long value) { this.usageId = value; }
    public Long getCycleId() { return cycleId; }
    public void setCycleId(Long value) { this.cycleId = value; }
    public Long getInputId() { return inputId; }
    public void setInputId(Long value) { this.inputId = value; }
    public java.time.LocalDate getUsageDate() { return usageDate; }
    public void setUsageDate(java.time.LocalDate value) { this.usageDate = value; }
    public java.math.BigDecimal getQuantity() { return quantity; }
    public void setQuantity(java.math.BigDecimal value) { this.quantity = value; }
    public java.math.BigDecimal getUnitCost() { return unitCost; }
    public void setUnitCost(java.math.BigDecimal value) { this.unitCost = value; }
}
