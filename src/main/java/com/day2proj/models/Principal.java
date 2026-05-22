package com.day2proj.models;

public class Principal extends Teacher {

    private double allowance;

    public Principal(int staffId,
                     String name,
                     String subject,
                     double baseSalary,
                     double incentive,
                     double allowance) {

        super(staffId, name, subject, baseSalary, incentive);

        this.allowance = allowance;
    }

    @Override
    public double calculateSalary() {

        return super.calculateSalary() + allowance;
    }

    @Override
    public void displayDetails() {

        System.out.println("Principal ID : " + getStaffId());
        System.out.println("Name         : " + getName());
        System.out.println("Salary       : " + calculateSalary());
        System.out.println("Tax          : " + calculateTax());

        System.out.println("----------------------------");
    }
}