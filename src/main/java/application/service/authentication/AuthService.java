package application.service.authentication;

import application.service.authentication.dto.AuthenticationRequest;
import application.service.authentication.dto.AuthenticationResponse;
import application.user.UserEntity;

import java.util.Map;

public interface AuthService {
    AuthenticationResponse signIn(AuthenticationRequest authenticationRequest);

    UserEntity signUp(AuthenticationRequest authenticationRequest);

    void signOut(String token);


}
