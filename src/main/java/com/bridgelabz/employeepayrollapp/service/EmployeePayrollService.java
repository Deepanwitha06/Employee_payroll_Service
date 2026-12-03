/*
 * File: EmployeePayrollService.java
 * Description: Service layer encapsulating employee payroll business operations,
 *              DTO-to-Model conversion, and standardized response constants
 *              (Section 2 UC2, prior to in-memory list persistence).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollModel;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Provides business operations for managing employee payroll data.
 */
@Service
public class EmployeePayrollService {

    public static final String MESSAGE_KEY = "message";
    public static final String ID_KEY = "id";
    public static final String EMPLOYEE_NOT_FOUND_MESSAGE = "Employee not found";
    public static final String EMPLOYEE_DELETED_MESSAGE = "Employee deleted successfully";

    private static final String DEFAULT_EMPLOYEE_NAME = "Lisa";
    private static final double DEFAULT_EMPLOYEE_SALARY = 2000.0;

    /**
     * Returns all employee payroll records handled by the service layer.
     *
     * @return list of employee payroll models
     */
    public List<EmployeePayrollModel> fetchAllPayrollRecords() {
        return List.of(new EmployeePayrollModel(DEFAULT_EMPLOYEE_NAME, DEFAULT_EMPLOYEE_SALARY));
    }

    /**
     * Looks up a payroll record by its 1-based employee identifier.
     *
     * @param employeeId 1-based employee identifier
     * @return matching payroll model, or {@code null} when the ID is non-positive
     */
    public EmployeePayrollModel findPayrollRecordById(int employeeId) {
        if (employeeId <= 0) {
            return null;
        }
        return new EmployeePayrollModel(DEFAULT_EMPLOYEE_NAME, DEFAULT_EMPLOYEE_SALARY);
    }

    /**
     * Converts an incoming payroll DTO into a domain model.
     *
     * @param payrollRequest incoming employee payroll payload
     * @return mapped payroll model
     */
    public EmployeePayrollModel createPayrollRecord(EmployeePayrollDTO payrollRequest) {
        return mapRequestToModel(payrollRequest);
    }

    /**
     * Converts an incoming update DTO into a domain model.
     *
     * @param payrollRequest incoming updated employee payroll payload
     * @return mapped payroll model, or {@code null} if {@code payrollRequest} is null
     */
    public EmployeePayrollModel updatePrimaryPayrollRecord(EmployeePayrollDTO payrollRequest) {
        if (payrollRequest == null) {
            return null;
        }
        return mapRequestToModel(payrollRequest);
    }

    /**
     * Produces a deletion status payload for the supplied employee ID.
     *
     * @param employeeId 1-based employee identifier
     * @return response map containing status message and employee ID
     */
    public Map<String, Object> removePayrollRecordById(int employeeId) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put(
                MESSAGE_KEY,
                employeeId > 0 ? EMPLOYEE_DELETED_MESSAGE : EMPLOYEE_NOT_FOUND_MESSAGE
        );
        response.put(ID_KEY, employeeId);
        return response;
    }

    private EmployeePayrollModel mapRequestToModel(EmployeePayrollDTO payrollRequest) {
        return new EmployeePayrollModel(payrollRequest.getName(), payrollRequest.getSalary());
    }
}
