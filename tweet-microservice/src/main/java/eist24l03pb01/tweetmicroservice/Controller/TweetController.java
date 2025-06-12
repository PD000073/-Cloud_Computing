package eist24l03pb01.tweetmicroservice.Controller;

import eist24l03pb01.tweetmicroservice.Tweet;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping(value = "/tweet")
public class TweetController {
    private String tweetMicroserviceURL = "http://localhost:8081/tweet";
    HttpHeaders headers = new HttpHeaders();
    private RestTemplate restTemplate;

    @PostMapping("/send")
    public String sendTweet(@RequestBody Tweet tweet) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Tweet> requestEntity = new HttpEntity<>(tweet, headers);
        ResponseEntity<String> responseEntity = restTemplate.postForEntity(tweetMicroserviceURL + "/send", requestEntity, String.class);

        return responseEntity.getBody();
    }

    @DeleteMapping("/delete")
    public String deleteTweet(@RequestBody Tweet tweet) {
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Tweet> requestEntity = new HttpEntity<>(tweet, headers);
        ResponseEntity<String> responseEntity = restTemplate.exchange(tweetMicroserviceURL + "/delete", HttpMethod.DELETE, requestEntity, String.class);

        return responseEntity.getBody();
    }
}
