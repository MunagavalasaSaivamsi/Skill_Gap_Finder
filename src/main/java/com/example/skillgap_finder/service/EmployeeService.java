package com.example.skillgap_finder.service;

import com.example.skillgap_finder.dto.LoginDto;
import com.example.skillgap_finder.dto.UserDto;
import com.example.skillgap_finder.model.Employee;
import com.example.skillgap_finder.repository.EmployeeRepository;
import com.example.skillgap_finder.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public Employee registerUser(UserDto userDto) {
        Employee employee = new Employee();
        employee.setEmail(userDto.getEmail());
        employee.setFullName(userDto.getFullName());
        employee.setRole(userDto.getRole());
        employee.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return employeeRepository.save(employee);
    }

    // Login validation with JWT
    public String loginUser(LoginDto loginDto) {
        Employee employee = employeeRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found with this email"));

        if (passwordEncoder.matches(loginDto.getPassword(), employee.getPassword())) {
            return jwtUtil.generateToken(employee.getEmail());
        } else {
            throw new RuntimeException("Invalid password");
        }
    }


    public List<Employee> getAllUsers() {
        return employeeRepository.findAll();
    }

    public Employee getUserById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public boolean deleteUser(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Employee updateUser(Long id, Employee updatedEmployee) {
        return employeeRepository.findById(id)
                .map(user -> {
                    user.setFullName(updatedEmployee.getFullName());
                    user.setRole(updatedEmployee.getRole());
                    user.setEmail(updatedEmployee.getEmail());
                    user.setPassword(passwordEncoder.encode(updatedEmployee.getPassword()));
                    return employeeRepository.save(user);
                })
                .orElse(null);
    }
}
