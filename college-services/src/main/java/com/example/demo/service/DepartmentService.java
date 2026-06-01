package com.example.demo.service;

import com.example.demo.entity.Department;
import java.util.List;
import java.util.Optional;

public interface DepartmentService {

    Department saveDepartment(Department department);

    List<Department> getAllDepartments();

    Optional<Department> getDepartmentById(Long id);

    void deleteDepartment(Long id);
}