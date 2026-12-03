package com.bridgelabz.employeepayrollapp;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Smoke test verifying that the Spring application context starts cleanly.
 * Excludes JDBC and Hibernate JPA auto-configuration so tests run reliably
 * without requiring an active MySQL instance in the test environment.
 */
@SpringBootTest(properties = {
        "spring.autoconfigure.exclude="
                + "org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration,"
                + "org.springframework.boot.jdbc.autoconfigure.DataSourceTransactionManagerAutoConfiguration,"
                + "org.springframework.boot.hibernate.autoconfigure.HibernateJpaAutoConfiguration"
})
class EmployeePayrollAppApplicationTests {

    @Test
    void contextLoads() {
    }
}
