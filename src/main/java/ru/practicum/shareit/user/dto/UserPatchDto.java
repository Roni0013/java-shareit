package ru.practicum.shareit.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Value;

@Value
public class UserPatchDto {
    @Size(min = 1)
    String name;

    @Size(min = 1)
    @Email
    String email;
}
