package ie.atu.userloginah;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@SpringBootApplication
public class UserLoginAhApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserLoginAhApplication.class, args);
    }

}
