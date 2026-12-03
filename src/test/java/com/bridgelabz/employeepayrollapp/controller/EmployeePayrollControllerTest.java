/*
 * File: EmployeePayrollControllerTest.java
 * Description: Standalone MockMvc tests verifying all HTTP endpoints, error cases,
 *              and end-to-end in-memory CRUD lifecycle for EmployeePayrollController
 *              (Section 2 UC3).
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

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Verifies REST endpoints and full in-memory CRUD workflows in {@link EmployeePayrollController}.
 */
class EmployeePayrollControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        EmployeePayrollService payrollService = new EmployeePayrollService();
        mockMvc = MockMvcBuilders.standaloneSetup(new EmployeePayrollController(payrollService)).build();
    }

    @Test
    void fetchAllEmployeePayrollRecords_whenEmpty_returnsEmptyJsonArray() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }

    @Test
    void fetchAllEmployeePayrollRecords_withoutTrailingSlash_returnsCreatedEntries() throws Exception {
        String createJson = """
                {
                  "name": "Lisa",
                  "salary": 2000
                }
                """;

        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/employeepayrollservice"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Lisa"))
                .andExpect(jsonPath("$[0].salary").value(2000.0));
    }

    @Test
    void fetchEmployeePayrollById_whenMissing_returnsNotFound() throws Exception {
        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateEmployeePayroll_whenEmpty_returnsNotFound() throws Exception {
        String updateJson = """
                {
                  "name": "Lisa",
                  "salary": 2500
                }
                """;

        mockMvc.perform(put("/employeepayrollservice/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteEmployeePayroll_whenMissing_returnsNotFoundPayload() throws Exception {
        mockMvc.perform(delete("/employeepayrollservice/delete/1"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value(EmployeePayrollService.EMPLOYEE_NOT_FOUND_MESSAGE))
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void endToEndCrudLifecycle_createsReadsUpdatesAndDeletesRecord() throws Exception {
        String createJson = """
                {
                  "name": "Lisa",
                  "salary": 2000
                }
                """;
        String updateJson = """
                {
                  "name": "Lisa",
                  "salary": 2500
                }
                """;

        mockMvc.perform(post("/employeepayrollservice/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(createJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Lisa"))
                .andExpect(jsonPath("$.salary").value(2000.0));

        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name").value("Lisa"))
                .andExpect(jsonPath("$[0].salary").value(2000.0));

        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Lisa"))
                .andExpect(jsonPath("$.salary").value(2000.0));

        mockMvc.perform(put("/employeepayrollservice/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updateJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Lisa"))
                .andExpect(jsonPath("$.salary").value(2500.0));

        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.salary").value(2500.0));

        mockMvc.perform(delete("/employeepayrollservice/delete/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value(EmployeePayrollService.EMPLOYEE_DELETED_MESSAGE))
                .andExpect(jsonPath("$.id").value(1));

        mockMvc.perform(get("/employeepayrollservice/get/1"))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/employeepayrollservice/"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));
    }
}
