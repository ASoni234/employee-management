package com.ema.employee_service.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import tools.jackson.databind.annotation.EnumNaming;

@Entity
@Table(name="employee")
public class Employee {
    @Id
    private int e_id;
    private String e_name;
    private double salary;
    private String title;

    public Employee() {

    }
    public Employee(int e_id, String e_name, double salary, String title) {
        this.e_id = e_id;
        this.e_name = e_name;
        this.salary = salary;
        this.title = title;
    }

    public String getE_name() {
        return e_name;
    }

    public void setE_name(String e_name) {
        this.e_name = e_name;
    }

    public int getE_id() {
        return e_id;
    }

    public void setE_id(int e_id) {
        this.e_id = e_id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
