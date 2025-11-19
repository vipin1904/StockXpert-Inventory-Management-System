package com.inventory.model;

import java.sql.Timestamp;

public class Purchase {
  private int id;
  private String productId;
  private Integer supplierId;
  private int quantity;
  private double purchasePrice;
  private Timestamp purchasedAt;

  public Purchase(int id, String productId, Integer supplierId, int quantity, double purchasePrice,
      Timestamp purchasedAt) {
    this.id = id;
    this.productId = productId;
    this.supplierId = supplierId;
    this.quantity = quantity;
    this.purchasePrice = purchasePrice;
    this.purchasedAt = purchasedAt;
  }

  public Purchase(String productId, Integer supplierId, int quantity, double purchasePrice) {
    this.productId = productId;
    this.supplierId = supplierId;
    this.quantity = quantity;
    this.purchasePrice = purchasePrice;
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

  public Integer getSupplierId() {
    return supplierId;
  }

  public void setSupplierId(Integer supplierId) {
    this.supplierId = supplierId;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public double getPurchasePrice() {
    return purchasePrice;
  }

  public void setPurchasePrice(double purchasePrice) {
    this.purchasePrice = purchasePrice;
  }

  public Timestamp getPurchasedAt() {
    return purchasedAt;
  }

  public void setPurchasedAt(Timestamp purchasedAt) {
    this.purchasedAt = purchasedAt;
  }
}
