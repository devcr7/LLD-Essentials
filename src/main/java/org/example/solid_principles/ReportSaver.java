package org.example.solid_principles;

public class ReportSaver {
    public void save(String content, String fileType) {
        System.out.println("=== Saving " + fileType.toUpperCase() + " Report ===");
        System.out.println(content);
        System.out.println("Report saved successfully!\n");
    }
}
