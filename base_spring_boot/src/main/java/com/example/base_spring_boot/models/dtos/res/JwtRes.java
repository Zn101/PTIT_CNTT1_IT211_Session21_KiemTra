package com.example.base_spring_boot.models.dtos.res;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Getter
import lombok.Setter
import java.util.List;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Getter
@Setter
public class JwtRes {
    private String accessToken;
    @Builder.Default
    private final String type = "Bearer";
    private Set<String> roles;

    private String refreshToken;
}