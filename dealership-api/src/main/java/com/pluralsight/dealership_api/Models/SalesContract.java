package com.pluralsight.dealership_api.Models;

import java.math.BigDecimal;

public class SalesContract {
    private int contractId;
    private BigDecimal salesTax;
    private BigDecimal recordingFee;
    private BigDecimal processingFee;
    private boolean finance=false;
}
