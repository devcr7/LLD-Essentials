package org.example.solid_principles;

import java.util.List;

public class ExcelReportGenerator extends ReportGenerator {

    public ExcelReportGenerator(List<Employee> employees) {
        super(employees);
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        for (Employee employee : getEmployees()) {
            sb.append("Excel report for ").append(employee.getName())
                    .append(": ").append(employee.getEmployeeId()).append(".xlsx\n");
        }
        return sb.toString();

    }
}

