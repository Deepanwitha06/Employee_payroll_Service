/*
 * File: EmployeePayrollControllerTest.java
 * Description: Standalone MockMvc tests verifying HTTP routing, status codes,
 *              and path-variable handling for EmployeePayrollController (Section 1 UC2).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Verifies the REST endpoint mappings exposed by {@link EmployeePayrollController}.
 */
class EmployeePayrollControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(new EmployeePayrollController()).build();
    }

    @Test
    void fetchAllEmployeePayrollRecords_withoutTrailingSlash_returnsOk() throws Exception {
        mockMvc.perform(get("/employeepayrollservice"))
                .andExpect(status().isOk())
                .andExpect(content().string("Get call to Employee Payroll Service succeeded"));
    }

    @Test
    void fetchAllEmployeePayrollRecords_withTrailingSlash_returnsOk() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(content().string("Get call to Employee Payroll Service succeeded"));
    }

    @Test
    void fetchEmployeePayrollById_returnsOkWithEmployeeId() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/7"))
                .andExpect(status().isOk())
                .andExpect(content().string("Get call succeeded for employee ID: 7"));
    }

    @Test
    void registerEmployeePayroll_returnsCreated() throws Exception {
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(content().string("Post call to create employee payroll succeeded"));
    }

    @Test
    void updateEmployeePayroll_returnsOk() throws Exception {
        mockMvc.perform(put("/employeepayrollservice/update")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("Put call to update employee payroll succeeded"));
    }

    @Test
    void deleteEmployeePayroll_returnsOkWithEmployeeId() throws Exception {
        mockMvc.perform(delete("/employeepayrollservice/delete/7"))
                .andExpect(status().isOk())
                .andExpect(content().string("Delete call succeeded for employee ID: 7"));
    }

    @Test
    void fetchEmployeePayrollById_withNonNumericId_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/invalid"))
                .andExpect(status().isBadRequest());
    }
}
