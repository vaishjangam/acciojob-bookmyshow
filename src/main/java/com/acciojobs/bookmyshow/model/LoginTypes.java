package com.acciojobs.bookmyshow.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginTypes {

    public record Request(@NotBlank @Email @Size() String email,
                          String password){

    }

    public record Response(String accessToken, long expiresInSeconds){

    }
}
