package com.ems.ems_backend.mapper;

import com.ems.ems_backend.dto.EmployeeDto;
import com.ems.ems_backend.entity.Employee;

import java.util.List;

public class EmployeeMapper {
    public static EmployeeDto mapToEmployeeDto(Employee employee){
        return new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
    }

    public static Employee mapToEmployee(EmployeeDto employeeDto){
        return new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
    }

    // List Converter
    public static List<EmployeeDto> toDtoList(List<Employee> employeeList){
        return employeeList.stream()
                .map(EmployeeMapper:: mapToEmployeeDto)
                .toList();
    }

    public static List<Employee> toEmpList(List<EmployeeDto> employeeDtoList){
        return employeeDtoList.stream()
                .map(EmployeeMapper::mapToEmployee)
                .toList();
    }
}
