package com.example.incident_management.controller;

import com.example.incident_management.dto.UserResponse;
import com.example.incident_management.model.User;
import com.example.incident_management.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return userService.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private UserResponse toResponse(User user) {
        UserResponse r = new UserResponse();
        r.id = user.getId();
        r.email = user.getEmail();
        r.name = user.getName();
        r.role = String.valueOf(user.getRole());
        return r;
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.delete(id);
    }

    @PostMapping("/{id}/promote")
    public UserResponse promote(@PathVariable Long id) {
        User u = userService.promoteToManager(id);
        return toResponse(u);
    }

    @PostMapping("/{id}/demote")
    public UserResponse demote(@PathVariable Long id) {
        User u = userService.demoteToUser(id);
        return toResponse(u);
    }

}
