package com.example.employees.repository;

import com.example.employees.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findByActiveTrue();

    Optional<Employee> findByIdAndActiveTrue(Integer id);

    @Query(value="""
        SELECT *
        FROM employee e
        WHERE LOWER(
            CONCAT(
                COALESCE(e.first_name, ''),
                COALESCE(e.middle_name, ''),
                COALESCE(e.last_name, ''),
                COALESCE(e.second_last_name, '')
            )
        ) LIKE LOWER(:name)
        AND e.active = 1
        """, nativeQuery = true)
    List<Employee> findByFullNameContainingIgnoreCase(@Param("name") String name);

}
