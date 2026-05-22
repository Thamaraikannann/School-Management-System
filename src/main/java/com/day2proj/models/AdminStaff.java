package com.day2proj.models;

public class AdminStaff extends Staff {

    private double baseSalary;
    private int overtimeHours;
    private double hourlyRate;

    public AdminStaff(int staffId,
                      String name,
                      double baseSalary,
                      int overtimeHours,
                      double hourlyRate) {

        super(staffId, name);

        this.baseSalary = baseSalary;
        this.overtimeHours = overtimeHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {

        return baseSalary + (overtimeHours * hourlyRate);
    }

    @Override
    public void displayDetails() {

        System.out.println("Admin Staff ID : " + getStaffId());
        System.out.println("Name           : " + getName());
        System.out.println("Salary         : " + calculateSalary());
        System.out.println("Tax            : " + calculateTax());

        System.out.println("----------------------------");
    }
}