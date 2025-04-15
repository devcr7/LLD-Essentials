package org.example.solid_principles;

import java.util.List;

public class CSVReportGenerator extends ReportGenerator {

    public CSVReportGenerator(List<Employee> employees) {
        super(employees);
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        for (Employee employee : getEmployees()) {
            sb.append("CSV report for ").append(employee.getName())
                    .append(": ").append(employee.getEmployeeId()).append(".csv\n");
        }
        return sb.toString();
    }
}

