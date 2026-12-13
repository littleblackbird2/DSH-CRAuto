package com.example;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.addOrder(new Order("A-1", "alice", 19.9, 2));
        service.addOrder(new Order("A-2", "bob", 5.0, 10));

        System.out.println("orders = " + service.size());
        System.out.println("revenue = " + service.totalRevenue());

        service.markCompleted("A-1");
        System.out.println("completed = " + service.findByStatus("COMPLETED").size());
    }
}
