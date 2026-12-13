package com.backend.jobportal.scopes;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

@Component
@Getter
@Setter
@RequestScope
public class RequestScopedBean {
    private String username;
    public RequestScopedBean(){
        System.out.println("Request scope bean created");
    }
}
