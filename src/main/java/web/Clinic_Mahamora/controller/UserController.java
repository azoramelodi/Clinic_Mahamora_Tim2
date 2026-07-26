package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.*;

import web.Clinic_Mahamora.entity.UserEntity;
import web.Clinic_Mahamora.service.UserService;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET ALL USER
    @GetMapping("/users")
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    // CREATE USER
    @PostMapping("/users")
    public UserEntity createUser(@RequestBody UserEntity userEntity) {
        return userService.createUser(userEntity);
    }

    // UPDATE USER
    @PutMapping("/users/{id}")
    public UserEntity updateUser(
            @PathVariable Long id,
            @RequestBody UserEntity userEntity) {

        return userService.updateUser(id, userEntity);
    }

    // DELETE USER
    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable Long id) {

        userService.deleteUser(id);

        return "User berhasil dihapus";
    }
}