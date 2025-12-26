package com.secritytwo.springsecurity.controller;

import com.secritytwo.springsecurity.api.response.ApiResponse;
import com.secritytwo.springsecurity.api.response.PostResponse;
import com.secritytwo.springsecurity.service.ApiServiceEx;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api-example")
public class ApiController {

    @Autowired
    private ApiServiceEx apiServiceEx;

    @GetMapping
    public ResponseEntity<?> getApi(){
        ApiResponse apiResponse = apiServiceEx.hitGetApi();
        if(apiResponse != null)
        {
            return new ResponseEntity<>( apiResponse, HttpStatus.OK);
        }
        return new ResponseEntity<>("Response fetched unsuccessfully", HttpStatus.NOT_FOUND);
    }

    @PostMapping
    public ResponseEntity<?> postApi(){
        PostResponse apiResponse = apiServiceEx.hitPostApi();
        if(apiResponse != null)
        {
            return new ResponseEntity<>(apiResponse,HttpStatus.OK);
        }
        return new ResponseEntity<>("Response fetched unsuccessfully", HttpStatus.NOT_FOUND);
    }
}
