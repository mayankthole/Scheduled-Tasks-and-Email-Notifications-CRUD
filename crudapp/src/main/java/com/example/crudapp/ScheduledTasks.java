package com.example.crudapp;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ScheduledTasks {

    // Runs every 10 seconds
    @Scheduled(fixedRate = 10000)
    public void logMessage() {
        System.out.println("Cron job running: Hello! Current time = " + java.time.LocalTime.now());
    }

    // Cron expression example: every minute
    @Scheduled(cron = "0 * * * * ?")
    public void cronJobExample() {
        System.out.println("Cron job executed at: " + java.time.LocalTime.now());
    }
}
