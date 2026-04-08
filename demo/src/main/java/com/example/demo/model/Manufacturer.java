package com.example.demo.model;
import org.springframework.stereotype.Component;

@Component
public class Manufacturer {

    private int id;
    private String name;
    private String country;

    public Manufacturer() {
        id = 101;
        name = "Dell";
        country = "USA";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }
}