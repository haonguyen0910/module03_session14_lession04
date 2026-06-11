package com.example.school.service.impl;

import com.example.school.model.Employee;
import com.example.school.model.EmployeeCreateDTO;
import com.example.school.repository.EmployeeRepository;
import com.example.school.service.CloudinaryService;
import com.example.school.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final CloudinaryService cloudinaryService;

    @Override
    public Employee create(EmployeeCreateDTO dto) throws IOException {

        String avatarUrl = cloudinaryService.upload(dto.getAvatarFile());

        Employee employee = new Employee();

        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());
        employee.setAvatarUrl(avatarUrl);

        return employeeRepository.save(employee);
    }
}
