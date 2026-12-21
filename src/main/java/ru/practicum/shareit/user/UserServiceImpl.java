package ru.practicum.shareit.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.shareit.error.ConflictException;
import ru.practicum.shareit.error.NotFoundException;
import ru.practicum.shareit.user.dto.UserDto;
import ru.practicum.shareit.user.dto.UserPatchDto;
import ru.practicum.shareit.user.model.User;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserStorage userStorage;

    @Override
    public UserDto create(UserDto userDto) {
        if (userStorage.findByEmail(userDto.getEmail()).isPresent()) {
            throw new ConflictException("Email уже используется: " + userDto.getEmail());
        }
        User user = User.builder()
            .name(userDto.getName())
            .email(userDto.getEmail())
            .build();
        User saved = userStorage.save(user);
        return UserMapper.toDto(saved);
    }

    @Override
    public UserDto update(Integer id, UserPatchDto patchDto) {
        User currentUser = getUserById(id);
        if (patchDto.getEmail() != null
            && userStorage.findByEmail(patchDto.getEmail()).filter(user -> !user.getId().equals(id)).isPresent()) {
            throw new ConflictException("Email уже используется: " + patchDto.getEmail());
        }
        if (patchDto.getName() != null) {
            currentUser.setName(patchDto.getName());
        }
        if (patchDto.getEmail() != null) {
            currentUser.setEmail(patchDto.getEmail());
        }
        userStorage.save(currentUser);
        return UserMapper.toDto(currentUser);
    }

    @Override
    public UserDto getById(Integer id) {
        return UserMapper.toDto(getUserById(id));
    }

    @Override
    public void delete(Integer id) {
        getUserById(id);
        userStorage.delete(id);
    }

    private User getUserById(Integer id) {
        return userStorage.findById(id).orElseThrow(() -> new NotFoundException("Пользователь не найден: id=" + id));
    }
}
