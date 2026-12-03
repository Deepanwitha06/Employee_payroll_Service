/*
 * File: EmployeePayrollControllerTest.java
 * Description: Standalone MockMvc tests verifying controller delegation to
 *              EmployeePayrollService, HTTP status codes, and JSON responses
 *              (Section 2 UC2).
 *
 * Author: Deepanwitha
 */

package com.bridgelabz.employeepayrollapp.controller;

import com.bridgelabz.employeepayrollapp.service.EmployeePayrollService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Verifies HTTP endpoints exposed by {@link EmployeePayrollController} backed by {@link EmployeePayrollService}.
 */
class EmployeePayrollControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        EmployeePayrollService payrollService = new EmployeePayrollService();
        mockMvc = MockMvcBuilders.standaloneSetup(new EmployeePayrollController(payrollService)).build();
    }

    @Test
    void fetchAllEmployeePayrollRecords_withoutTrailingSlash_returnsJsonArray() throws Exception {
        mockMvc.perform(get("/employeepayrollservice"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Lisa"))
                .andExpect(jsonPath("$[0].salary").value(2000.0));
    }

    @Test
    void fetchAllEmployeePayrollRecords_withTrailingSlash_returnsJsonArray() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Lisa"))
                .andExpect(jsonPath("$[0].salary").value(2000.0));
    }

    @Test
    void fetchEmployeePayrollById_withValidId_returnsOkJson() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Lisa"))
                .andExpect(jsonPath("$.salary").value(2000.0));
    }

    @Test
    void fetchEmployeePayrollById_withNonPositiveId_returnsNotFound() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/0"))
                .andExpect(status().isNotFound());
    }

    @Test
    void registerEmployeePayroll_returnsCreatedModelJson() throws Exception {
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
    void updateEmployeePayroll_returnsOkModelJson() throws Exception {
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
    void deleteEmployeePayroll_withValidId_returnsOkJson() throws Exception {
        mockMvc.perform(delete("/employeepayrollservice/delete/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(EmployeePayrollService.EMPLOYEE_DELETED_MESSAGE))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void deleteEmployeePayroll_withNonPositiveId_returnsNotFoundJson() throws Exception {
        mockMvc.perform(delete("/employeepayrollservice/delete/0"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value(EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE))
                .andExpect(jsonPath("$.id").value(0));
    }

    @Test
    void fetchEmployeePayrollById_withNonNumericId_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/invalid"))
                .andExpect(status().isBadRequest());
    }
}
