package com.examly.springapp.Controller;

import java.util.HashMap;
import java.util.List;

import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.Entity.UserEntity;
import com.examly.springapp.Service.UserService;
import com.examly.springapp.Security.JwtService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService service;

    @Autowired
    private JwtService jwtService;

    @GetMapping("/all")
    public List<UserEntity> getAllUsers() {
        return service.getAllUsers();
    }

    @PostMapping("/register")
    public UserEntity saveUser(@RequestBody UserEntity user) {
        return service.saveData(user);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        return service.deleteById(id);
    }

    @PutMapping("/update/{id}")
    public String updateUser(@PathVariable Long id, @RequestBody UserEntity user) {
        return service.updateData(id, user);
    }

    @GetMapping("/custom-id/{id}")
    public List<UserEntity> getByIdCustom(@PathVariable Long id) {
        return service.findByIdCustom(id);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("email");
        String password = loginData.get("password");
        UserEntity.Role role = UserEntity.Role.valueOf(loginData.get("role").toUpperCase());

        UserEntity user = service.loginUser(email, password, role);
        if (user != null) {
            String token = jwtService.generateToken(user.getEmail(), user.getRole().name());
            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("email", user.getEmail());
            response.put("id", user.getId());
            response.put("role", user.getRole());
            response.put("firstName", user.getFirstName());
            response.put("lastName", user.getLastName());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials or role!");
        }
    }

}
