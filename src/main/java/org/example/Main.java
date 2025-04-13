package org.example;

import org.example.solid.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        /*  Single Responsibility:  A class should have only one reason to change, i.e. it should have only one responsibility.
            Promotes loose coupling, parallel development.

            Open/Closed: Classes should be open for extension but closed for modification, bringing new functionality without changing the existing code.
        */

        System.out.println("Demonstrating SRP: ");

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "28", "alice@email.com"),
                new Employee("Bob", "32", "bob@email.com")
        );

        ReportGenerator pdfReport = new PDFReportGenerator(employees);
        ReportGenerator excelReport = new ExcelReportGenerator(employees);
        ReportGenerator csvReport = new CSVReportGenerator(employees);

        ReportSaver saver = new ReportSaver();
        saver.save(pdfReport.generateReport(), "pdf");
        saver.save(excelReport.generateReport(), "excel");
        saver.save(csvReport.generateReport(), "csv");

        //  Liskov Substitution: Subtypes/classes can be substituted for their base types/classes without altering the correctness of the program.

        System.out.println("Demonstrating LSP: ");

        List<ReportGenerator> reports = List.of(
                new PDFReportGenerator(employees),
                new ExcelReportGenerator(employees),
                new CSVReportGenerator(employees)
        );

        for (ReportGenerator report : reports) {
            System.out.println(report.generateReport());
        }

        //  Dependency inversion: High level modules should not depend on low level, both should depend on abstraction.
        //  Similar to dependency injection.

        System.out.println("Demonstrating DI: ");

        ReportService service = new ReportService(pdfReport);
        System.out.println(service.generate());
    }
}