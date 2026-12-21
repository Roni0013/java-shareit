package ru.practicum.shareit.user;

import ru.practicum.shareit.user.dto.UserDto;
import ru.practicum.shareit.user.dto.UserPatchDto;

public interface UserService {
    UserDto create(UserDto userDto);

    UserDto update(Integer id, UserPatchDto patchDto);

    UserDto getById(Integer id);

    void delete(Integer id);
}
