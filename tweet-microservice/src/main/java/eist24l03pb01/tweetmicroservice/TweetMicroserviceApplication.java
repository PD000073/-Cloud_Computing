package eist24l03pb01.tweetmicroservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class TweetMicroserviceApplication {

    private static final String tweetMicroserviceURL = "http://localhost:8081/tweet";
    HttpHeaders headers = new HttpHeaders();
    private RestTemplate restTemplate;

    @PostMapping
    public String sendTweet(@RequestBody Tweet tweet) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Tweet> requestEntity = new HttpEntity<>(tweet, headers);
        ResponseEntity<String> responseEntity = restTemplate.postForEntity(tweetMicroserviceURL + "/send", requestEntity, String.class);

        return responseEntity.getBody();
    }

    @DeleteMapping
    public String deleteTweet(@RequestBody Tweet tweet) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Tweet> requestEntity = new HttpEntity<>(tweet, headers);
        ResponseEntity<String> responseEntity = restTemplate.exchange(tweetMicroserviceURL + "/delete", HttpMethod.DELETE, requestEntity, String.class);

        return responseEntity.getBody();
    }
    public static void main(String[] args) {
        SpringApplication.run(TweetMicroserviceApplication.class, args);
    }
}
