package com.inventory.dao;

import com.inventory.database.DatabaseConnection;
import com.inventory.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {

    public void getAllProducts() {

        String query = "SELECT * FROM products";

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query);

                ResultSet resultSet =
                        preparedStatement.executeQuery()

        ) {

            while (resultSet.next()) {

                Product product = new Product(

                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("size_mm"),
                        resultSet.getString("type"),
                        resultSet.getInt("units_per_bag"),
                        resultSet.getInt("stock_bags"),
                        resultSet.getDouble("price_ars")
                );

                System.out.println(product);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving products.");

            e.printStackTrace();
        }
    }
    public void addProduct(Product product) {

        String query = """
            INSERT INTO products
            (name, size_mm, type, units_per_bag, stock_bags, price_ars)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query)

        ) {

            preparedStatement.setString(1, product.getName());
            preparedStatement.setInt(2, product.getSizeMm());
            preparedStatement.setString(3, product.getType());
            preparedStatement.setInt(4, product.getUnitsPerBag());
            preparedStatement.setInt(5, product.getStockBags());
            preparedStatement.setDouble(6, product.getPriceArs());

            preparedStatement.executeUpdate();

            System.out.println("Product added successfully.");

        } catch (SQLException e) {

            System.out.println("Error adding product.");

            e.printStackTrace();
        }
    }
    public void updateStock(int productId, int newStock) {

        String query = """
            UPDATE products
            SET stock_bags = ?
            WHERE id = ?
            """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query)

        ) {

            preparedStatement.setInt(1, newStock);
            preparedStatement.setInt(2, productId);

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                System.out.println("Stock updated successfully.");

            } else {

                System.out.println("Product not found.");
            }

        } catch (SQLException e) {

            System.out.println("Error updating stock.");

            e.printStackTrace();
        }
    }
    public void deleteProduct(int productId) {

        String query = """
            DELETE FROM products
            WHERE id = ?
            """;

        try (

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(query)

        ) {

            preparedStatement.setInt(1, productId);

            int rowsAffected =
                    preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                System.out.println("Product deleted successfully.");

            } else {

                System.out.println("Product not found.");
            }

        } catch (SQLException e) {

            System.out.println("Error deleting product.");

            e.printStackTrace();
        }
    }
}