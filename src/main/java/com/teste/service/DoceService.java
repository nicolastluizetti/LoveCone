package com.teste.service;

import com.teste.DTO.DoceDTO;
import com.teste.mapper.DoceMapper;
import com.teste.model.Doce;
import com.teste.repository.DoceRepository;
import com.teste.exceptions.EntidadeNaoEncontradaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoceService {

    @Autowired
    private DoceRepository doceRepository;

    @Autowired
    private DoceMapper doceMapper;

    public List<DoceDTO> findAll() {
        return doceRepository.findAll().stream()
                .map(doceMapper::toDto)
                .collect(Collectors.toList());
    }

    public DoceDTO findById(Long id) {
        return doceRepository.findById(id)
                .map(doceMapper::toDto)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Doce não encontrado com ID: " + id));
    }

    public DoceDTO save(DoceDTO dto) {
        Doce entity = doceMapper.toEntity(dto);
        Doce saved = doceRepository.save(entity);
        return doceMapper.toDto(saved);
    }

    public DoceDTO update(Long id, DoceDTO dto) {
        Doce existing = doceRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Doce não encontrado com ID: " + id));
        
        Doce updatedDetails = doceMapper.toEntity(dto);
        
        existing.setNome(updatedDetails.getNome());
        existing.setValor1(updatedDetails.getValor1());
        existing.setValor2(updatedDetails.getValor2());
        existing.setImagem(updatedDetails.getImagem());
        existing.setDescricao(updatedDetails.getDescricao());
        existing.setIngredientes(updatedDetails.getIngredientes());
        
        Doce saved = doceRepository.save(existing);
        return doceMapper.toDto(saved);
    }

    public void deleteById(Long id) {
        if (!doceRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Doce não encontrado com ID: " + id);
        }
        doceRepository.deleteById(id);
    }
}
