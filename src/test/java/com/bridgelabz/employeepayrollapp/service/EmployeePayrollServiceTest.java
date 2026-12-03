/*
 * File: EmployeePayrollServiceTest.java
 * Description: Unit tests for EmployeePayrollService verifying DTO-to-Model
 *              mapping and service-layer method contracts (Section 2 UC2).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.service;

import com.bridgelabz.employeepayrollapp.dto.EmployeePayrollDTO;
import com.bridgelabz.employeepayrollapp.model.EmployeePayrollModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Verifies business operations exposed by {@link EmployeePayrollService}.
 */
class EmployeePayrollServiceTest {

    private EmployeePayrollService payrollService;

    @BeforeEach
    void setUp() {
        payrollService = new EmployeePayrollService();
    }

    @Test
    void fetchAllPayrollRecords_returnsDefaultPayrollEntries() {
        List<EmployeePayrollModel> records = payrollService.fetchAllPayrollRecords();

        assertFalse(records.isEmpty());
        assertEquals("Lisa", records.get(0).getName());
        assertEquals(2000.0, records.get(0).getSalary());
    }

    @Test
    void findPayrollRecordById_withPositiveId_returnsPayrollModel() {
        EmployeePayrollModel record = payrollService.findPayrollRecordById(1);

        assertNotNull(record);
        assertEquals("Lisa", record.getName());
        assertEquals(2000.0, record.getSalary());
    }

    @Test
    void findPayrollRecordById_withNonPositiveId_returnsNull() {
        assertNull(payrollService.findPayrollRecordById(0));
        assertNull(payrollService.findPayrollRecordById(-3));
    }

    @Test
    void createPayrollRecord_mapsDtoToModel() {
        EmployeePayrollDTO request = new EmployeePayrollDTO("Mark", 3200.0);

        EmployeePayrollModel created = payrollService.createPayrollRecord(request);

        assertNotNull(created);
        assertEquals("Mark", created.getName());
        assertEquals(3200.0, created.getSalary());
    }

    @Test
    void updatePrimaryPayrollRecord_mapsUpdatedDtoToModel() {
        EmployeePayrollDTO request = new EmployeePayrollDTO("Lisa", 2500.0);

        EmployeePayrollModel updated = payrollService.updatePrimaryPayrollRecord(request);

        assertNotNull(updated);
        assertEquals("Lisa", updated.getName());
        assertEquals(2500.0, updated.getSalary());
    }

    @Test
    void updatePrimaryPayrollRecord_withNullRequest_returnsNull() {
        assertNull(payrollService.updatePrimaryPayrollRecord(null));
    }

    @Test
    void removePayrollRecordById_withPositiveId_returnsDeletedResponse() {
        Map<String, Object> response = payrollService.removePayrollRecordById(1);

        assertEquals(EmployeePayrollService.EMPLOYEE_DELETED_MESSAGE,
                response.get(EmployeePayrollService.MESSAGE_KEY));
        assertEquals(1, response.get(EmployeePayrollService.ID_KEY));
    }

    @Test
    void removePayrollRecordById_withNonPositiveId_returnsNotFoundResponse() {
        Map<String, Object> response = payrollService.removePayrollRecordById(0);

        assertEquals(EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE,
                response.get(EmployeePayrollService.MESSAGE_KEY));
        assertEquals(0, response.get(EmployeePayrollService.ID_KEY));
    }
}
