package com.project1.pos.util.mappers;

import com.project1.pos.Entity.Item;
import com.project1.pos.dto.request.ItemSaveRequestDTO;
import com.project1.pos.dto.response.ItemGetResponseDTO;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ItemMapper {
    List<ItemGetResponseDTO> entityListToDtoList(List<Item> items);

    List<ItemGetResponseDTO>listDTOToPage(Page<Item> items);

    Item dtoToEntity(ItemSaveRequestDTO itemSaveRequestDTO);
}

