package com.example.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class Car implements Serializable {
    private Integer id;
    private String model;
    private Double price;
    //private List<Owner> owners;
    //private Map<String, String> features;  //color: whitereddish
    private CarCompany carCompany; // BMW, Audi

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public CarCompany getCarCompany() {
        return carCompany;
    }

    public void setCarCompany(CarCompany carCompany) {
        this.carCompany = carCompany;
    }

}