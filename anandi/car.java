package com.anandi;

class vehicle {
    String brand;

    vehicle(String name) {
        this.brand = name;
        System.out.println("Brand " + brand);
    }
}

public class car extends vehicle {
    String model;

    car(String brand, String model) {
        super(brand); 
        this.model = model;
        System.out.println("model: " + model);
    }

    public static void main(String[] args) {
        student1 obj = new student1("Tata", "Nexon");
    }

}


