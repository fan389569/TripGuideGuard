package com.tripguide;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.tripguide.mapper")
public class TripGuideApplication {
    public static void main(String[] args) {
        SpringApplication.run(TripGuideApplication.class, args);
    }
}
