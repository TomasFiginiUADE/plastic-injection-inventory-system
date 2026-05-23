package com.inventory;

import com.inventory.dao.ProductDAO;
import com.inventory.model.Product;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ProductDAO productDAO = new ProductDAO();

        int option;

        do {

            System.out.println("""
                    
                    ===== PLASTIC INJECTION INVENTORY SYSTEM =====
                    
                    1 - Show products
                    2 - Add product
                    3 - Update stock
                    4 - Delete product
                    5 - Exit
                    
                    Select an option:
                    """);

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {

                case 1:

                    productDAO.getAllProducts();

                    break;

                case 2:

                    Product product = new Product();

                    System.out.println("Product name:");
                    product.setName(scanner.nextLine());

                    System.out.println("Size in mm:");
                    product.setSizeMm(scanner.nextInt());
                    scanner.nextLine();

                    System.out.println("Type:");
                    product.setType(scanner.nextLine());

                    System.out.println("Units per bag:");
                    product.setUnitsPerBag(scanner.nextInt());

                    System.out.println("Stock bags:");
                    product.setStockBags(scanner.nextInt());

                    System.out.println("Price in ARS:");
                    product.setPriceArs(scanner.nextDouble());

                    productDAO.addProduct(product);

                    break;

                case 3:

                    System.out.println("Product ID:");

                    int updateId = scanner.nextInt();

                    System.out.println("New stock:");

                    int newStock = scanner.nextInt();

                    productDAO.updateStock(
                            updateId,
                            newStock
                    );

                    break;

                case 4:

                    System.out.println("Product ID to delete:");

                    int deleteId = scanner.nextInt();

                    productDAO.deleteProduct(deleteId);

                    break;

                case 5:

                    System.out.println("Closing system.");

                    break;

                default:

                    System.out.println("Invalid option.");
            }

        } while (option != 5);

        scanner.close();
    }
}