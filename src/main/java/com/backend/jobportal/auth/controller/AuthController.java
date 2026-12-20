package com.backend.jobportal.auth.controller;

import com.backend.jobportal.dto.LoginRequestDto;
import com.backend.jobportal.dto.LoginResponseDto;
import com.backend.jobportal.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.backend.jobportal.security.util.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController{
    // the entry point spring uses to verify credentials
    private final AuthenticationManager authenticationManager;
    // the handler that turns an authenticated user into a jwt string
    private final JwtUtil jwtUtil;

    @PostMapping(value="login/public", version="0.1")
    public ResponseEntity<LoginResponseDto> apiLogin(@RequestBody LoginRequestDto loginRequestDto){
        try{
// wraps the raw credentials in an authentication token and runs the real check
            var resultAuthentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDto.username(),loginRequestDto.password()));
// generates the jwt from the verified Authentication object
            String jwtToken = jwtUtil.generateJwtToken(resultAuthentication);
// creates an empty DTO placeholder for user details
            var userDto=new UserDto();

            return ResponseEntity.status(HttpStatus.OK).body(new LoginResponseDto(HttpStatus.OK.getReasonPhrase(),userDto,jwtToken));


        }catch(BadCredentialsException ex){
            return buildErrorResponse(HttpStatus.UNAUTHORIZED, "Invalid user or login");
        }catch(AuthenticationException ex){
            return buildErrorResponse(HttpStatus.UNAUTHORIZED, "Authentication failded");
        }catch(Exception ex){
            return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occured");
        }
    }


    private ResponseEntity<LoginResponseDto> buildErrorResponse(HttpStatus status, String message)
    {
        return ResponseEntity.status(status).body(new LoginResponseDto(message,null,null));
    }}