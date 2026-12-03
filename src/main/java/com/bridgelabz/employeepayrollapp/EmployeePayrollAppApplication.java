/*
 * File: EmployeePayrollAppApplication.java
 * Description: Main bootstrap entry point for the Employee Payroll Service
 *              Spring Boot application. Initializes auto-configuration,
 *              component scanning, and the embedded servlet container.
 *
 * Author: Deepanwitha
 * Inherited Foundation: BridgeLabz EmployeePayrollApp (Utakarsh Jain)
 */

package com.bridgelabz.employeepayrollapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Configures and launches the Employee Payroll Spring Boot application.
 */
@SpringBootApplication
public class EmployeePayrollAppApplication {

    /**
     * Application entry point invoked by the JVM to start the Spring Boot context.
     *
     * @param commandLineArgs optional runtime arguments passed at startup
     */
    public static void main(String[] commandLineArgs) {
        SpringApplication.run(EmployeePayrollAppApplication.class, commandLineArgs);
    }
}
