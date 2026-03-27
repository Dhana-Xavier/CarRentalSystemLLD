package com.xavier.carRental;

public class Customer {
    private int customerId;
    private String name;
    private String contactNo;
    private String licenceNo;

    Customer(int customerId,String name,String contactNo,String licenceNo){
        this.customerId=customerId;
        this.name=name;
        this.contactNo=contactNo;
        this.licenceNo=licenceNo;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getLicenceNo() {
        return licenceNo;
    }

    public void setLicenceNo(String licenceNo) {
        this.licenceNo = licenceNo;
    }
}
