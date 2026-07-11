package com.sfl.myfirstapi.controller;

import com.sfl.myfirstapi.service.APIService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class APIController {
        APIService s = new APIService();
        @GetMapping("/ping")
        public String ping(){
            return s.greet();
        }
    }

