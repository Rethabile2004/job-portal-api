package com.eazybytes.backend.controller;

import com.eazybytes.backend.dto.UserDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.util.UniqueId;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
public class UserController {
    private final Map<Long, UserDto> users = new ConcurrentHashMap<>();

    public UserController() {
        users.put(1L, new UserDto("Kim", "kim@hello.com", "female"));
        users.put(1L, new UserDto("gerry", "gerry@hello.com", "male"));
    }

    @PostMapping("/api/users")
    public  UserDto createUser(@RequestBody UserDto userDto) {
        System.out.println("Received: " + userDto);
        users.put(Long.parseLong(String.valueOf(8L)) ,userDto);
        return userDto;
    }

    @GetMapping("/api/user/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id){
        UserDto userDto = users.get(id);
        if(userDto==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userDto);
    }

    @DeleteMapping("/api/user/{id}")
    public ResponseEntity<UserDto> deleteUser(@PathVariable Long id){
        if(users.remove(id)==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/api/users/request-entity")
    public String createUserWithRequestEntity(RequestEntity<UserDto> requestEntity) {

        HttpHeaders headers = requestEntity.getHeaders();
        UserDto body = requestEntity.getBody();

        String location = headers.getFirst("User-Location");
        String query = requestEntity.getUrl().getQuery();
        String path = requestEntity.getUrl().getPath();
        return "User Location=" + location + ", Query=" + query + ", Path=" + path;
    }
}
