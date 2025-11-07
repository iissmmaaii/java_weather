package org.ds.grpc.client;

import org.ds.StudentRequest;
import org.ds.StudentResponse;
import org.ds.StudentServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class gClient {
    static Logger logger = LoggerFactory.getLogger(gClient.class);
    public static void main(String[] args) {
        ManagedChannel managedChannel= ManagedChannelBuilder.forAddress("localhost",6565).usePlaintext().build();
//        ManagedChannel managedChannel= ManagedChannelBuilder.forAddress("172.29.3.101",50051).usePlaintext().build();

        StudentServiceGrpc.StudentServiceBlockingStub studentServiceBlockingStub = StudentServiceGrpc.newBlockingStub(managedChannel);

        StudentResponse studentResponse= studentServiceBlockingStub.getStudent(StudentRequest.newBuilder().setId(2).build());
        var name=studentResponse.getName();
        logger.info("resp {}", name);

    }
}
