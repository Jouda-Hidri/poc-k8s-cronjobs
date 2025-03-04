package io.token.k8scronjobs.service;

import io.grpc.stub.StreamObserver;
import mock.grpc.Message.SaveRequest;
import mock.grpc.Message.SaveResponse;
import mock.grpc.MockServiceGrpc.MockServiceImplBase;

import java.util.ArrayList;

import net.devh.boot.grpc.server.service.GrpcService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@GrpcService
public class MockService extends MockServiceImplBase {

    private static final Logger log = LoggerFactory.getLogger(MockService.class);
    ArrayList<String> list = new ArrayList<>();

    @Override
    public void saveMessage(SaveRequest request, StreamObserver<SaveResponse> response) {
        log.info("Save message: {} ", request.getText());
        if (list.size() > 10) {
            list.clear();
        }
        list.add(request.getText());
        response.onNext(
                SaveResponse
                        .newBuilder()
                        .setId(Integer.toString(list.size() - 1))
                        .build()
        );
        response.onCompleted();

    }

}
