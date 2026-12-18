package com.pluralsight.dealership_api.Models;

import java.math.BigDecimal;

public class SalesContract {
    private int contractId;
    private BigDecimal salesTax;
    private BigDecimal recordingFee;
    private BigDecimal processingFee;
    private boolean finance=false;

    public SalesContract(int contractId, BigDecimal salesTax, BigDecimal recordingFee, BigDecimal processingFee, boolean finance) {
        this.contractId = contractId;
        this.salesTax = salesTax;
        this.recordingFee = recordingFee;
        this.processingFee = processingFee;
        this.finance = finance;
    }

}
