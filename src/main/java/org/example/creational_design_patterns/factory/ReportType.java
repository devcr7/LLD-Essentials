package org.example.creational_design_patterns.factory;

public enum ReportType {
    PDF("pdf"),
    CSV("csv"),
    EXCEL("xlsx");

    private String value;

    ReportType(String value) {
        this.value = value;
    }
}
