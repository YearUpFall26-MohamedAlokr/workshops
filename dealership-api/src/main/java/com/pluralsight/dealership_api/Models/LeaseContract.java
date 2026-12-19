package com.pluralsight.dealership_api.Models;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name="lease_contracts")
public class LeaseContract extends Contract {
    private BigDecimal expectedEndingValue;
    private BigDecimal leaseFee;

    public LeaseContract(){
        super();
    }

    public LeaseContract(String customerName,String customerEmail,Vehicle vehicleSold) {
        super(LocalDate.now(),customerName,customerEmail,vehicleSold);
        this.expectedEndingValue = vehicleSold.getPrice().multiply(new BigDecimal(".5"));
        this.leaseFee = vehicleSold.getPrice().multiply(new BigDecimal(".07"));
    }

    public BigDecimal getExpectedEndingValue() {
        return expectedEndingValue;
    }

    public void setExpectedEndingValue(BigDecimal expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public BigDecimal getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(BigDecimal leaseFee) {
        this.leaseFee = leaseFee;
    }

}
