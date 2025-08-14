package org.example.stringdemo;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@Slf4j
@SpringBootApplication
public class StringDemoApplication {

    public static void main(String[] args) {
        log.info("🎯 Демонстрація String операцій");
        SpringApplication.run(StringDemoApplication.class, args);
    }
}
