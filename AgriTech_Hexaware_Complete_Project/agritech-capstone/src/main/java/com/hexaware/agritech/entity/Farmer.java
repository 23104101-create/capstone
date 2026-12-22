package com.hexaware.agritech.entity;

public class Farmer {
    private Long farmerId;
    private String fullName;
    private String phone;
    private String email;
    private String address;
    public Farmer() {}
    public Farmer(Long farmerId, String fullName, String phone, String email, String address) { this.farmerId = farmerId; this.fullName = fullName; this.phone = phone; this.email = email; this.address = address; }
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long value) { this.farmerId = value; }
    public String getFullName() { return fullName; }
    public void setFullName(String value) { this.fullName = value; }
    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getAddress() { return address; }
    public void setAddress(String value) { this.address = value; }
}
