package ru.practicum.shareit.item.dto;

import jakarta.validation.constraints.Size;
import lombok.Value;

@Value
public class ItemPatchDto {
    @Size(min = 1)
    String name;

    @Size(min = 1)
    String description;

    Boolean available;
}
