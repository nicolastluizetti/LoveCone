package com.teste.DTO;

import com.teste.Enum.Medidas;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class IngredientesDTO {
	

    private Long id;
    private String nome;
    private Medidas unidades;

}
