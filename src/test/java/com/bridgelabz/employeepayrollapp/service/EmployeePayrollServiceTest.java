/*
 * File: EmployeePayrollServiceTest.java
 * Description: Unit and edge-case tests for EmployeePayrollService verifying
 *              in-memory CRUD operations, 1-based ID resolution, primary record
 *              updates, and invalid ID handling (Section 2 UC3).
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
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifies in-memory payroll CRUD behavior of {@link EmployeePayrollService}.
 */
class EmployeePayrollServiceTest {

    private EmployeePayrollService payrollService;

    @BeforeEach
    void setUp() {
        payrollService = new EmployeePayrollService();
    }

    @Test
    void fetchAllPayrollRecords_initiallyEmpty() {
        List<EmployeePayrollModel> records = payrollService.fetchAllPayrollRecords();

        assertTrue(records.isEmpty());
    }

    @Test
    void createPayrollRecord_appendsRecordsInOrder() {
        EmployeePayrollModel first = payrollService.createPayrollRecord(new EmployeePayrollDTO("Lisa", 2000.0));
        EmployeePayrollModel second = payrollService.createPayrollRecord(new EmployeePayrollDTO("Mark", 3500.0));

        List<EmployeePayrollModel> records = payrollService.fetchAllPayrollRecords();
        assertEquals(2, records.size());
        assertEquals("Lisa", first.getName());
        assertEquals(2000.0, first.getSalary());
        assertEquals("Mark", second.getName());
        assertEquals(3500.0, second.getSalary());
    }

    @Test
    void findPayrollRecordById_usesOneBasedPosition() {
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Lisa", 2000.0));
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Mark", 3500.0));

        EmployeePayrollModel first = payrollService.findPayrollRecordById(1);
        EmployeePayrollModel second = payrollService.findPayrollRecordById(2);

        assertNotNull(first);
        assertEquals("Lisa", first.getName());
        assertNotNull(second);
        assertEquals("Mark", second.getName());
    }

    @Test
    void findPayrollRecordById_withOutOfBoundsOrNonPositiveId_returnsNull() {
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Lisa", 2000.0));

        assertNull(payrollService.findPayrollRecordById(0));
        assertNull(payrollService.findPayrollRecordById(-1));
        assertNull(payrollService.findPayrollRecordById(2));
    }

    @Test
    void updatePrimaryPayrollRecord_whenNonEmpty_updatesFirstRecord() {
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Lisa", 2000.0));
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Mark", 3500.0));

        EmployeePayrollModel updated = payrollService.updatePrimaryPayrollRecord(
                new EmployeePayrollDTO("Lisa", 2500.0));

        assertNotNull(updated);
        assertEquals("Lisa", updated.getName());
        assertEquals(2500.0, updated.getSalary());
        assertEquals(2500.0, payrollService.findPayrollRecordById(1).getSalary());
        assertEquals("Mark", payrollService.findPayrollRecordById(2).getName());
    }

    @Test
    void updatePrimaryPayrollRecord_whenEmpty_returnsNull() {
        EmployeePayrollModel updated = payrollService.updatePrimaryPayrollRecord(
                new EmployeePayrollDTO("Lisa", 2500.0));

        assertNull(updated);
        assertTrue(payrollService.fetchAllPayrollRecords().isEmpty());
    }

    @Test
    void removePayrollRecordById_withValidId_deletesRecordAndReturnsSuccess() {
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Lisa", 2000.0));
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Mark", 3500.0));

        Map<String, Object> response = payrollService.removePayrollRecordById(1);

        assertEquals(EmployeePayrollService.EMPLOYEE_DELETED_MESSAGE,
                response.get(EmployeePayrollService.MESSAGE_KEY));
        assertEquals(1, response.get(EmployeePayrollService.ID_KEY));
        assertEquals(1, payrollService.fetchAllPayrollRecords().size());
        assertEquals("Mark", payrollService.findPayrollRecordById(1).getName());
    }

    @Test
    void removePayrollRecordById_withInvalidId_returnsNotFoundAndPreservesRecords() {
        payrollService.createPayrollRecord(new EmployeePayrollDTO("Lisa", 2000.0));

        Map<String, Object> zeroResponse = payrollService.removePayrollRecordById(0);
        Map<String, Object> outOfBoundsResponse = payrollService.removePayrollRecordById(5);

        assertEquals(EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE,
                zeroResponse.get(EmployeePayrollService.MESSAGE_KEY));
        assertEquals(0, zeroResponse.get(EmployeePayrollService.ID_KEY));
        assertEquals(EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE,
                outOfBoundsResponse.get(EmployeePayrollService.MESSAGE_KEY));
        assertEquals(5, outOfBoundsResponse.get(EmployeePayrollService.ID_KEY));
        assertEquals(1, payrollService.fetchAllPayrollRecords().size());
    }
}
