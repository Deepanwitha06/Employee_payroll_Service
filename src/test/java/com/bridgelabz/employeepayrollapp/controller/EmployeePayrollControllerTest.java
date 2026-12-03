/*
 * File: EmployeePayrollControllerTest.java
 * Description: Standalone MockMvc tests verifying HTTP routing, status codes,
 *              path-variable handling, and DTO JSON serialization/deserialization
 *              for EmployeePayrollController (Section 2 UC1).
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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Verifies the REST endpoint mappings and DTO request/response handling in {@link EmployeePayrollController}.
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
    void registerEmployeePayroll_withDtoPayload_returnsCreatedJson() throws Exception {
        String requestJson = """
                {
                  "name": "Lisa",
                  "salary": 2000
                }
                """;

        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Lisa"))
                .andExpect(jsonPath("$.salary").value(2000.0));
    }

    @Test
    void updateEmployeePayroll_withDtoPayload_returnsOkJson() throws Exception {
        String requestJson = """
                {
                  "name": "Lisa",
                  "salary": 2500
                }
                """;

        mockMvc.perform(put("/employeepayrollservice/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Lisa"))
                .andExpect(jsonPath("$.salary").value(2500.0));
    }

    @Test
    void registerEmployeePayroll_withoutBody_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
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
