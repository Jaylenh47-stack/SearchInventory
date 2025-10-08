package com.pluralsight;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args){



    // create an arraylist and add product into it
    ArrayList<Product> inventory = getInventory();


    //display the inventory
      for (int i = 0; i <inventory.size(); i++){
         Product p = inventory.get(i);
         System.out.printf("ID: %d  %s - Price: %.2f\n", p.getProductId(), p.getProductName(), p.getProductPrice());

      }

    }
    public static ArrayList<Product> getInventory(){

        ArrayList<Product> inventory = new ArrayList<Product>();
        //5 instances of product
        Product basketball = new Product(123, "basketball", 30f);
        Product football = new Product(124, "football", 20f);
        Product soccerball = new Product(125, "soccerball", 25f);
        Product baseball = new Product(126, "baseball", 15f);
        Product tennisball = new Product(127, "tennisball", 10f);

        inventory.add(basketball);
        inventory.add(football);
        inventory.add(soccerball);
        inventory.add(baseball);
        inventory.add(tennisball);

        return inventory;
    }



}
