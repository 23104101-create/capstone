package com.hexaware.agritech.entity;

public class Buyer {
    private Long buyerId;
    private String buyerName;
    private String phone;
    private String email;
    private String buyerType;
    public Buyer() {}
    public Buyer(Long buyerId, String buyerName, String phone, String email, String buyerType) { this.buyerId = buyerId; this.buyerName = buyerName; this.phone = phone; this.email = email; this.buyerType = buyerType; }
    public Long getBuyerId() { return buyerId; }
    public void setBuyerId(Long value) { this.buyerId = value; }
    public String getBuyerName() { return buyerName; }
    public void setBuyerName(String value) { this.buyerName = value; }
    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getBuyerType() { return buyerType; }
    public void setBuyerType(String value) { this.buyerType = value; }
}
