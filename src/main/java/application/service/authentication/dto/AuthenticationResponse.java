package application.service.authentication.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthenticationResponse {

    //auth
    private String token;
    private String refreshToken;

    //user common info
    private String username;


}
