package com.cinema.api.mapper;

import com.cinema.api.dto.CustomerDTO;
import com.cinema.domain.model.Customer;
import org.springframework.stereotype.Component;

@Component
public class CustomerMapper {
    public CustomerDTO toDTO(Customer customer) {
        if (customer == null)
            return null;
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setActive(customer.isActive());
        return dto;
    }

    public Customer toEntity(CustomerDTO dto) {
        if (dto == null)
            return null;
        return Customer.builder()
                .id(dto.getId())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .active(dto.isActive())
                .build();
    }
}
