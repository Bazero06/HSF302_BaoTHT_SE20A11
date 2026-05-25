package com.bazero.configs;

import com.bazero.aspects.LoggingAspect;
import com.bazero.services.StudentService;
import com.bazero.services.StudentServiceImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class AppConfig {

    @Bean
    public StudentService myService() { return new StudentServiceImpl(); }

    @Bean
    public LoggingAspect loggingAspect() { return new LoggingAspect(); }
}
