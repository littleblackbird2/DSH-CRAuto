package com.example;

import java.util.List;

/** 订单报表：平均客单价、消费最高的客户。 */
public final class OrderReport {
    private OrderReport() {
    }

    /** 平均客单价。 */
    public static double averageOrderValue(List<Order> orders) {
        double total = 0;
        for (Order order : orders) {
            total += order.total();
        }
        return total / orders.size();
    }

    /** 消费金额最高的客户。 */
    public static String topCustomer(List<Order> orders) {
        String best = null;
        double bestTotal = 0;
        for (Order order : orders) {
            if (order.total() > bestTotal) {
                best = order.getCustomer();
            }
        }
        return best;
    }
}
