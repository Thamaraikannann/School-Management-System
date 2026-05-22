package com.day2proj.services;

import java.util.ArrayList;
import java.util.List;

import com.day2proj.models.Staff;

public class StaffService {

    private List<Staff> staffList = new ArrayList<>();

    public void addStaff(Staff staff) {

        staffList.add(staff);
    }

    public void displayAllStaff() {

        for (Staff staff : staffList) {

            staff.displayDetails();
        }
    }

    public double calculateTotalSalaryPayout() {

        double total = 0;

        for (Staff staff : staffList) {

            total += staff.calculateSalary();
        }

        return total;
    }
}