package com.eazybytes.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs") // prefix for every method below it
public class JobController {
    @GetMapping("/{jobId}")
    public String getJob(@PathVariable Long jobId) {
        return "Job " + jobId;
    }

    @RequestMapping(value = "/ping", method = {RequestMethod.GET, RequestMethod.POST})
    public String ping() {
        return "pong";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return "Searching for keyword: " + keyword + " in " + location + ", limit: " + limit;
    }
}
