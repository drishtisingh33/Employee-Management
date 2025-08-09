package main.java.com.example.employeemanagemet.service;


import main.java.com.example.employeemanagemet.dto.UserDto;

public interface UserService {
    void registerUser(UserDto userDto);
    boolean authenticate(String username, String password);
    String getUserRole(String username);
}