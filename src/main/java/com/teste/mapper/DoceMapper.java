package com.teste.mapper;

import com.teste.DTO.DoceDTO;
import com.teste.model.Doce;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {IngredientesMapper.class})
public interface DoceMapper {

    DoceDTO toDto(Doce doce);

    Doce toEntity(DoceDTO doceDTO);
}
