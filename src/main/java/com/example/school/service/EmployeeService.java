package com.example.school.service;

import com.example.school.model.Employee;
import com.example.school.model.EmployeeCreateDTO;

import java.io.IOException;

public interface EmployeeService {
    Employee create(EmployeeCreateDTO dto) throws IOException;
}
