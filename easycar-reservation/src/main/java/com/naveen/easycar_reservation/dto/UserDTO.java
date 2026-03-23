package com.naveen.easycar_reservation.dto;

import com.naveen.easycar_reservation.enums.RoleName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserDTO {
    @NotBlank
    @Email
    private String email;

    @NotNull
    private RoleName role;

    private String fullName;
    private String phone;
    private String documentId;
}
