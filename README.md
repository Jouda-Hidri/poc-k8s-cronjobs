# POC for Kubernetes CronJobs and SpringBatch

This POC simulates 3 cases:    
1/ Calling a gRPC service from command line.    
2/ Scheduling a SpringBatch job `job1` that calls the gRPC service.    
3/ Scheduling a SpringBatch job `job2` without calling the gRPC service.    

## Local

For local testing, we should make the following changes:    
Change gRPC URL from `k8scronjobs.development.svc.cluster.local:443` to `localhost:9090` on `BatchConfig.java`    
And set server.port to random on application.properties: `server.port=0`    

To be able to trigger the jobs while the gRPC service is up and running, we define an environment variable for the gRPC port.    
The default is 9090 for the gRPC service and we set it to random for the SpringBatch jobs.    

Start gRPC service:
* Using Gradle:
```
export GRPC_SERVER_PORT=9090 # default value
./gradlew bootRun
```
* Using Docker:
```
docker build -t k8scronjobs .
docker run -p 9090:9090 k8scronjobs
```
Send gRPC request
```
grpcurl -plaintext -d '{"text": "Hello from CLI!"}' localhost:9090 mock.grpc.MockService/SaveMessage
```

Trigger SpringBatch jobs
```
export GRPC_SERVER_PORT=0
./gradlew clean build
java -jar build/libs/k8scronjobs-0.0.1.jar job1
java -jar build/libs/k8scronjobs-0.0.1.jar job2
```# poc-k8s-cronjobs
