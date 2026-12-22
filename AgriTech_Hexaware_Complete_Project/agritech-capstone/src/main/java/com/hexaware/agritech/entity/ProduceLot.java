package com.hexaware.agritech.entity;

public class ProduceLot {
    private Long lotId;
    private Long cycleId;
    private String lotCode;
    private java.math.BigDecimal quantity;
    private java.math.BigDecimal availableQuantity;
    private java.math.BigDecimal reservePrice;
    private java.time.LocalDate listedDate;
    public ProduceLot() {}
    public ProduceLot(Long lotId, Long cycleId, String lotCode, java.math.BigDecimal quantity, java.math.BigDecimal availableQuantity, java.math.BigDecimal reservePrice, java.time.LocalDate listedDate) { this.lotId = lotId; this.cycleId = cycleId; this.lotCode = lotCode; this.quantity = quantity; this.availableQuantity = availableQuantity; this.reservePrice = reservePrice; this.listedDate = listedDate; }
    public Long getLotId() { return lotId; }
    public void setLotId(Long value) { this.lotId = value; }
    public Long getCycleId() { return cycleId; }
    public void setCycleId(Long value) { this.cycleId = value; }
    public String getLotCode() { return lotCode; }
    public void setLotCode(String value) { this.lotCode = value; }
    public java.math.BigDecimal getQuantity() { return quantity; }
    public void setQuantity(java.math.BigDecimal value) { this.quantity = value; }
    public java.math.BigDecimal getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(java.math.BigDecimal value) { this.availableQuantity = value; }
    public java.math.BigDecimal getReservePrice() { return reservePrice; }
    public void setReservePrice(java.math.BigDecimal value) { this.reservePrice = value; }
    public java.time.LocalDate getListedDate() { return listedDate; }
    public void setListedDate(java.time.LocalDate value) { this.listedDate = value; }
}
