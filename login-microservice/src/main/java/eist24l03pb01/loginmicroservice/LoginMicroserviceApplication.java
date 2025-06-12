package eist24l03pb01.loginmicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
@RequestMapping("/login")
public class LoginMicroserviceApplication {

    private static final String loginMicroserviceURL = "http://localhost:8080/login";
    HttpHeaders headers = new HttpHeaders();
    private RestTemplate restTemplate;

    @PostMapping("/performLogin")
    public String performLogin(@RequestBody User user) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<User> requestEntity = new HttpEntity<>(user, headers);
        ResponseEntity<String> responseEntity = restTemplate.postForEntity(loginMicroserviceURL + "/performLogin", requestEntity, String.class);

        return responseEntity.getBody();
    }
    public static void main(String[] args) {
        SpringApplication.run(LoginMicroserviceApplication.class, args);
    }
}
