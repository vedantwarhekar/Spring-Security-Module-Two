package com.secritytwo.springsecurity.service;

import com.secritytwo.springsecurity.api.response.ApiResponse;
import com.secritytwo.springsecurity.api.response.PostRequest;
import com.secritytwo.springsecurity.api.response.PostResponse;
import com.secritytwo.springsecurity.cache.AppCache;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Slf4j
public class ApiServiceEx {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    @Autowired
    private RedisService redisService;


    public ApiResponse hitGetApi(){

        ApiResponse apiResponse = redisService.get("response_api",ApiResponse.class);
        if(apiResponse != null)
        {
            return apiResponse;
        }else {
            ResponseEntity<ApiResponse[]> response =
                    restTemplate.exchange(appCache.appCache.get("gen_api")+"/users", HttpMethod.GET,null,ApiResponse[].class);
            ApiResponse[] body = response.getBody();
            if(body != null)
            {
                redisService.set("response_api",body[0],300l);
                return body[0];
            }
            return null;
        }
    }

    public PostResponse hitPostApi(){
        final String  PostAPI =  appCache.appCache.get("gen_api")+"/posts";
        PostRequest postRequest = new PostRequest();
        postRequest.setTitle("foo");
        postRequest.setBody("bar");
        postRequest.setUserId(1);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<PostRequest> requestEntity = new HttpEntity<>(postRequest,headers);

        ResponseEntity<PostResponse> response = restTemplate.exchange(
                PostAPI,
                HttpMethod.POST,
                requestEntity,
                PostResponse.class
        );

        return response.getBody();
    }

}
