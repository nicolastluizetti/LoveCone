package com.teste.DTO;

import java.util.List;

import com.teste.model.Ingredientes;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DoceDTO {
	
    private Long id;
    private String nome;
    private Double valor1;
    private Double valor2;
    private String imagem;
    private String descricao;
    private List<Ingredientes> ingredientes;

}
