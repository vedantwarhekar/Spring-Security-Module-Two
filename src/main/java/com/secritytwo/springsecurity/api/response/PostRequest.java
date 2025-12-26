package com.secritytwo.springsecurity.api.response;

import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String body;
    private int userId;
}
