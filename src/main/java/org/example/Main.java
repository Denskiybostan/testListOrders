package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {

        class Order {
            private String product;
            private double cost;

            public Order(String product, double cost) {
                this.product = product;
                this.cost = cost;
            }

            public String getProduct() {
                return product;
            }

            public double getCost() {
                return cost;
            }
        }
                List<Order> orders = List.of(
                        new Order("Laptop", 1200.0),
                        new Order("Smartphone", 800.0),
                        new Order("Laptop", 1500.0),
                        new Order("Tablet", 500.0),
                        new Order("Smartphone", 900.0)
                );
                Map<String, List<Order>> order = orders.stream()
                        .collect(Collectors.groupingBy(Order::getProduct));
                System.out.println(order);
                Map<String, Double> orderSum = orders.stream()
                        .collect(Collectors.groupingBy(Order::getProduct,Collectors.summingDouble(Order::getCost)));
                System.out.println(orderSum);
                List<Order> sortedOrders = orders.stream()
                        .sorted(Comparator.comparing(Order::getCost)).toList();
                System.out.println(sortedOrders);
                List<Order> mostOrdersCost = orders.stream()
                        .sorted(Comparator.comparing(Order::getCost).reversed())
                        .limit(3).toList();
                System.out.println(mostOrdersCost);
                List<Order> topThreeOrders = orders.stream()
                        .sorted(Comparator.comparing(Order::getCost).reversed())
                        .limit(3).toList();
                topThreeOrders.forEach(o -> System.out.println(o.getProduct() + " - " + o.getCost()));
                double totalCost = topThreeOrders.stream()
                        .mapToDouble(Order::getCost)
                        .sum();
                System.out.println(totalCost);
    }

}
