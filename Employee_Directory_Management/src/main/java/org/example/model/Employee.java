package org.example.model;

public class Employee {

    private int id;
    private String name;
    private String email;
    private String phone;
    private String department;
    private double salary;
    private String position;

    public Employee() {}

    public Employee(int id, String name, String email, String phone,
                    String department, double salary, String position) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.salary = salary;
        this.position = position;
    }

    // ---------- Getters ----------
    public int getId()           { return id; }
    public String getName()      { return name; }
    public String getEmail()     { return email; }
    public String getPhone()     { return phone; }
    public String getDepartment(){ return department; }
    public double getSalary()    { return salary; }
    public String getPosition()  { return position; }

    // ---------- Setters ----------
    public void setId(int id)                  { this.id = id; }
    public void setName(String name)           { this.name = name; }
    public void setEmail(String email)         { this.email = email; }
    public void setPhone(String phone)         { this.phone = phone; }
    public void setDepartment(String department){ this.department = department; }
    public void setSalary(double salary)       { this.salary = salary; }
    public void setPosition(String position)   { this.position = position; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', email='" + email +
               "', phone='" + phone + "', department='" + department +
               "', salary=" + salary + ", position='" + position + "'}";
    }
}

