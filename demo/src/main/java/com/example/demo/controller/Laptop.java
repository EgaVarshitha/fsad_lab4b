package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.model.Manufacturer;

@Component
public class Laptop {

    private int id = 1;
    private String model = "Pavilion";
    private double price = 85000;

    @Autowired
    private Manufacturer manufacturer;

    public void displayDetails() {

        System.out.println("Laptop ID: " + id);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);

        System.out.println("Manufacturer ID: " + manufacturer.getId());
        System.out.println("Manufacturer Name: " + manufacturer.getName());
        System.out.println("Country: " + manufacturer.getCountry());
    }
}