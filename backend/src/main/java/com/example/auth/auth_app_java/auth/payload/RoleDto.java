package com.example.auth.auth_app_java.auth.payload;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleDto {
    @Builder.Default
    private UUID id = UUID.randomUUID();
    private String name;
}
