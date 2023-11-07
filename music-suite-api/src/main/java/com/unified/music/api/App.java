package com.unified.music.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.unified.music.api", //music suite api
        "com.unified.music.core",
        "com.unified.music.profile",
        "com.unified.music.security",
        "com.unified.api" //to scan component from common-api-lib
})
public class App {
    public static void main(String[] args){
        ApplicationContext ctx = SpringApplication.run(App.class, args);
    }
}
