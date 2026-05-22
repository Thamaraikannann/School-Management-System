package com.day2proj.models;

public class Intern extends Staff {

    private double stipend;

    public Intern(int staffId,
                  String name,
                  double stipend) {

        super(staffId, name);

        this.stipend = stipend;
    }

    @Override
    public double calculateSalary() {

        return stipend;
    }

    @Override
    public double calculateTax() {

        return 0;
    }

    @Override
    public void displayDetails() {

        System.out.println("Intern ID : " + getStaffId());
        System.out.println("Name      : " + getName());
        System.out.println("Stipend   : " + calculateSalary());
        System.out.println("Tax       : " + calculateTax());

        System.out.println("----------------------------");
    }
}