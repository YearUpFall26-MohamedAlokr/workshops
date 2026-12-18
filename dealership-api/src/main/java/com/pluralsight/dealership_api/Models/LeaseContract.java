package com.pluralsight.dealership_api.Models;

import java.math.BigDecimal;

public class LeaseContract {
    private int contractId;
    private BigDecimal expectedEndingValue;
    private BigDecimal leaseFee;


    public LeaseContract(int contractId, BigDecimal expectedEndingValue, BigDecimal leaseFee) {
        this.contractId = contractId;
        this.expectedEndingValue = expectedEndingValue;
        this.leaseFee = leaseFee;
    }

}
