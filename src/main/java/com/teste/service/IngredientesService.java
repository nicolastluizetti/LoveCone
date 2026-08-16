package com.teste.service;

import com.teste.DTO.IngredientesDTO;
import com.teste.mapper.IngredientesMapper;
import com.teste.model.Ingredientes;
import com.teste.repository.IngredienteRepository;
import com.teste.exceptions.EntidadeNaoEncontradaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IngredientesService {

    @Autowired
    private IngredienteRepository ingredienteRepository;

    @Autowired
    private IngredientesMapper ingredientesMapper;

    public List<IngredientesDTO> findAll() {
        return ingredienteRepository.findAll().stream()
                .map(ingredientesMapper::toDto)
                .collect(Collectors.toList());
    }

    public IngredientesDTO findById(Long id) {
        return ingredienteRepository.findById(id)
                .map(ingredientesMapper::toDto)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Ingrediente não encontrado com ID: " + id));
    }

    public IngredientesDTO save(IngredientesDTO dto) {
        Ingredientes entity = ingredientesMapper.toEntity(dto);
        Ingredientes saved = ingredienteRepository.save(entity);
        return ingredientesMapper.toDto(saved);
    }

    public IngredientesDTO update(Long id, IngredientesDTO dto) {
        Ingredientes existing = ingredienteRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Ingrediente não encontrado com ID: " + id));
        
        existing.setNome(dto.getNome());
        existing.setUnidades(dto.getUnidades());
        
        Ingredientes updated = ingredienteRepository.save(existing);
        return ingredientesMapper.toDto(updated);
    }

    public void deleteById(Long id) {
        if (!ingredienteRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Ingrediente não encontrado com ID: " + id);
        }
        ingredienteRepository.deleteById(id);
    }
}
