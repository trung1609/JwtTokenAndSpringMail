package com.api.jwt_token.dto.response;

import com.api.jwt_token.entity.User;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JwtResponse {
    private final String type = "Bearer";
    private String accessToken;
    private String refreshToken;
    private Date expired;

    @JsonIgnoreProperties({"password", "enabled"})
    private User user;
}
