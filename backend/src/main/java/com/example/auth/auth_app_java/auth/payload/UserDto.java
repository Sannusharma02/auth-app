package com.example.auth.auth_app_java.auth.payload;

import com.example.auth.auth_app_java.auth.enums.Provider;
import com.example.auth.auth_app_java.auth.entities.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private UUID id;
    private String email;
    private String name;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;
    private String image;
    @Builder.Default private Boolean enable = true;
    @Builder.Default private Instant createdAt = Instant.now();
    @Builder.Default private Instant updatedAt = Instant.now();
    @Builder.Default private Provider provider = Provider.LOCAL;
    @Builder.Default private Set<Role> roles = new HashSet<>();
}
