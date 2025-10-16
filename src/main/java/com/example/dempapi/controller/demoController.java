package com.example.dempapi.controller;

import com.example.dempapi.dto.ApiResponse;
import com.example.dempapi.service.demoService;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class demoController {
    @Autowired
    private demoService demoService;


    public static void main(String[] args) {}
    @GetMapping("/hello")
    public String hello() {
     return demoService.sayHello();

    }

    @GetMapping("/testresponse")
    public ResponseEntity<ApiResponse> getTest()
    {
        ApiResponse apiResponse=new ApiResponse(
                "Test Application",
                "Success",
                null
        );
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

}
