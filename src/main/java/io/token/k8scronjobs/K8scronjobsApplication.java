package io.token.k8scronjobs;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class K8scronjobsApplication implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(K8scronjobsApplication.class);

    @Autowired
    private JobLauncher jobLauncher;

    @Autowired
    private Job job1;

    @Autowired
    private Job job2;

    @Override
    public void run(String... args) throws Exception {
        if (args.length == 0) {
            log.warn("No args");
        } else {
            switch (args[0]) {
                case "job1":
                    LocalDateTime currentDate1 = LocalDateTime.now();
                    log.info("run job1 at {}", currentDate1);
                    jobLauncher.run(job1, new JobParameters());
                    System.exit(0);
                    break;

                case "job2":
                    LocalDateTime currentDate2 = LocalDateTime.now();
                    log.info("run job2 at {}", currentDate2);
                    jobLauncher.run(job2, new JobParameters());
                    System.exit(0);
                    break;

                default:
                    log.error("Unknown job {}", args[0]);
                    System.exit(1);
                    break;
            }
        }
    }


    public static void main(String[] args) {
		SpringApplication.run(K8scronjobsApplication.class, args);
	}

}
