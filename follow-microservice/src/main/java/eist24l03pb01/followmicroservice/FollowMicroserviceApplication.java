package eist24l03pb01.followmicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
@RequestMapping("/follow")
public class FollowMicroserviceApplication {


    private static final String followMicroserviceURL = "http://localhost:8082/follow";
    HttpHeaders headers = new HttpHeaders();
    private RestTemplate restTemplate;

    @PostMapping("/follow")
    public String follow(@RequestBody User user) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<User> requestEntity = new HttpEntity<>(user, headers);
        ResponseEntity<String> responseEntity = restTemplate.postForEntity(followMicroserviceURL + "/follow", requestEntity, String.class);

        return responseEntity.getBody();
    }

    @DeleteMapping("/unfollow")
    public String unfollow(@RequestBody User user) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<User> requestEntity = new HttpEntity<>(user, headers);
        ResponseEntity<String> responseEntity = restTemplate.exchange(followMicroserviceURL + "/unfollow", HttpMethod.DELETE, requestEntity, String.class);

        return responseEntity.getBody();
    }
    public static void main(String[] args) {
        SpringApplication.run(FollowMicroserviceApplication.class, args);
    }
}


