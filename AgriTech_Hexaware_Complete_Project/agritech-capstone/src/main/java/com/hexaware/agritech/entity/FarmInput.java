package com.hexaware.agritech.entity;

public class FarmInput {
    private Long inputId;
    private String inputName;
    private String inputType;
    private boolean restrictedPesticide;
    private String unit;
    public FarmInput() {}
    public FarmInput(Long inputId, String inputName, String inputType, boolean restrictedPesticide, String unit) { this.inputId = inputId; this.inputName = inputName; this.inputType = inputType; this.restrictedPesticide = restrictedPesticide; this.unit = unit; }
    public Long getInputId() { return inputId; }
    public void setInputId(Long value) { this.inputId = value; }
    public String getInputName() { return inputName; }
    public void setInputName(String value) { this.inputName = value; }
    public String getInputType() { return inputType; }
    public void setInputType(String value) { this.inputType = value; }
    public boolean getRestrictedPesticide() { return restrictedPesticide; }
    public void setRestrictedPesticide(boolean value) { this.restrictedPesticide = value; }
    public String getUnit() { return unit; }
    public void setUnit(String value) { this.unit = value; }
}
