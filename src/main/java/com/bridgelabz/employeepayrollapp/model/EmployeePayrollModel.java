/*
 * File: EmployeePayrollModel.java
 * Description: Domain model representing an employee payroll record
 *              (name and salary) returned by the service and controller layers.
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.model;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Represents an employee's payroll state within the domain and service layers.
 */
public class EmployeePayrollModel {

    private String name;
    private double salary;

    /**
     * Default no-argument constructor.
     */
    @JsonCreator
    public EmployeePayrollModel() {
    }

    /**
     * Constructs a payroll model with the specified employee name and salary.
     *
     * @param employeeName   the employee's name
     * @param employeeSalary the employee's salary amount
     */
    public EmployeePayrollModel(String employeeName, double employeeSalary) {
        this.name = employeeName;
        this.salary = employeeSalary;
    }

    public String getName() {
        return name;
    }

    public void setName(String employeeName) {
        this.name = employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double employeeSalary) {
        this.salary = employeeSalary;
    }
}
