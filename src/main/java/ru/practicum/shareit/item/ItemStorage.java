package ru.practicum.shareit.item;

import ru.practicum.shareit.item.model.Item;

import java.util.List;
import java.util.Optional;

public interface ItemStorage {
    Item save(Item item);

    Optional<Item> findById(Integer id);

    List<Item> findAllByOwnerId(Integer ownerId);

    List<Item> search(String text);
}
