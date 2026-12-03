/*
 * File: EmployeePayrollDTOTest.java
 * Description: Unit tests for EmployeePayrollDTO verifying constructors,
 *              getters, and setters.
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Verifies state initialization and mutation behavior of {@link EmployeePayrollDTO}.
 */
class EmployeePayrollDTOTest {

    @Test
    void defaultConstructor_initializesEmptyFields() {
        EmployeePayrollDTO dto = new EmployeePayrollDTO();

        assertNull(dto.getName());
        assertEquals(0.0, dto.getSalary());
    }

    @Test
    void parameterizedConstructor_setsNameAndSalary() {
        EmployeePayrollDTO dto = new EmployeePayrollDTO("Lisa", 2000.0);

        assertEquals("Lisa", dto.getName());
        assertEquals(2000.0, dto.getSalary());
    }

    @Test
    void setters_updateNameAndSalary() {
        EmployeePayrollDTO dto = new EmployeePayrollDTO();
        dto.setName("Mark");
        dto.setSalary(4500.5);

        assertEquals("Mark", dto.getName());
        assertEquals(4500.5, dto.getSalary());
    }
}
