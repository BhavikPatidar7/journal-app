package journalapp.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import journalapp.entity.User;
import journalapp.reposetory.UserRepositoryImpl;
import journalapp.services.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/email")
@Tag(name="Email Api")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepositoryImpl userRepositoryImpl;

    @GetMapping()
    public ResponseEntity<List<User>> sendMial(){
        try {
            List<User> users = userRepositoryImpl.getUserForSA();
            emailService.sendSimpleEmail("patidarbhavik1007@gmail.com", "test mail", "testing....");
            return new ResponseEntity<>(users, HttpStatus.OK);
        }catch (Exception e){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
