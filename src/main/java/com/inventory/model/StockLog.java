package com.inventory.model;

import java.sql.Timestamp;

public class StockLog {
    private int id;
    private String productId;
    private Integer oldQuantity;
    private Integer newQuantity;
    private String changeType; // 'ADD', 'REMOVE', 'UPDATE'
    private Integer changedBy;
    private Timestamp changedAt;

    public StockLog(int id, String productId, Integer oldQuantity, Integer newQuantity, 
                   String changeType, Integer changedBy, Timestamp changedAt) {
        this.id = id;
        this.productId = productId;
        this.oldQuantity = oldQuantity;
        this.newQuantity = newQuantity;
        this.changeType = changeType;
        this.changedBy = changedBy;
        this.changedAt = changedAt;
    }

    public StockLog(String productId, Integer oldQuantity, Integer newQuantity, 
                   String changeType, Integer changedBy) {
        this.productId = productId;
        this.oldQuantity = oldQuantity;
        this.newQuantity = newQuantity;
        this.changeType = changeType;
        this.changedBy = changedBy;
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

    public Integer getOldQuantity() {
        return oldQuantity;
    }

    public void setOldQuantity(Integer oldQuantity) {
        this.oldQuantity = oldQuantity;
    }

    public Integer getNewQuantity() {
        return newQuantity;
    }

    public void setNewQuantity(Integer newQuantity) {
        this.newQuantity = newQuantity;
    }

    public String getChangeType() {
        return changeType;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public Integer getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(Integer changedBy) {
        this.changedBy = changedBy;
    }

    public Timestamp getChangedAt() {
        return changedAt;
    }

    public void setChangedAt(Timestamp changedAt) {
        this.changedAt = changedAt;
    }
}

