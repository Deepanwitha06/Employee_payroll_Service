/*
 * File: EmployeePayrollController.java
 * Description: REST controller exposing the HTTP endpoints for the
 *              Employee Payroll Service under /employeepayrollservice.
 *              Integrates EmployeePayrollDTO request payloads for create
 *              and update endpoints (Section 2 UC1).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
     * Handles POST requests to accept an employee payroll DTO payload.
     *
     * @param payrollRequest incoming employee payroll request payload
     * @return HTTP 201 Created with the deserialized payroll payload
     */
    @PostMapping("/create")
    public ResponseEntity<EmployeePayrollDTO> registerEmployeePayroll(
            @RequestBody EmployeePayrollDTO payrollRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(payrollRequest);
    }

    /**
     * Handles PUT requests to accept an updated employee payroll DTO payload.
     *
     * @param payrollRequest incoming updated employee payroll request payload
     * @return HTTP 200 OK with the deserialized payroll payload
     */
    @PutMapping("/update")
    public ResponseEntity<EmployeePayrollDTO> updateEmployeePayroll(
            @RequestBody EmployeePayrollDTO payrollRequest) {
        return ResponseEntity.ok(payrollRequest);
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
