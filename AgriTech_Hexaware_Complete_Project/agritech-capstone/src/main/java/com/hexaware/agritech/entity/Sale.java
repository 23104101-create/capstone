package com.hexaware.agritech.entity;

public class Sale {
    private Long saleId;
    private Long lotId;
    private Long buyerId;
    private java.time.LocalDate saleDate;
    private java.math.BigDecimal quantity;
    private java.math.BigDecimal unitPrice;
    private java.math.BigDecimal commissionRate;
    public Sale() {}
    public Sale(Long saleId, Long lotId, Long buyerId, java.time.LocalDate saleDate, java.math.BigDecimal quantity, java.math.BigDecimal unitPrice, java.math.BigDecimal commissionRate) { this.saleId = saleId; this.lotId = lotId; this.buyerId = buyerId; this.saleDate = saleDate; this.quantity = quantity; this.unitPrice = unitPrice; this.commissionRate = commissionRate; }
    public Long getSaleId() { return saleId; }
    public void setSaleId(Long value) { this.saleId = value; }
    public Long getLotId() { return lotId; }
    public void setLotId(Long value) { this.lotId = value; }
    public Long getBuyerId() { return buyerId; }
    public void setBuyerId(Long value) { this.buyerId = value; }
    public java.time.LocalDate getSaleDate() { return saleDate; }
    public void setSaleDate(java.time.LocalDate value) { this.saleDate = value; }
    public java.math.BigDecimal getQuantity() { return quantity; }
    public void setQuantity(java.math.BigDecimal value) { this.quantity = value; }
    public java.math.BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(java.math.BigDecimal value) { this.unitPrice = value; }
    public java.math.BigDecimal getCommissionRate() { return commissionRate; }
    public void setCommissionRate(java.math.BigDecimal value) { this.commissionRate = value; }
}
