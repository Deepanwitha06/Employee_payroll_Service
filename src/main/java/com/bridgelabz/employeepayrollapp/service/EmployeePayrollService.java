/*
 * File: EmployeePayrollService.java
 * Description: Service layer maintaining employee payroll records in an
 *              in-memory List, resolving 1-based IDs, mapping DTO payloads
 *              to domain models, and executing full CRUD operations (Section 2 UC3).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages employee payroll records in memory and provides CRUD operations.
 */
@Service
public class EmployeePayrollService {

    public static final String MESSAGE_KEY = "message";
    public static final String ID_KEY = "id";
    public static final String EMPLOYEE_NOT_FOUND_MESSAGE = "Employee not found";
    public static final String EMPLOYEE_DELETED_MESSAGE = "Employee deleted successfully";

    private final List<EmployeePayrollModel> payrollRecords = new ArrayList<>();

    /**
     * Returns an unmodifiable view of all stored employee payroll records.
     *
     * @return list of stored employee payroll models
     */
    public List<EmployeePayrollModel> fetchAllPayrollRecords() {
        return Collections.unmodifiableList(payrollRecords);
    }

    /**
     * Looks up a payroll record by its 1-based position in memory.
     *
     * @param employeeId 1-based employee identifier
     * @return matching payroll model, or {@code null} when the ID is out of range
     */
    public EmployeePayrollModel findPayrollRecordById(int employeeId) {
        int recordIndex = resolveRecordIndex(employeeId);
        if (recordIndex < 0) {
            return null;
        }
        return payrollRecords.get(recordIndex);
    }

    /**
     * Maps an incoming DTO to a new payroll model and appends it to memory.
     *
     * @param payrollRequest incoming employee payroll payload
     * @return newly created payroll model
     */
    public EmployeePayrollModel createPayrollRecord(EmployeePayrollDTO payrollRequest) {
        EmployeePayrollModel createdRecord = mapRequestToModel(payrollRequest);
        payrollRecords.add(createdRecord);
        return createdRecord;
    }

    /**
     * Updates the primary (first) payroll record when the in-memory store is non-empty.
     *
     * @param payrollRequest incoming updated employee payroll payload
     * @return updated payroll model, or {@code null} when no records exist
     */
    public EmployeePayrollModel updatePrimaryPayrollRecord(EmployeePayrollDTO payrollRequest) {
        if (payrollRequest == null || payrollRecords.isEmpty()) {
            return null;
        }
        EmployeePayrollModel updatedRecord = mapRequestToModel(payrollRequest);
        payrollRecords.set(0, updatedRecord);
        return updatedRecord;
    }

    /**
     * Removes a payroll record by its 1-based identifier and returns a status payload.
     *
     * @param employeeId 1-based employee identifier
     * @return response map containing status message and employee ID
     */
    public Map<String, Object> removePayrollRecordById(int employeeId) {
        Map<String, Object> response = new LinkedHashMap<>();
        int recordIndex = resolveRecordIndex(employeeId);
        if (recordIndex < 0) {
            response.put(MESSAGE_KEY, EMPLOYEE_NOT_FOUND_MESSAGE);
            response.put(ID_KEY, employeeId);
            return response;
        }

        payrollRecords.remove(recordIndex);
        response.put(MESSAGE_KEY, EMPLOYEE_DELETED_MESSAGE);
        response.put(ID_KEY, employeeId);
        return response;
    }

    private int resolveRecordIndex(int employeeId) {
        int zeroBasedIndex = employeeId - 1;
        if (zeroBasedIndex < 0 || zeroBasedIndex >= payrollRecords.size()) {
            return -1;
        }
        return zeroBasedIndex;
    }

    private EmployeePayrollModel mapRequestToModel(EmployeePayrollDTO payrollRequest) {
        return new EmployeePayrollModel(payrollRequest.getName(), payrollRequest.getSalary());
    }
}
