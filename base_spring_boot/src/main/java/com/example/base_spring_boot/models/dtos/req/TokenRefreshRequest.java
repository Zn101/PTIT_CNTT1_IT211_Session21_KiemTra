package com.example.base_spring_boot.models.dtos.res;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter
import lombok.Setter
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TokenRefreshRequest {
    @NotBlank(message = "Refresh token khong duoc de trong")
    private String refreshToken;
}
