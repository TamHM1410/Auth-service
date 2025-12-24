package application.proto.authentication;

import application.service.authentication.AuthenticationServiceImp;
import application.service.authentication.dto.AuthenticationRequest;
import application.service.authentication.dto.AuthenticationResponse;
import authentication.proto.AuthenticationRequestSimple;
import authentication.proto.AuthenticationResponseSimple;
import authentication.proto.AuthenticationSimpleGrpc;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
@AllArgsConstructor
public class AuthenticationProtoService extends AuthenticationSimpleGrpc.AuthenticationSimpleImplBase {
    private final AuthenticationServiceImp authService;
    @Override
    public void signIn(AuthenticationRequestSimple request,
                       StreamObserver<AuthenticationResponseSimple> responseObserver) {

        AuthenticationRequest dto =new AuthenticationRequest();
        dto.setUsername(request.getUsername());
        dto.setPassword(request.getPassword());
        AuthenticationResponse response = authService.signIn(dto); // blocking

        AuthenticationResponseSimple resToClient= AuthenticationResponseSimple.newBuilder()
                .setEmail(response.getUsername())
                .setToken(response.getToken())
                .setUsername(response.getUsername())
                .build();

        responseObserver.onNext(resToClient);
        responseObserver.onCompleted();
    }


}
