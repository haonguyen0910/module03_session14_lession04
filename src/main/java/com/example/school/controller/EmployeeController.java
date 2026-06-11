package com.example.school.controller;

import com.example.school.model.Employee;
import com.example.school.model.EmployeeCreateDTO;
import com.example.school.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public Employee createEmployee(@ModelAttribute EmployeeCreateDTO dto) throws IOException {
        return employeeService.create(dto);
    }
}
