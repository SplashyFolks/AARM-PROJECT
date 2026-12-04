package com.aarm.dumpair;

public class Appliance {
    public final int id;
    public final String name;
    public final String category;
    public final String brand;
    public final String purchaseDate;
    public final double purchasePrice;
    public final double replacementPrice;
    public final int expectedLife;

    public Appliance(int id, String name, String category, String brand, String purchaseDate,
                     double purchasePrice, double replacementPrice, int expectedLife) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.purchaseDate = purchaseDate;
        this.purchasePrice = purchasePrice;
        this.replacementPrice = replacementPrice;
        this.expectedLife = expectedLife;
    }
}
