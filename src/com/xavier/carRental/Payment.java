package com.xavier.carRental;

public class Payment {
    private int paymentId;
    private double amount;
    private String status;
    private String method;

    public Payment(String method, String status, double amount, int paymentId) {
        this.method = method;
        this.status = status;
        this.amount = amount;
        this.paymentId = paymentId;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

}
