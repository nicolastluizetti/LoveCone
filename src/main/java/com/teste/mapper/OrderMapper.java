package com.teste.mapper;

import com.teste.DTO.OrderDTO;
import com.teste.model.Order;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDTO toDto(Order order);

    Order toEntity(OrderDTO orderDTO);
}
