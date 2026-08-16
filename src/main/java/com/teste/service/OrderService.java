package com.teste.service;

import com.teste.DTO.OrderDTO;
import com.teste.mapper.OrderMapper;
import com.teste.model.Order;
import com.teste.repository.OrderRepository;
import com.teste.exceptions.EntidadeNaoEncontradaException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderMapper orderMapper;

    public List<OrderDTO> findAll() {
        return orderRepository.findAll().stream()
                .map(orderMapper::toDto)
                .collect(Collectors.toList());
    }

    public OrderDTO findById(Long id) {
        return orderRepository.findById(id)
                .map(orderMapper::toDto)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Pedido não encontrado com ID: " + id));
    }

    public OrderDTO save(OrderDTO dto) {
        Order entity = orderMapper.toEntity(dto);
        Order saved = orderRepository.save(entity);
        return orderMapper.toDto(saved);
    }

    public OrderDTO update(Long id, OrderDTO dto) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Pedido não encontrado com ID: " + id));
        
        existing.setNome(dto.getNome());
        existing.setCep(dto.getCep());
        existing.setNumero(dto.getNumero());
        existing.setOpcao(dto.getOpcao());
        existing.setValorDoces(dto.getValorDoces());
        existing.setValorEntrega(dto.getValorEntrega());
        
        Order saved = orderRepository.save(existing);
        return orderMapper.toDto(saved);
    }

    public void deleteById(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Pedido não encontrado com ID: " + id);
        }
        orderRepository.deleteById(id);
    }
}
