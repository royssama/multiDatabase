package com.sample.test.kfc;

import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@EnableEncryptableProperties
@SpringBootApplication(scanBasePackages = "com.sample.test")
public class KfcApplication {

    public static void main(String[] args) {
        SpringApplication.run(KfcApplication.class, args);
    }
}
