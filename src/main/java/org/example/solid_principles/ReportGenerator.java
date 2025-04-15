package org.example.solid_principles;

/*
    ✅ Problem Statement: Report Generator System
    You are building a Report Generator System for a company that generates different types of reports such as:

    PDF Report

    Excel Report

    CSV Report

    Each report is generated based on a list of Employee data.
 */

import java.util.List;

public abstract class ReportGenerator {
    private List<Employee> employees;

    public ReportGenerator(List<Employee> employees) {
        this.employees = employees;
    }

    abstract public String generateReport();

    public List<Employee> getEmployees() {
        return employees;
    }
}

