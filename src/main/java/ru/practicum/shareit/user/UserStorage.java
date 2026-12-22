package ru.practicum.shareit.user;

import java.util.Optional;
import ru.practicum.shareit.user.model.User;

public interface UserStorage {
    User save(User user);

    Optional<User> findById(Integer id);

    Optional<User> findByEmail(String email);

    void delete(Integer id);
}
