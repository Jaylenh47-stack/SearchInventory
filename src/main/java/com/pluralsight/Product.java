package com.pluralsight;

import java.util.ArrayList;

public class Product {
  private  int productId;
  private String productName;
  private float productPrice;

    public Product(int productId, String productName, float productPrice) {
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

    @Override
    public String toString() {
        return String.format("ID: %-10d  %-18s - Price: %-10.2f\n",productId, productName, productPrice);
    }
}


