package com.shiftly.timesheet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Aplicação principal do serviço de timesheet
 */
@SpringBootApplication
@EnableJpaAuditing
public class TimesheetServiceApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(TimesheetServiceApplication.class, args);
    }
}