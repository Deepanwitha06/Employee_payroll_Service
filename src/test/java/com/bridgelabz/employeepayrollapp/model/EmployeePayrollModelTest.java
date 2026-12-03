/*
 * File: EmployeePayrollModelTest.java
 * Description: Unit tests for EmployeePayrollModel verifying constructors,
 *              getters, and setters.
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Verifies state initialization and mutation behavior of {@link EmployeePayrollModel}.
 */
class EmployeePayrollModelTest {

    @Test
    void defaultConstructor_initializesEmptyFields() {
        EmployeePayrollModel model = new EmployeePayrollModel();

        assertNull(model.getName());
        assertEquals(0.0, model.getSalary());
    }

    @Test
    void parameterizedConstructor_setsNameAndSalary() {
        EmployeePayrollModel model = new EmployeePayrollModel("Lisa", 2000.0);

        assertEquals("Lisa", model.getName());
        assertEquals(2000.0, model.getSalary());
    }

    @Test
    void setters_updateNameAndSalary() {
        EmployeePayrollModel model = new EmployeePayrollModel();
        model.setName("John");
        model.setSalary(3500.75);

        assertEquals("John", model.getName());
        assertEquals(3500.75, model.getSalary());
    }
}
