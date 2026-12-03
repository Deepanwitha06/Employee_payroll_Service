/*
 * File: EmployeePayrollDTO.java
 * Description: Data Transfer Object representing incoming employee payroll
 *              request payloads (name and salary) for REST endpoints.
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.dto;

import com.fasterxml.jackson.annotation.JsonCreator;

/**
 * Encapsulates employee payroll request data submitted over HTTP.
 */
public class EmployeePayrollDTO {

    private String name;
    private double salary;

    /**
     * Default no-argument constructor required for JSON deserialization.
     */
    @JsonCreator
    public EmployeePayrollDTO() {
    }

    /**
     * Constructs a payroll DTO with the specified employee name and salary.
     *
     * @param employeeName   the employee's name
     * @param employeeSalary the employee's salary amount
     */
    public EmployeePayrollDTO(String employeeName, double employeeSalary) {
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
