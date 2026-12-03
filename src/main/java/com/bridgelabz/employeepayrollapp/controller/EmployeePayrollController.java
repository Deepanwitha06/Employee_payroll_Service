/*
 * File: EmployeePayrollController.java
 * Description: REST controller exposing the base HTTP endpoints for the
 *              Employee Payroll Service under /employeepayrollservice.
 *              Implements Section 1 UC2 using Spring Boot REST annotations
 *              without DTO, service layer, or CRUD persistence yet.
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Handles incoming HTTP requests for the {@code /employeepayrollservice} API.
 */
@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    /**
     * Handles GET requests to the base payroll endpoint.
     *
     * @return HTTP 200 OK with a confirmation message
     */
    @GetMapping({"", "/"})
    public ResponseEntity<String> fetchAllEmployeePayrollRecords() {
        return ResponseEntity.ok("Get call to Employee Payroll Service succeeded");
    }

    /**
     * Handles GET requests targeting a specific employee payroll entry by ID.
     *
     * @param employeeId identifier supplied in the request path
     * @return HTTP 200 OK with a confirmation message referencing the ID
     */
    @GetMapping("/get/{id}")
    public ResponseEntity<String> fetchEmployeePayrollById(@PathVariable("id") int employeeId) {
        return ResponseEntity.ok("Get call succeeded for employee ID: " + employeeId);
    }

    /**
     * Handles POST requests to the create payroll endpoint.
     *
     * @return HTTP 201 Created with a confirmation message
     */
    @PostMapping("/create")
    public ResponseEntity<String> registerEmployeePayroll() {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Post call to create employee payroll succeeded");
    }

    /**
     * Handles PUT requests to the update payroll endpoint.
     *
     * @return HTTP 200 OK with a confirmation message
     */
    @PutMapping("/update")
    public ResponseEntity<String> updateEmployeePayroll() {
        return ResponseEntity.ok("Put call to update employee payroll succeeded");
    }

    /**
     * Handles DELETE requests targeting a specific employee payroll entry by ID.
     *
     * @param employeeId identifier supplied in the request path
     * @return HTTP 200 OK with a confirmation message referencing the ID
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteEmployeePayroll(@PathVariable("id") int employeeId) {
        return ResponseEntity.ok("Delete call succeeded for employee ID: " + employeeId);
    }
}
