package org.example.solid_principles;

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
