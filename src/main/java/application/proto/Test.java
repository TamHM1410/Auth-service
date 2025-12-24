package application.proto;

import io.grpc. stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import test.proto.TestSimpleGrpc;
import test.proto.HelloRequest;   // ⭐⭐⭐ THÊM DÒNG NÀY
import test.proto.HelloReply;     //
@GrpcService
public class Test extends TestSimpleGrpc.TestSimpleImplBase {


    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        System.out.println("⭐ Received request from: " + request. getName());

        test.proto.HelloReply reply = test.proto.HelloReply. newBuilder()
                .setMessage("Hello, " + request.getName() + "!")
                .build();

        responseObserver.onNext(reply);
        responseObserver.onCompleted();

        System.out.println("✅ Response sent!");
    }



}