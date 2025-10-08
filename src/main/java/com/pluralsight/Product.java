package com.pluralsight;

import java.util.ArrayList;

public class Product {
  private  int productId;
  private String productName;
  private double productPrice;

    public Product(int productId, String productName, double productPrice) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public ArrayList getInventory(){

        ArrayList<Product> inventory = new ArrayList<Product>();
        return inventory;
    }



}


