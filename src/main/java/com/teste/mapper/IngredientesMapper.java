package com.teste.mapper;

import com.teste.DTO.IngredientesDTO;
import com.teste.model.Ingredientes;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IngredientesMapper {

    IngredientesDTO toDto(Ingredientes ingredientes);

    Ingredientes toEntity(IngredientesDTO ingredientesDTO);
}
