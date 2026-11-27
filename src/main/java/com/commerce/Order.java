package com.commerce;

import java.util.ArrayList;
import java.util.List;

public class Order {

    private Long orderId;
    private List<OrderItem> items = new ArrayList<>();

    public Order(Long orderId) {
        this.orderId = orderId;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        return items.stream()
                .mapToDouble(OrderItem::getSubtotal)
                .sum();
    }

    public Long getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }
}