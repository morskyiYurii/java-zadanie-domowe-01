package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class Zadanie4 {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD003", "W TRAKCIE", Arrays.asList(
                        new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
                )),
                new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
                )),
                new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800),
                        new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
                )),
                new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
                )),
                new Order("ORD007", "ANULOWANE", Arrays.asList(
                        new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
                )),
                new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                        new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                )),
                new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                        new OrderItem("Biurko Ikea", "Meble", 1, 800)
                )),
                new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                        new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                        new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                        new OrderItem("Dywan", "Dekoracje", 1, 350)
                ))
        );
        System.out.println(getTopProductsByCategory(orders));
    }

    public static Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
        Map<String, Map<String, Long>> counts = orders.stream()
                .filter(o -> o.getStatus().equals("ZREALIZOWANE"))
                .flatMap(o -> o.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getCategory,
                        Collectors.groupingBy(OrderItem::getProductName, LinkedHashMap::new, Collectors.counting())
                ));

        Map<String, List<ProductStats>> result = new HashMap<>();

        counts.forEach((category, products) -> {
            List<ProductStats> top3 = products.entrySet().stream()
                    .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                    .limit(3)
                    .map(p -> new ProductStats(p.getKey(), p.getValue()))
                    .toList();
            result.put(category, top3);
        });

        return result;
    }

    static class OrderItem {
        private String productName;
        private String category;
        private int quantity;
        private double price;

        public OrderItem(String productName, String category, int quantity, double price) {
            this.productName = productName;
            this.category = category;
            this.quantity = quantity;
            this.price = price;
        }

        public String getProductName() {
            return productName;
        }

        public void setProductName(String productName) {
            this.productName = productName;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }
    }

    static class Order {
        private String orderId;
        private String status; // "ZREALIZOWANE", "W TRAKCIE", "ANULOWANE"
        private List<OrderItem> items;

        public Order(String orderId, String status, List<OrderItem> items) {
            this.orderId = orderId;
            this.status = status;
            this.items = items;
        }

        public String getOrderId() {
            return orderId;
        }

        public void setOrderId(String orderId) {
            this.orderId = orderId;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public List<OrderItem> getItems() {
            return items;
        }

        public void setItems(List<OrderItem> items) {
            this.items = items;
        }
    }

    static class ProductStats {
        private String productName;
        private long orderCount;

        public ProductStats(String productName, long orderCount) {
            this.productName = productName;
            this.orderCount = orderCount;
        }

        public String getProductName() {
            return productName;
        }

        public long getOrderCount() {
            return orderCount;
        }

        @Override
        public String toString() {
            return "ProductStats(\"" + productName + "\", " + orderCount + ")";
        }
    }
}
