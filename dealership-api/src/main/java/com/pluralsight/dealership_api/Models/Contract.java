package com.pluralsight.dealership_api.Models;

public class Contract {
    private int contractId;
    private String date;
    private String customerName;
    private String customerEmail;
    private int vin;


    public Contract(int contractId, String date, String customerName, String customerEmail, int vin) {
        this.contractId = contractId;
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.vin = vin;
    }
}
