package com.inventory.model;

import java.sql.Timestamp;

public class Sale {
    private int id;
    private String productId;
    private int quantity;
    private double sellingPrice;
    private double totalAmount;
    private Integer customerId;
    private Integer userId;
    private Timestamp soldAt;

    public Sale(int id, String productId, int quantity, double sellingPrice, double totalAmount, 
                Integer customerId, Integer userId, Timestamp soldAt) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.sellingPrice = sellingPrice;
        this.totalAmount = totalAmount;
        this.customerId = customerId;
        this.userId = userId;
        this.soldAt = soldAt;
    }

    public Sale(String productId, int quantity, double sellingPrice, double totalAmount, 
                Integer customerId, Integer userId) {
        this.productId = productId;
        this.quantity = quantity;
        this.sellingPrice = sellingPrice;
        this.totalAmount = totalAmount;
        this.customerId = customerId;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Timestamp getSoldAt() {
        return soldAt;
    }

    public void setSoldAt(Timestamp soldAt) {
        this.soldAt = soldAt;
    }
}

