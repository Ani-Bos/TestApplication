package com.example.TestApplication.Repository;

import com.example.TestApplication.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    EmployeeEntity findEmployeeById(long id);
    EmployeeEntity findEmployeeByName(String name);
}
