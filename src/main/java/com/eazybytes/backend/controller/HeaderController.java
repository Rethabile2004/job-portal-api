package com.eazybytes.backend.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.TreeMap;

@RestController
@RequestMapping("/api/dummy/headers")
public class HeaderController {
    @GetMapping
    public String readRequestHeaders(
            @RequestHeader("User-Agent") String userAgent,
            @RequestHeader(name = "User-Location", required = false, defaultValue = "Durban") String userLocation
    ) {
        return "Received userAgent=" + userAgent + ", userLocation=" + userLocation;
    }

    @GetMapping("/map")
    public String readWithMap(@RequestHeader Map<String, String> requestHeaders) {
        Map<String, String> headers = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        headers.putAll(requestHeaders);
        return "Header count=" + headers.size() + ", userAgent=" + headers.get("user-agent") + ", userLocation=" + headers.get("user-location");
    }

    @GetMapping("/http-headers")
    public String readWithHttpHeaders(
            @RequestHeader HttpHeaders httpHeaders
            ){
        return "UserAgent="+httpHeaders.getFirst("User-Agent")+"\nUserLocation="+httpHeaders.getFirst("User-Location");
    }
}
