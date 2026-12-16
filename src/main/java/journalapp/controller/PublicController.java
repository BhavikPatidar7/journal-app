package journalapp.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import journalapp.dto.UserDto;
import journalapp.entity.User;

import journalapp.services.UserDetailsServiceImpl;
import journalapp.services.UserService;
import journalapp.utils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("public")
@Slf4j
@Tag(name = "Public Api")
public class PublicController {
    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @GetMapping("/health-check")
    public String checkHealth(){
        log.trace("Trace");
        log.debug("debugging");
        log.info("info log");
        log.warn("warning");
        log.error("error");

        return "OK";
    }

    @PostMapping("/create")
    public ResponseEntity<User> creat(@RequestBody UserDto userData) {
        User user = new User();
        user.setUserName(userData.getUserName());
        user.setPassword(userData.getPassword());
        user.setEmail(userData.getEmail());
        user.setSentimentAnalysis(userData.isSentimentAnalysis());
        return userService.create(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserDto userData){
        User user = new User();
        user.setUserName(userData.getUserName());
        user.setPassword(userData.getPassword());
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUserName(), user.getPassword()));
            UserDetails userDetail = userDetailsService.loadUserByUsername(user.getUserName());
            String jwt = jwtUtil.generateToken(userDetail.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        } catch (Exception e) {
            log.error("Failed to login");
            return new ResponseEntity<>("Failed to generate jwt token: " + e, HttpStatus.BAD_REQUEST);
        }
    }
}
