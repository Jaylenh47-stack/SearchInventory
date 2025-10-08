package com.pluralsight;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args){
    //5 instances of product
    Product basketball = new Product(123, "basketball", 30);
    Product football = new Product(124, "football", 20);
    Product soccerball = new Product(125, "soccerball", 25);
    Product baseball = new Product(126, "baseball", 15);
    Product tennisball = new Product(127, "tennisball", 10);


    // create an arraylist and add product into it
    ArrayList<Product> inventory = new ArrayList<Product>();
    inventory.add(basketball);
    inventory.add(football);
    inventory.add(soccerball);
    inventory.add(baseball);
    inventory.add(tennisball);

    }



}
