package org.example.solid_principles;

public class Employee {
    private Long employeeId;
    private String name;
    private String age;
    private String email;

    public Employee(String name, String age, String email) throws InterruptedException {

        this.employeeId = System.currentTimeMillis();
        Thread.sleep(1);

        this.name = name;
        this.age = age;
        this.email = email;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }
}
