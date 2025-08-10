package org.example.secretspring;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SecretSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecretSpringApplication.class, args);
    }

}

@RestController
class SecretController {

    // 환경변수로부터 DB_PASSWORD 읽기
    @Value("${db.password}")
    private String dbPassword;

    @GetMapping("/")
    public String getDbPassword() {
        return "Database password is: " + dbPassword;
    }
}
