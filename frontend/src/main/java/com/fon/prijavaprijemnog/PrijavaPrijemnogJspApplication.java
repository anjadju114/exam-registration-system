package com.fon.prijavaprijemnog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class PrijavaPrijemnogJspApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(PrijavaPrijemnogJspApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(PrijavaPrijemnogJspApplication.class);
    }
}
