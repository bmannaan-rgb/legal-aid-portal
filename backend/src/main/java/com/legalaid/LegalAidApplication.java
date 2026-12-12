package com.legalaid;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Legal Aid & Rights Awareness Portal backend application.
 */
@SpringBootApplication
public class LegalAidApplication {

    private static final Logger log = LoggerFactory.getLogger(LegalAidApplication.class);

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(LegalAidApplication.class);
        if (shouldActivateH2Fallback(args)) {
            log.warn("MySQL was not detected on localhost:3306 and no custom DB_URL/profile was specified. "
                    + "Starting with the embedded 'h2' profile (MySQL compatibility mode).");
            app.setAdditionalProfiles("h2");
        }
        app.run(args);
    }

    private static boolean shouldActivateH2Fallback(String[] args) {
        boolean hasProfileArg = args != null && Arrays.stream(args)
                .anyMatch(arg -> arg != null && arg.contains("spring.profiles.active"));
        if (hasProfileArg) {
            return false;
        }
        String sysProfile = System.getProperty("spring.profiles.active");
        String envProfile = System.getenv("SPRING_PROFILES_ACTIVE");
        String customDbUrl = System.getenv("DB_URL");
        if ((sysProfile != null && !sysProfile.isBlank())
                || (envProfile != null && !envProfile.isBlank())
                || (customDbUrl != null && !customDbUrl.isBlank())) {
            return false;
        }
        return !isLocalMySqlReachable();
    }

    private static boolean isLocalMySqlReachable() {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("127.0.0.1", 3306), 300);
            return true;
        } catch (IOException ex) {
            return false;
        }
    }
}
