package ie.atu.userloginah;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class userLoginController {
    @GetMapping("/details")
    public String details(@RequestParam String username, @RequestParam String password) {
        return "Username: " + username + " Password: " + password;
        }

}
