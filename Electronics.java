package org.example;
public class Electronics extends Item {
    private int warrantyMonths;

    public Electronics(String name, double price, int warrantyMonths) {
        super(name, price);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getCategory() { return "Electronics"; }

    @Override
    public String toString() {
        return super.toString() + " [Warranty: " + warrantyMonths + "m]";
    }
}