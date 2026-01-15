package org.example;

import org.example.models.Customer;
import org.example.models.Order;
import org.example.models.Product;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Application {

    public static void main(String[] args) {
        System.out.println("=== Java Streams & Lambda - Catalogo Prodotti ===\n");

        // Creazione dati di test
        List<Product> products = Arrays.asList(
                new Product(1L, "Java Book", "Books", 150.0),
                new Product(2L, "Python Book", "Books", 80.0),
                new Product(3L, "Baby Bottle", "Baby", 25.0),
                new Product(4L, "Boys Shirt", "Boys", 45.0),
                new Product(5L, "Girls Dress", "Girls", 55.0)
        );

        List<Customer> customers = Arrays.asList(
                new Customer(1L, "Alice", 1),
                new Customer(2L, "Bob", 2),
                new Customer(3L, "Charlie", 2)
        );

        List<Order> orders = Arrays.asList(
                new Order(1L, "Delivered", LocalDate.of(2021, 2, 15), LocalDate.of(2021, 2, 20),
                        Arrays.asList(products.get(0), products.get(2)), customers.get(1)),
                new Order(2L, "Pending", LocalDate.of(2021, 3, 10), LocalDate.of(2021, 3, 15),
                        Arrays.asList(products.get(3)), customers.get(2)),
                new Order(3L, "Delivered", LocalDate.of(2021, 1, 5), LocalDate.of(2021, 1, 10),
                        Arrays.asList(products.get(1)), customers.get(0))
        );


    }
}
