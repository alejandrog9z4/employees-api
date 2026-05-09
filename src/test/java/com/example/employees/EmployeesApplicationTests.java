package com.example.employees;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class EmployeesApplicationTests {

    @Test
    void applicationClassShouldBeLoadable() {
        EmployeesApplication application = new EmployeesApplication();
        assertNotNull(application);
    }

}
