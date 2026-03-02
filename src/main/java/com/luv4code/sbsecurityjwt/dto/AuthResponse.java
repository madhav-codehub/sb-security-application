package com.luv4code.sbsecurityjwt.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AuthResponse {
    private String token;
    private String username;
    private List<String> roles;
}
