package com.ems.ems_backend.controller;

import com.ems.ems_backend.dto.EmployeeDto;
import com.ems.ems_backend.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    EmployeeService employeeService;

    // Method to CREATE Employee
    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
        EmployeeDto savedEmployee = employeeService.createEmployee(employeeDto);
        return new ResponseEntity<>(savedEmployee , HttpStatus.CREATED);
    }

    // Method to GET Employee by ID
    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeId){
        EmployeeDto fetchedEmployee = employeeService.getEmployeeById(employeeId);
        return ResponseEntity.ok(fetchedEmployee);
    }

    // Method to GET All Employees
    @GetMapping("/")
    public ResponseEntity<List<EmployeeDto>> getEmployeesList(){
        List<EmployeeDto> employeeDtoList = employeeService.getAllEmployees();
        return ResponseEntity.ok(employeeDtoList);
    }

    // Method to UPDATE Employee with ID
    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(
            @PathVariable("id") Long employeeId ,
            @RequestBody EmployeeDto updatedEmployee){
        EmployeeDto employeeDto = employeeService.updateEmployee(employeeId , updatedEmployee);

        return ResponseEntity.ok(employeeDto);
    }

    // Method to DELETE Employee with ID
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long id){
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok("Employee Deleted Successfully");
    }
}
