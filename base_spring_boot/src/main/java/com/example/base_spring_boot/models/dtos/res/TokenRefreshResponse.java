package com.example.base_spring_boot.models.dtos.res;

import lombok.Getter
import lombok.Setter
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TokenRefreshResponse {
    private String accessToken;
    private String refreshToken;
}
