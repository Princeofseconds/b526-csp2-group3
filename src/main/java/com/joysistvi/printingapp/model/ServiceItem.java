package com.joysistvi.printingapp.model;

import java.math.BigDecimal;

// Model layer: represents one printing service option and its price/cost.
// Example: T-Shirt, DTF print, Large, Cotton, price 200, cost 130.
public class ServiceItem {

    private int id;
    private String itemName;
    private String printType;
    private String size;
    private String material;
    private BigDecimal unitPrice;
    private BigDecimal unitCost;
    private boolean archived;

    public ServiceItem(String itemName, String printType, String size, String material,
                       BigDecimal unitPrice, BigDecimal unitCost) {
        this.itemName = itemName;
        this.printType = printType;
        this.size = size;
        this.material = material;
        this.unitPrice = unitPrice;
        this.unitCost = unitCost;
    }

    public ServiceItem(int id, String itemName, String printType, String size, String material,
                       BigDecimal unitPrice, BigDecimal unitCost, boolean archived) {
        this.id = id;
        this.itemName = itemName;
        this.printType = printType;
        this.size = size;
        this.material = material;
        this.unitPrice = unitPrice;
        this.unitCost = unitCost;
        this.archived = archived;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getPrintType() {
        return printType;
    }

    public void setPrintType(String printType) {
        this.printType = printType;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(BigDecimal unitCost) {
        this.unitCost = unitCost;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean getArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }
}
