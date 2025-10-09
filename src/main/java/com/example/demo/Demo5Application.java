package com.example.demo;

import org.apache.coyote.Response;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@SpringBootApplication
@Controller
@RequestMapping("/model")
public class Demo5Application {

    public static void main(String[] args) {
        SpringApplication.run(Demo5Application.class, args);
    }

    @PostMapping("/violation")
    public ResponseEntity<?> base(@RequestBody Map<String,Object> json){
        System.out.println(json);
        json.put("Response","This is coming from backend that the request is recived");
        return ResponseEntity.ok(json);
    }
}
