package com.pluralsight.dealership_api.Models;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="sales_contracts")
public class SalesContract extends Contract {

    private BigDecimal salesTax;
    private BigDecimal recordingFee;
    private BigDecimal processingFee;
    private boolean finance=false;

    public SalesContract(){
        super();
    }

    public SalesContract(String customerName,String customerEmail,Vehicle vehicleSold
            ,boolean finance)
    {
        super(LocalDate.now(),customerName,customerEmail,vehicleSold);

        salesTax=getVehicleSold().getPrice().multiply(new BigDecimal("0.05"));

        recordingFee=BigDecimal.valueOf(100);

        BigDecimal vehiclePrice=getVehicleSold().getPrice();

        if (vehiclePrice.compareTo(BigDecimal.valueOf(10000))<0)
            processingFee=BigDecimal.valueOf(295);
        else
            processingFee=BigDecimal.valueOf(495);

        this.finance=finance;

    }

    public BigDecimal getSalesTax() {
        return salesTax;
    }

    public void setSalesTax(BigDecimal salesTax) {
        this.salesTax = salesTax;
    }

    public BigDecimal getRecordingFee() {
        return recordingFee;
    }

    public void setRecordingFee(BigDecimal recordingFee) {
        this.recordingFee = recordingFee;
    }

    public BigDecimal getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(BigDecimal processingFee) {
        this.processingFee = processingFee;
    }

    public boolean isFinance() {
        return finance;
    }

    public void setFinance(boolean finance) {
        this.finance = finance;
    }



}
