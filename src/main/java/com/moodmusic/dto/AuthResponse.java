package com.moodmusic.dto;

import io.swagger.v3.oas.annotations.media.Schema;


@Schema(
    name = "AuthResponse",
    description = "Response returned after a successful registration or login."
)
public class AuthResponse {

    @Schema(
        description = "Status message describing the authentication result.",
        example = "Login Successful"
    )
    private String message;

    @Schema(
        description = "JWT access token used to authenticate future requests. This field is null after registration and populated after login.",
        example = "eyJhbGci0iJIUZI1NiIs..."
    )
    private String token;

    public AuthResponse(String message, String token) {
        this.message = message;
        this.token = token;
    }

    public String getMessage() {
        return message;
    }

    public String getToken() {
        return token;
    }
}
