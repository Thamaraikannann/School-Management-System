package com.day2proj;

import com.day2proj.models.AdminStaff;
import com.day2proj.models.Intern;
import com.day2proj.models.Principal;
import com.day2proj.models.Staff;
import com.day2proj.models.Teacher;
import com.day2proj.services.StaffService;

public class App {

    public static void main(String[] args) {

        StaffService staffService = new StaffService();

        Staff teacher = new Teacher(
                101,
                "Arun",
                "Maths",
                30000,
                5000
        );

        Staff admin = new AdminStaff(
                102,
                "Kumar",
                25000,
                10,
                300
        );

        Staff principal = new Principal(
                103,
                "Ravi",
                "Physics",
                50000,
                10000,
                15000
        );

        Staff intern = new Intern(
                104,
                "Priya",
                8000
        );

        staffService.addStaff(teacher);
        staffService.addStaff(admin);
        staffService.addStaff(principal);
        staffService.addStaff(intern);

        System.out.println("===== SCHOOL STAFF DETAILS =====");

        staffService.displayAllStaff();

        System.out.println(
                "Total Salary Payout : "
                        + staffService.calculateTotalSalaryPayout()
        );
    }
}