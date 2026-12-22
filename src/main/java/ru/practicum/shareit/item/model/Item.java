package ru.practicum.shareit.item.model;

import lombok.*;
import ru.practicum.shareit.user.model.User;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class Item {
    private Integer id;
    private String name;
    private String description;
    private boolean available;
    private User owner;
}
