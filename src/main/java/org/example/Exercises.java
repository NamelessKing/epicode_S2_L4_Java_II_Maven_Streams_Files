package org.example;

import org.example.models.Customer;
import org.example.models.Order;
import org.example.models.Product;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalDouble;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Exercises {


    /**
     * Esercizio #1 - Streams II
     * Raggruppare gli ordini per cliente utilizzando Stream e Lambda Expressions.
     * Creare una mappa in cui la chiave è il cliente e il valore è una lista di ordini effettuati da quel cliente
     */
    public Map<Customer, List<Order>> groupOrdersByCustomer(List<Order> orders) {
        if (orders == null) return Map.of();

        return orders.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(order -> order.getCustomer()));
    }


    /**
     * Esercizio #2 - Streams II
     * Calcolare il totale delle vendite per ogni cliente utilizzando Stream e Lambda Expressions.
     * Creare una mappa in cui la chiave è il cliente e il valore è l'importo totale venduto a quel cliente.
     * L'importo totale è la somma di tutti i prezzi dei prodotti in ogni ordine del cliente.
     */
    public Map<Customer, Double> calculateTotalSalesPerCustomer(List<Order> orders) {
        if (orders == null) return Map.of();

        return orders.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer(),
                        Collectors.summingDouble(order -> order.getTotalAmount())));

    }


    /**
     * Esercizio #3 - Streams II
     * Trovare i prodotti più costosi in un elenco di prodotti.
     * Dato un elenco di prodotti, identificare il prodotto (o i prodotti) con il prezzo più alto.
     * Gestire i casi edge (lista vuota, valori nulli).
     */
    public List<Product> findMostExpensiveProducts(List<Product> products) {
        OptionalDouble maxPrice = products.stream()
                .filter(Objects::nonNull)
                .mapToDouble(Product::getPrice)
                .max();

        if (maxPrice.isPresent()){
            return products.stream()
                    .filter(Objects::nonNull)
                    .filter(product -> product.getPrice().equals(maxPrice.getAsDouble()))
                    .toList();

        }
        return List.of();
    }


}
