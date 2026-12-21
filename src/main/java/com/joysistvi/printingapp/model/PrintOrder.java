package com.joysistvi.printingapp.model;

import java.math.BigDecimal;

// Model layer: represents one customer printing order.
// The class name is PrintOrder to avoid confusion with the SQL keyword ORDER.
public class PrintOrder {

    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_PRINTING = "PRINTING";
    public static final String STATUS_READY = "READY";
    public static final String STATUS_CLAIMED = "CLAIMED";

    private int id;
    private int customerId;
    private String customerName;
    private int serviceItemId;
    private String itemName;
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal unitCost;
    private BigDecimal totalAmount;
    private BigDecimal balance;
    private String status;
    private boolean archived;

    public PrintOrder(int customerId, int serviceItemId, int quantity,
                      BigDecimal unitPrice, BigDecimal unitCost,
                      BigDecimal totalAmount, BigDecimal balance) {
        this.customerId = customerId;
        this.serviceItemId = serviceItemId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.unitCost = unitCost;
        this.totalAmount = totalAmount;
        this.balance = balance;
        this.status = STATUS_PENDING;
    }

    public PrintOrder(int id, int customerId, String customerName, int serviceItemId, String itemName,
                      int quantity, BigDecimal unitPrice, BigDecimal unitCost,
                      BigDecimal totalAmount, BigDecimal balance, String status, boolean archived) {
        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.serviceItemId = serviceItemId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.unitCost = unitCost;
        this.totalAmount = totalAmount;
        this.balance = balance;
        this.status = status;
        this.archived = archived;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getServiceItemId() {
        return serviceItemId;
    }

    public void setServiceItemId(int serviceItemId) {
        this.serviceItemId = serviceItemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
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

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
