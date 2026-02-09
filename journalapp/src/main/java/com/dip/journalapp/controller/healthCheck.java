package com.dip.journalapp.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class healthCheck {
  @GetMapping("/health-check")
  
   public String healthcheck(){
      return "Ok";   
   }
}
