package kamran;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Owner: Kamran (Main Application Setup)
 *
 * Purpose: The main entry point of Costway.
 * scanBasePackages tells Spring Boot to scan both "kamran" and "deniz" folders.
 */
@SpringBootApplication(scanBasePackages = {"kamran", "deniz"})
public class AiTourismApplication {

    public static void main(String[] args) {
        // Launches the Spring Boot application
        SpringApplication.run(AiTourismApplication.class, args);
    }
}
