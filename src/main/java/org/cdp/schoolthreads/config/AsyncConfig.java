package org.cdp.schoolthreads.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "threadPoolTaskExecutor")
    public Executor threadPoolTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5); // Hilos siempre activos
        executor.setMaxPoolSize(10); // Máximo de hilos permitidos
        executor.setQueueCapacity(20); // Tareas en cola si todos los hilos están ocupados
        executor.setThreadNamePrefix("Grade-processor-"); // Prefijo para los nombres de los hilos
        executor.initialize();
        return executor;
    }
}
