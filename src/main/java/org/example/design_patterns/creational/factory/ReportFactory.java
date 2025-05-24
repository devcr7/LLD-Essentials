package org.example.design_patterns.creational.factory;

import org.example.solid_principles.*;

import java.util.List;

public class ReportFactory {

    public static ReportGenerator getInstance(ReportType reportType, List<Employee> employees) {
        switch(reportType) {
            case CSV -> {
                return new CSVReportGenerator(employees);
            }
            case EXCEL -> {
                return new ExcelReportGenerator(employees);
            }
            case PDF -> {
                return new PDFReportGenerator(employees);
            }
        }
        return null;
    }
}
