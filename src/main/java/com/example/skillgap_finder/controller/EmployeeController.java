package com.example.skillgap_finder.controller;

import com.example.skillgap_finder.dto.LoginDto;
import com.example.skillgap_finder.dto.UserDto;
import com.example.skillgap_finder.model.Employee;
import com.example.skillgap_finder.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping("/register")
    public ResponseEntity<Employee> registerUser(@RequestBody UserDto userDto) {
        Employee savedEmployee = employeeService.registerUser(userDto);
        return ResponseEntity.ok(savedEmployee);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginDto loginDto) {
        String token = employeeService.loginUser(loginDto);
        return ResponseEntity.ok(Map.of("token", token));
    }


    @GetMapping("/all")
    public ResponseEntity<List<Employee>> getAllUsers() {
        return ResponseEntity.ok(employeeService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getUserById(@PathVariable Long id) {
        Employee employee = employeeService.getUserById(id);
        if (employee != null) {
            return ResponseEntity.ok(employee);
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateUser(@PathVariable Long id, @RequestBody Employee updatedEmployee) {
        Employee employee = employeeService.updateUser(id, updatedEmployee);
        if (employee != null) {
            return ResponseEntity.ok(employee);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        if (employeeService.deleteUser(id)) {
            return ResponseEntity.ok("User deleted successfully!");
        }
        return ResponseEntity.badRequest().body("User not found");
    }
}
