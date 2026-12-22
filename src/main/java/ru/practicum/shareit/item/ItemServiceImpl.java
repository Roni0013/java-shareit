package ru.practicum.shareit.item;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.practicum.shareit.error.NotFoundException;
import ru.practicum.shareit.item.dto.ItemDto;
import ru.practicum.shareit.item.dto.ItemPatchDto;
import ru.practicum.shareit.item.model.Item;
import ru.practicum.shareit.user.UserStorage;
import ru.practicum.shareit.user.model.User;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {
    private final ItemStorage itemStorage;
    private final UserStorage userStorage;

    @Override
    public ItemDto create(ItemDto itemDto, Integer ownerId) {
        User owner = getUserById(ownerId);
        Item item = ItemMapper.toModel(itemDto, owner);
        return ItemMapper.toDto(itemStorage.save(item));
    }

    @Override
    public ItemDto update(Integer itemId, Integer ownerId, ItemPatchDto patchDto) {
        Item existsItem = getItemById(itemId);
        if (!existsItem.getOwner().getId().equals(ownerId)) {
            throw new NotFoundException("Вещь не найдена: id=" + itemId);
        }
        if (patchDto.getName() != null && !patchDto.getName().isBlank()) {
            existsItem.setName(patchDto.getName());
        }
        if (patchDto.getDescription() != null && !patchDto.getDescription().isBlank()) {
            existsItem.setDescription(patchDto.getDescription());
        }
        if (patchDto.getAvailable() != null) {
            existsItem.setAvailable(patchDto.getAvailable());
        }
        itemStorage.save(existsItem);
        return ItemMapper.toDto(existsItem);
    }

    @Override
    public ItemDto getById(Integer itemId) {
        return ItemMapper.toDto(getItemById(itemId));
    }

    @Override
    public List<ItemDto> findAllByOwnerId(Integer ownerId) {
        getUserById(ownerId);
        return itemStorage.findAllByOwnerId(ownerId).stream().map(ItemMapper::toDto).toList();
    }

    @Override
    public List<ItemDto> search(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }
        return itemStorage.search(text.trim()).stream().map(ItemMapper::toDto).toList();
    }

    private Item getItemById(Integer itemId) {
        return itemStorage.findById(itemId).orElseThrow(() -> new NotFoundException("Вещь не найдена: id=" + itemId));
    }

    private User getUserById(Integer ownerId) {
        return userStorage.findById(ownerId)
            .orElseThrow(() -> new NotFoundException("Пользователь не найден: id=" + ownerId));
    }
}
