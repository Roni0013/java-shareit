package ru.practicum.shareit.item;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import ru.practicum.shareit.item.model.Item;

@Repository
public class InMemoryItemStorage implements ItemStorage {
    private final HashMap<Integer, Item> items = new HashMap<>();
    private int nextId = 0;

    @Override
    public Item save(Item item) {
        if (item.getId() == null) {
            item.setId(++nextId);
        }
        items.put(item.getId(), item);
        return item;
    }

    @Override
    public Optional<Item> findById(Integer id) {
        return Optional.ofNullable(items.get(id));
    }

    @Override
    public List<Item> findAllByOwnerId(Integer ownerId) {
        return items.values().stream()
            .filter(item -> item.getOwner().getId().equals(ownerId))
            .toList();
    }

    @Override
    public List<Item> search(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        String needle = text.toLowerCase(Locale.ROOT);
        return items.values().stream()
            .filter(Item::isAvailable)
            .filter(item -> containsIgnoreCase(item.getName(), needle)
                || containsIgnoreCase(item.getDescription(), needle))
            .toList();
    }

    private boolean containsIgnoreCase(String value, String needle) {
        return value.toLowerCase(Locale.ROOT).contains(needle);
    }
}
