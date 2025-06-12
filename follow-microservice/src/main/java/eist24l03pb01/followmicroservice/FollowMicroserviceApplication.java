package eist24l03pb01.followmicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class FollowMicroserviceApplication {



    public static void main(String[] args) {
        SpringApplication.run(FollowMicroserviceApplication.class, args);
    }
}


