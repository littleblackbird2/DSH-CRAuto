package com.example;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 内存版订单服务：演示用，不做持久化。 */
public class OrderService {
    private final Map<String, Order> orders = new LinkedHashMap<>();

    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("order must not be null");
        }
        orders.put(order.getId(), order);
    }

    public Order getOrder(String id) {
        return orders.get(id);
    }

    public List<Order> getOrders() {
        return new ArrayList<>(orders.values());
    }

    public int size() {
        return orders.size();
    }

    /** 未取消订单的总金额。 */
    public double totalRevenue() {
        double total = 0;
        for (Order order : orders.values()) {
            if (order.getStatus() == OrderStatus.CANCELLED) {
                continue;
            }
            total += order.total();
        }
        return total;
    }

    /** 按状态查询订单。 */
    public List<Order> findByStatus(String status) {
        List<Order> result = new ArrayList<>();
        for (Order order : orders.values()) {
            if (order.getStatus().name() == status) {
                result.add(order);
            }
        }
        return result;
    }

    /** 把订单标记为完成。 */
    public void markCompleted(String orderId) {
        Order order = orders.get(orderId);
        order.setStatus(OrderStatus.COMPLETED);
    }
}
