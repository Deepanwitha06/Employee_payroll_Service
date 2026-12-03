/*
 * File: EmployeePayrollController.java
 * Description: REST controller exposing employee payroll HTTP endpoints under
 *              /employeepayrollservice and delegating business operations to
 *              EmployeePayrollService via constructor injection (Section 2 UC2).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollModel;
import com.bridgelabz.employeepayrollapp.service.EmployeePayrollService;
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

import java.util.List;
import java.util.Map;

/**
 * Handles incoming HTTP requests for the {@code /employeepayrollservice} API.
 */
@RestController
@RequestMapping("/employeepayrollservice")
public class EmployeePayrollController {

    private final EmployeePayrollService payrollService;

    /**
     * Constructs the controller with its required payroll service dependency.
     *
     * @param payrollService service handling payroll operations
     */
    public EmployeePayrollController(EmployeePayrollService payrollService) {
        this.payrollService = payrollService;
    }

    /**
     * Retrieves all employee payroll records.
     *
     * @return HTTP 200 OK with the list of payroll records
     */
    @GetMapping({"", "/"})
    public ResponseEntity<List<EmployeePayrollModel>> fetchAllEmployeePayrollRecords() {
        return ResponseEntity.ok(payrollService.fetchAllPayrollRecords());
    }

    /**
     * Retrieves an employee payroll record by its 1-based identifier.
     *
     * @param employeeId 1-based employee identifier supplied in the path
     * @return HTTP 200 OK with the matching record, or HTTP 404 Not Found
     */
    @GetMapping("/get/{id}")
    public ResponseEntity<EmployeePayrollModel> fetchEmployeePayrollById(
            @PathVariable("id") int employeeId) {
        EmployeePayrollModel record = payrollService.findPayrollRecordById(employeeId);
        if (record == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(record);
    }

    /**
     * Registers a new employee payroll record from the incoming DTO payload.
     *
     * @param payrollRequest incoming employee payroll request payload
     * @return HTTP 201 Created with the created payroll model
     */
    @PostMapping("/create")
    public ResponseEntity<EmployeePayrollModel> registerEmployeePayroll(
            @RequestBody EmployeePayrollDTO payrollRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(payrollService.createPayrollRecord(payrollRequest));
    }

    /**
     * Updates the primary employee payroll record using the incoming DTO payload.
     *
     * @param payrollRequest incoming updated employee payroll request payload
     * @return HTTP 200 OK with the updated payroll model, or HTTP 404 Not Found
     */
    @PutMapping("/update")
    public ResponseEntity<EmployeePayrollModel> updateEmployeePayroll(
            @RequestBody EmployeePayrollDTO payrollRequest) {
        EmployeePayrollModel updatedRecord = payrollService.updatePrimaryPayrollRecord(payrollRequest);
        if (updatedRecord == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedRecord);
    }

    /**
     * Deletes an employee payroll record by its 1-based identifier.
     *
     * @param employeeId 1-based employee identifier supplied in the path
     * @return HTTP 200 OK on success, or HTTP 404 Not Found when the record does not exist
     */
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployeePayroll(
            @PathVariable("id") int employeeId) {
        Map<String, Object> response = payrollService.removePayrollRecordById(employeeId);
        if (EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE
                .equals(response.get(EmployeePayrollService.MESSAGE_KEY))) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        return ResponseEntity.ok(response);
    }
}
