package org.example.solid_principles;

import java.util.List;

public class PDFReportGenerator extends ReportGenerator {

    public PDFReportGenerator(List<Employee> employees) {
        super(employees);
    }

    @Override
    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        for (Employee employee : getEmployees()) {
            sb.append("PDF report for ").append(employee.getName())
                    .append(": ").append(employee.getEmployeeId()).append(".pdf\n");
        }
        return sb.toString();

    }
}

