package com.joysistvi.printingapp.model;

// Model layer: represents a customer who places a printing order.
public class Customer {

    private int id;
    private String name;
    private String contactNumber;
    private boolean archived;

    public Customer(String name, String contactNumber) {
        this.name = name;
        this.contactNumber = contactNumber;
    }

    public Customer(int id, String name, String contactNumber, boolean archived) {
        this.id = id;
        this.name = name;
        this.contactNumber = contactNumber;
        this.archived = archived;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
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
