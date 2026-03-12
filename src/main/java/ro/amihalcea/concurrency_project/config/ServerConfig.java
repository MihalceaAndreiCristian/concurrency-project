package ro.amihalcea.concurrency_project.config;

import org.springframework.context.annotation.Bean;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ServerConfig {

    @Bean
    public ThreadPoolExecutor orderExecutor() {
        return new ThreadPoolExecutor(
                4,                 // core
                8,                 // max
                60, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(100),
                new ThreadPoolExecutor.AbortPolicy()
        );
    }
}
