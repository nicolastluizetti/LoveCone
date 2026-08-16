package com.teste.DTO;

import com.teste.Enum.Entrega;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
	
    private Long id;
    private String nome;
    private String cep;
    private Integer numero;
    private Entrega opcao;
    private Double valorDoces;
    private Double valorEntrega;

}
