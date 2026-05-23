package com.inventory.model;

public class Product {

    private int id;
    private String name;
    private int sizeMm;
    private String type;
    private int unitsPerBag;
    private int stockBags;
    private double priceArs;

    public Product() {
    }

    public Product(
            int id,
            String name,
            int sizeMm,
            String type,
            int unitsPerBag,
            int stockBags,
            double priceArs
    ) {
        this.id = id;
        this.name = name;
        this.sizeMm = sizeMm;
        this.type = type;
        this.unitsPerBag = unitsPerBag;
        this.stockBags = stockBags;
        this.priceArs = priceArs;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSizeMm() {
        return sizeMm;
    }

    public String getType() {
        return type;
    }

    public int getUnitsPerBag() {
        return unitsPerBag;
    }

    public int getStockBags() {
        return stockBags;
    }

    public double getPriceArs() {
        return priceArs;
    }
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSizeMm(int sizeMm) {
        this.sizeMm = sizeMm;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setUnitsPerBag(int unitsPerBag) {
        this.unitsPerBag = unitsPerBag;
    }

    public void setStockBags(int stockBags) {
        this.stockBags = stockBags;
    }

    public void setPriceArs(double priceArs) {
        this.priceArs = priceArs;
    }

    @Override
    public String toString() {

        return "\nPRODUCT ID: " + id +
                "\nNAME: " + name +
                "\nSIZE: " + sizeMm + "mm" +
                "\nTYPE: " + type +
                "\nUNITS PER BAG: " + unitsPerBag +
                "\nSTOCK BAGS: " + stockBags +
                "\nPRICE (ARS): $" + priceArs +
                "\n--------------------------------";
    }
}