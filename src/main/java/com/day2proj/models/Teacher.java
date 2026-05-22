package com.day2proj.models;

public class Teacher extends Staff {

    private String subject;
    private double baseSalary;
    private double incentive;

    public Teacher(int staffId,
                   String name,
                   String subject,
                   double baseSalary,
                   double incentive) {

        super(staffId, name);

        this.subject = subject;
        this.baseSalary = baseSalary;
        this.incentive = incentive;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + incentive;
    }

    @Override
    public void displayDetails() {

        System.out.println("Teacher ID : " + getStaffId());
        System.out.println("Name       : " + getName());
        System.out.println("Subject    : " + subject);
        System.out.println("Salary     : " + calculateSalary());
        System.out.println("Tax        : " + calculateTax());

        System.out.println("----------------------------");
    }
}