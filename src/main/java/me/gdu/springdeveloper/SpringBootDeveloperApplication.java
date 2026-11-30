package me.gdu.springdeveloper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class SpringBootDeveloperApplication {
    public static void main(String[] args){
        // 스프링 부트 실행.
        SpringApplication.run(SpringBootDeveloperApplication.class,args);
    }
}
