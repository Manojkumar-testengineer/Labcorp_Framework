package org.example.models.api;

import java.util.List;

public class OrderRequest {

    public String order_id;
    public Customer customer;
    public List<Item> items;
    public Payment payment;
    public Shipping shipping;
    public String order_status;
    public String created_at;

    public static class Customer {
        public String name;
        public String email;
        public String phone;
        public Address address;
    }

    public static class Address {
        public String street;
        public String city;
        public String state;
        public String zipcode;
        public String country;
    }

    public static class Item {
        public String product_id;
        public String name;
        public int quantity;
        public double price;
    }

    public static class Payment {
        public String method;
        public String transaction_id;
        public double amount;
        public String currency;
    }

    public static class Shipping {
        public String method;
        public double cost;
        public String estimated_delivery;
    }
}