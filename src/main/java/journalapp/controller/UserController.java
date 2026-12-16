package journalapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import journalapp.dto.UserDto;
import journalapp.entity.User;
import journalapp.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/user")
@Tag(name= "User Api")
public class UserController {
    @Autowired
    public UserService userService;


    @PutMapping("update")
    @Operation(summary = "Update your profile")
    public ResponseEntity<User> updateUser(@RequestBody UserDto userData) {
        User user = new User();
        user.setUserName(userData.getUserName());
        user.setPassword(userData.getPassword());
        user.setEmail(userData.getEmail());
        user.setSentimentAnalysis(userData.isSentimentAnalysis());
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return userService.updateUser(user, authentication.getName());
    }

    @DeleteMapping("delete")
    @Operation(summary = "Delete Your Profile")
    public  ResponseEntity<?> deleteUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return userService.deleteUser(authentication.getName());
    }

    @GetMapping("/profile")
    @Operation(summary = "Get Profile Info")
    public ResponseEntity<User> getProfile(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return userService.getProfile(authentication.getName());
    }
}
