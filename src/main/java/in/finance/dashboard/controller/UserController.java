package in.finance.dashboard.controller;

import in.finance.dashboard.dto.UserDto;
import in.finance.dashboard.entity.User;
import in.finance.dashboard.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public User createUser(@RequestBody UserDto userDto) {

        return userService.createUser(userDto);

    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

}
