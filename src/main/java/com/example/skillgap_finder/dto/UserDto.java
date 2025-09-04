package com.example.skillgap_finder.dto;

import com.example.skillgap_finder.enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private String email;
    private String fullName;
    private Roles role;
    private String password;
}
