package com.zhanyan.heiaicode;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.zhanyan.heiaicode.mapper")
public class HeiAiCodeApplication {

    public static void main(String[] args) {
        SpringApplication.run(HeiAiCodeApplication.class, args);
    }

}
