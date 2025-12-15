package com.slendershield.valhalla.money;

import java.math.BigDecimal;

public class Money {
    private BigDecimal amount;
    private Enum currEnum;

    public Money(BigDecimal amount, Enum currEnum) {
        this.amount = amount;
        this.currEnum = currEnum;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((amount == null) ? 0 : amount.hashCode());
        result = prime * result + ((currEnum == null) ? 0 : currEnum.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Money other = (Money) obj;
        if (amount == null) {
            if (other.amount != null)
                return false;
        } else if (!amount.equals(other.amount))
            return false;
        if (currEnum == null) {
            if (other.currEnum != null)
                return false;
        } else if (!currEnum.equals(other.currEnum))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Money [amount=" + amount + ", currEnum=" + currEnum + "]";
    }

    public Money add(Money toAdd) {
        if (toAdd.currEnum != this.currEnum) {
            throw new RuntimeException("Invalid currency type");
        }
        this.amount = this.amount.add(toAdd.amount);
        return this;
    }

    public Money subtract(Money toAdd) {
        if (toAdd.currEnum != this.currEnum) {
            throw new RuntimeException("Invalid currency type");
        }
        this.amount = this.amount.subtract(toAdd.amount);
        return this;
    }

}
