package com.example.inventory.model;
public class OrderModel {
    private String orderNo; private int itemId; private int qty; private String itemName;
    public String getOrderNo(){return orderNo;} public void setOrderNo(String orderNo){this.orderNo=orderNo;}
    public int getItemId(){return itemId;} public void setItemId(int itemId){this.itemId=itemId;}
    public int getQty(){return qty;} public void setQty(int qty){this.qty=qty;}
    public String getItemName(){return itemName;} public void setItemName(String itemName){this.itemName=itemName;}
}
