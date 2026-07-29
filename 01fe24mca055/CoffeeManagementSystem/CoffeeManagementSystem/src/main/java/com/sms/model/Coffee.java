package com.sms.model;

public class Coffee {

    private int id;
    private String coffeeName;
    private double price;
    private String type;
    private int quantity;

    public Coffee() {}

    public Coffee(int id, String coffeeName, double price, String type, int quantity) {
        this.id = id;
        this.coffeeName = coffeeName;
        this.price = price;
        this.type = type;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCoffeeName() { return coffeeName; }
    public void setCoffeeName(String coffeeName) { this.coffeeName = coffeeName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}