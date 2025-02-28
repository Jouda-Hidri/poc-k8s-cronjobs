# POC for Kubernetes CronJobs and SpringBatch

This POC simulates 3 cases:    
1/ When we call a gRPC service from command line.    
2/ When we trigger a SpringBatch job that sends a message to a gRPC service.    
3/ When we trigger a SpringBatch job without sending any request to a gRPC service.    

To be able to trigger the jobs while the gRPC service is up and running, we define an environment variable for the port.    
We set it for the gRPC service and unset it for the SpringBatch jobs.    

Start gRPC service
```
export GRPC_SERVER_PORT=9090
./gradlew bootRun
```
Send gRPC request
```
grpcurl -plaintext -d '{"text": "Hello, World!"}' localhost:9090 mock.grpc.MockService/SaveMessage
```

Trigger SpringBatch jobs
```
unset GRPC_SERVER_PORT
./gradlew clean build
java -jar build/libs/k8scronjobs-0.0.1-SNAPSHOT.jar job1
java -jar build/libs/k8scronjobs-0.0.1-SNAPSHOT.jar job2
```