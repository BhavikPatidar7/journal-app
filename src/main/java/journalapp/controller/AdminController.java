package journalapp.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import journalapp.dto.UserDto;
import journalapp.entity.User;
import journalapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@Tag(name = "Admin Api")
public class AdminController {

    @Autowired
    private UserService userService;

    @PostMapping("/create-admin")
    public ResponseEntity<User> createAdminUser(@RequestBody UserDto userData){
        User user = new User();
        user.setUserName(userData.getUserName());
        user.setPassword(userData.getPassword());
        return userService.createAdminUser(user);
    }

    @GetMapping("/get-users")
    public ResponseEntity<List<User>> getAllUsers(){
        return userService.getAll();
    }
}
