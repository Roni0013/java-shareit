package ru.practicum.shareit.item;

import java.util.List;

import ru.practicum.shareit.item.dto.ItemDto;
import ru.practicum.shareit.item.dto.ItemPatchDto;

public interface ItemService {

    ItemDto create(ItemDto itemDto, Integer ownerId);

    ItemDto update(Integer itemId, Integer ownerId, ItemPatchDto patchDto);

    ItemDto getById(Integer itemId);

    List<ItemDto> findAllByOwnerId(Integer ownerId);

    List<ItemDto> search(String text);
}
