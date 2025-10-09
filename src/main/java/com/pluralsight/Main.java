package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static ArrayList<Product> inventory = new ArrayList<Product>();
    public static void main(String[] args)  {
        Scanner scanner = new Scanner(System.in);
        //read from file and split the data
        //create products from that data
        //append that data to inventory

        // create an arraylist and add product into it
        ArrayList<Product> inventory = getInventory();


        //main menu prompt
        String mainMenu = """
            What do you want to do?
            1- List all products
            2- Lookup a product by its id
            3- Find all products within a price range
            4- Add a new product
            5- Quit the application
            Enter command:""";

        System.out.println(mainMenu);
        int choice = scanner.nextInt();
        scanner.nextLine();


//todo: finish case 2,3 and 5 | loop the menu
        switch (choice) {
            case 1:
                listAllProducts(inventory);
                break;
//            case 2:
//                IdSearch();
//                break;
//            case 3:
//                priceSearch();
//                break;
            case 4:
                addProduct();
//                break;
//              case 5:
//                quit();
        }


    }

    public static ArrayList<Product> getInventory() {
        //read from file and split the data
        //create products from that data
        //append that data to inventory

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



        return inventory;
    }

    public static void listAllProducts(ArrayList<Product> inventory ){
        for (int i = 0; i < inventory.size(); i++) {
            Product p = inventory.get(i);
            System.out.print(p.toString());
        }

    }

    public static void addProduct(){
        int makeId = 0;
        String makeName = "";
        float makePrice = 0f;
        //prompt user for Id, name, and price
        makeId = ConsoleHelper.promptForInt("Enter the product ID: ");
        makeName = ConsoleHelper.promptForString("Enter the name of the product: ");
        makePrice = ConsoleHelper.promptForFloat("Enter the price of the product: ");

        //create new product with new values
        Product newProduct = new Product(makeId, makeName,makePrice);
        inventory.add(newProduct);
        listAllProducts(inventory);

    }






}
