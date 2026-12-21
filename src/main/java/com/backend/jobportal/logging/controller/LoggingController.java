package com.backend.jobportal.logging.controller;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/logging")
@Slf4j
public class LoggingController {
    @GetMapping(value = "/public",version = "1")
    public String testLoggin(){
        log.error("Logging with error");
        log.info("Logging with info");
        log.trace("Logging with trace");
        log.warn("Logging with warn");
        return "logging tested successfully";
    }
}
