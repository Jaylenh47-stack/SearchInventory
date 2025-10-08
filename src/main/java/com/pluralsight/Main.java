package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {

        //read from file and split the data
        //create products from that data
        //append that data to inventory


        // create an arraylist and add product into it
        ArrayList<Product> inventory = getInventory();
//
//
//    //display the inventory
//      for (int i = 0; i <inventory.size(); i++){
//         Product p = inventory.get(i);
//         System.out.printf("ID: %d  %s - Price: %.2f\n", p.getProductId(), p.getProductName(), p.getProductPrice());
//
//      }
//
    }

    public static ArrayList<Product> getInventory() throws FileNotFoundException {
        //read from file and split the data
        //create products from that data
        //append that data to inventory
        ArrayList<Product> inventory = new ArrayList<Product>();
        try {
            FileReader fileReader = new FileReader("inventory.csv");
            BufferedReader bufReader = new BufferedReader(fileReader);


            String input;
            while ((input = bufReader.readLine()) != null) {
                String[] parts = input.split("\\|");
                int productId = Integer.parseInt(parts[0]);
                String productName = parts[1];
                float productPrice = Float.parseFloat(parts[2]);
                Product p = new Product(productId, productName, productPrice);
                inventory.add(p);
                //System.out.println(parts[0] +   " " + parts[1] +  " " +parts[2]);

            }


        } catch (Exception e) {
            System.out.println("Invalid");
        }
        for (int i = 0; i < inventory.size(); i++) {
            Product p = inventory.get(i);
            System.out.printf("ID: %d  %s - Price: %.2f\n", p.getProductId(), p.getProductName(), p.getProductPrice());
        }
        return inventory;


    }
}
