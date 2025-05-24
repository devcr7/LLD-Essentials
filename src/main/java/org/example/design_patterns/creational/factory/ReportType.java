package org.example.design_patterns.creational.factory;

public enum ReportType {
    PDF("pdf"),
    CSV("csv"),
    EXCEL("xlsx");

    private String value;

    ReportType(String value) {
        this.value = value;
    }
}
