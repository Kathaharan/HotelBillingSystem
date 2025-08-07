package model;

import java.util.*;

public class Order {
    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public int getTotal() {
        return items.stream().mapToInt(OrderItem::getTotalPrice).sum();
    }
}

