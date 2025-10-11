package ie.atu.userloginah;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class userLogin {
    @NotBlank
    @Size(min = 1, max = 20)
    private String username;
    @NotBlank
    @Size(min = 1, max = 20)
    private String password;
}