package org.example.solid;

public class ReportService {
    private final ReportGenerator generator;

    // Constructor injection
    public ReportService(ReportGenerator generator) {
        this.generator = generator;
    }

    public String generate() {
        return generator.generateReport();
    }
}
