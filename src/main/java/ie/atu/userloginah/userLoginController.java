package ie.atu.userloginah;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class userLoginController {
    @GetMapping("/details")
    public String details(@RequestParam String username, @RequestParam String password) {
        return "Username: " + username + " Password: " + password;
        }

    @PostMapping("/RegisterUser")


}
