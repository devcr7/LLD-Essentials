package org.example;

import org.example.design_patterns.behavioral.COR.*;
import org.example.design_patterns.behavioral.iterator.Playlist;
import org.example.design_patterns.behavioral.iterator.PlaylistIterator;
import org.example.design_patterns.behavioral.observer.Channel;
import org.example.design_patterns.behavioral.observer.Subscriber;
import org.example.design_patterns.behavioral.observer.YouTubeChannel;
import org.example.design_patterns.behavioral.observer.YouTubeSubscriber;
import org.example.design_patterns.behavioral.state.OrderContext;
import org.example.design_patterns.behavioral.strategy.PaymentFactory;
import org.example.design_patterns.behavioral.strategy.PaymentProcessor;
import org.example.design_patterns.behavioral.strategy.PaymentStrategy;
import org.example.design_patterns.behavioral.strategy.PaymentType;
import org.example.design_patterns.creational.abstract_factory.PlatformType;
import org.example.design_patterns.creational.abstract_factory.PlatformUIToolFactory;
import org.example.design_patterns.creational.abstract_factory.UIToolFactory;
import org.example.design_patterns.creational.builder.Student;
import org.example.design_patterns.creational.factory.ReportFactory;
import org.example.design_patterns.creational.factory.ReportType;
import org.example.design_patterns.creational.singleton.Singleton;
import org.example.design_patterns.structural.decorator.*;
import org.example.solid_principles.*;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
//        demonstrateSolidPrinciples();
//        demonstrateAbstractFactory();
//        demonstrateBuilderPattern();
//        demonstrateSingleton();

//        demonstrateStrategy();
//        demonstrateObserver();
//        demonstrateIterator();
//        demonstrateStatePattern();
//        demonstrateChainOfResponsibility();

//        demonstrateDecorator();
    }

    static void demonstrateSolidPrinciples() throws InterruptedException {
        /*  Single Responsibility:  A class should have only one reason to change, i.e. it should have only one responsibility.
            Promotes loose coupling, parallel development.

            Open/Closed: Classes should be open for extension but closed for modification, bringing new functionality without changing the existing code.
        */

        System.out.println("Demonstrating SRP: ");

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "28", "alice@email.com"),
                new Employee("Bob", "32", "bob@email.com")
        );

        ReportGenerator pdfReport = ReportFactory.getInstance(ReportType.PDF, employees);
        ReportGenerator excelReport = ReportFactory.getInstance(ReportType.EXCEL, employees);
        ReportGenerator csvReport = ReportFactory.getInstance(ReportType.CSV, employees);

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

    static void demonstrateAbstractFactory() {
        ///  A scenario in which based on the runtime environment of the application the corresponding
        ///  UI tool type is fetched, ex. if platform is Mac then mac related UI Tools if windows then windows related
        ///  Creates factories of factories ie unlike factory pattern it creates family of product instead of product of one type
        PlatformType runtimePlatform = PlatformType.MAC;
        UIToolFactory uiToolFactory = PlatformUIToolFactory.getPlatFormUIToolFactory(runtimePlatform); /// this even demonstrates factory pattern

        uiToolFactory.getButton().display();
        uiToolFactory.getMenu().show();

        runtimePlatform = PlatformType.WINDOWS;
        uiToolFactory = PlatformUIToolFactory.getPlatFormUIToolFactory(runtimePlatform);

        uiToolFactory.getButton().display();
        uiToolFactory.getMenu().show();
    }

    static void demonstrateBuilderPattern() {
        Student student = new Student.Builder()
                .firstName("fasdf")
                .lastName("ft5fasfd")
                .contact("534653463")
                .email("fasdf@fasdf.com")
                .build();
        System.out.println(student.toString());
    }

    static void demonstrateSingleton() {
        Singleton instance1 = Singleton.getInstance();
        Singleton instance2 = Singleton.getInstance();
    }

    static void demonstrateStrategy() {
        PaymentStrategy paymentStrategy = PaymentFactory.getPaymentStrategy(PaymentType.UPI);
        PaymentProcessor paymentProcessor = PaymentProcessor.getPaymentProcessorInstance(paymentStrategy);

        paymentProcessor.processPayment();

        paymentStrategy = PaymentFactory.getPaymentStrategy(PaymentType.CASH);
        paymentProcessor = PaymentProcessor.getPaymentProcessorInstance(paymentStrategy);
        paymentProcessor.setPaymentStrategy(paymentStrategy);

        paymentProcessor.processPayment();
    }

    static void demonstrateObserver() {
        Subscriber subscriber1 = new YouTubeSubscriber("Divyanshu", "dviyanshu7@gmail.com");
        Subscriber subscriber2 = new YouTubeSubscriber("Priya", "priya@gmail.com");

        Channel channel = new YouTubeChannel();

        channel.addSubscriber(subscriber1);
        channel.addSubscriber(subscriber2);

        String video = "CR7 tutorials";

        channel.uploadVideo(video);
        subscriber2.unSubscribeChannel(channel);

        video = "LM10 tutorials";

        channel.uploadVideo(video);
    }

    static void demonstrateIterator() {
        Playlist playlist = new Playlist();
        playlist.addSong("Song 1");
        playlist.addSong("Song 2 Fav");
        playlist.addSong("Song 3");
        playlist.addSong("Song 4 Fav");
        playlist.addSong("Song 5");

        PlaylistIterator simpleIterator = playlist.iterator("simple");
        while (simpleIterator.hasNext()) {
            System.out.println("Playing: " + simpleIterator.next());
        }

        PlaylistIterator shuffledIterator = playlist.iterator("shuffled");
        while (shuffledIterator.hasNext()) {
            System.out.println("Playing: " + shuffledIterator.next());
        }

        PlaylistIterator favoriteIterator = playlist.iterator("fav");
        while (favoriteIterator.hasNext()) {
            System.out.println("Playing: " + favoriteIterator.next());
        }
    }

    static void demonstrateStatePattern() {
        ///  Allow an object to change its behavior when its internal state changes

        OrderContext order = new OrderContext();

        order.printStatus();    // New
        order.next();           // -> Processing
        order.printStatus();
        order.next();           // -> Shipped
        order.printStatus();
        order.cancel();         // Shouldn't be allowed
        order.next();           // -> Delivered
        order.printStatus();
    }

    static void demonstrateChainOfResponsibility() {
        /*
            Contains:
                1. Handler Abstraction: Handles requests and provides successor link.
                2. Concrete Handlers: Implementation of interface.
         */

        OrderHandler waiter = new Waiter();
        OrderHandler chef = new Chef();
        OrderHandler packager = new Packager();
        OrderHandler delivery = new DeliveryPerson();

        // Set up the chain
        waiter.setNext(chef);
        chef.setNext(packager);
        packager.setNext(delivery);

        // Place a dine-in order
        Order dineInOrder = new Order("Pasta", false);
        waiter.handle(dineInOrder);

        System.out.println();

        // Place a delivery order
        Order deliveryOrder = new Order("Burger", true);
        waiter.handle(deliveryOrder);
    }

    static void demonstrateDecorator() {
        Coffee espresso = new Espresso();
        espresso = new MilkDecorator(espresso);
        espresso = new SugarDecorator(espresso);

        System.out.println("Order 1 : " + espresso.getDescription());
        System.out.println("Total Cost: $" + espresso.getPrice());
        System.out.println();

        Coffee cappuccino = new Cappuccino();
        cappuccino = new VanillaDecorator(cappuccino);

        System.out.println("Order 2: " + cappuccino.getDescription());
        System.out.println("Total Cost: $" + cappuccino.getPrice());
    }
}