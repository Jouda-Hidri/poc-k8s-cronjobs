package io.token.k8scronjobs.jobs;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import mock.grpc.Message;
import mock.grpc.Message.SaveRequest;
import mock.grpc.Message.SaveResponse;
import mock.grpc.MockServiceGrpc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    private static final Logger log = LoggerFactory.getLogger(BatchConfig.class);

    ManagedChannel channel = ManagedChannelBuilder.forTarget("k8scronjobs.development.svc.cluster.local:443") //localhost:9090
            .usePlaintext()
            .build();
    MockServiceGrpc.MockServiceBlockingStub blockingStub = MockServiceGrpc.newBlockingStub(channel);

    @Bean
    public Job job1(JobRepository jobRepository, Step step1) {
        return new JobBuilder("job1", jobRepository)
                .start(step1)
                .build();
    }

    @Bean
    public Job job2(JobRepository jobRepository, Step step2) {
        return new JobBuilder("job2", jobRepository)
                .start(step2)
                .build();
    }

    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("step1", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    log.info("Send request to MockService");
                    SaveResponse response = blockingStub.saveMessage(SaveRequest
                            .newBuilder()
                            .setText("Hello from SpringBatch")
                            .build());
                    log.info("Response - {}", response.getId());
                    return RepeatStatus.FINISHED;
                }, transactionManager).build();
    }

    @Bean
    public Step step2(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("step2", jobRepository)
                .tasklet((contribution, chunkContext) -> {
                    log.info("run Step2");
                    return RepeatStatus.FINISHED;
                }, transactionManager).build();
    }

}
