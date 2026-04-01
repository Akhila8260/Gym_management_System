package com.gym.dto.auth;

import lombok.Data;
import java.time.LocalDate;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Long subscriptionId;          // just the ID, not the whole object
    private LocalDate subscriptionStart;
    private LocalDate subscriptionEnd;
}