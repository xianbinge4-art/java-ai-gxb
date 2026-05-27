package com.gxb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@ServletComponentScan//扫描过滤器
@SpringBootApplication
public class TliasWebMangementApplication {

    public static void main(String[] args) {
        SpringApplication.run(TliasWebMangementApplication.class, args);
    }

}
