package com.slendershield.valhalla.generator;

public class RuneGenerator {

    private String symbol;
    private Double power;
    private String element;

    public RuneGenerator(String symbol, Double power, String element) {
        this.symbol = symbol;
        this.power = power;
        this.element = element;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((symbol == null) ? 0 : symbol.hashCode());
        result = prime * result + ((power == null) ? 0 : power.hashCode());
        result = prime * result + ((element == null) ? 0 : element.hashCode());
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
        RuneGenerator other = (RuneGenerator) obj;
        if (symbol == null) {
            if (other.symbol != null)
                return false;
        } else if (!symbol.equals(other.symbol))
            return false;
        if (power == null) {
            if (other.power != null)
                return false;
        } else if (!power.equals(other.power))
            return false;
        if (element == null) {
            if (other.element != null)
                return false;
        } else if (!element.equals(other.element))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "RuneGenerator [symbol=" + symbol + ", power=" + power + ", element=" + element + "]";
    }

}
