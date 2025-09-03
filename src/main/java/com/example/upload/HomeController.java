package com.example.upload;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/")
    public ResponseEntity<?> home(HttpServletRequest request) {
        return new ResponseEntity<String>("Upload. ", HttpStatus.OK);
    }
}

