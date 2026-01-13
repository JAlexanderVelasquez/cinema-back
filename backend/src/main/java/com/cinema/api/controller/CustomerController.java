package com.cinema.api.controller;

import com.cinema.api.dto.CustomerDTO;
import com.cinema.api.mapper.CustomerMapper;
import com.cinema.domain.model.Customer;
import com.cinema.domain.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    private final CustomerMapper customerMapper;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerDTO register(@RequestBody @Valid CustomerDTO customerDTO) {
        Customer customer = customerMapper.toEntity(customerDTO);
        customer.setPassword(customerDTO.getPassword()); // Mapper doesn't map password usually, but here we need it for
                                                         // storage
        return customerMapper.toDTO(customerService.register(customer));
    }

    @GetMapping
    public List<CustomerDTO> getAll() {
        return customerService.getAll().stream()
                .map(customerMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public CustomerDTO getById(@PathVariable Long id) {
        return customerMapper.toDTO(customerService.getById(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void disable(@PathVariable Long id) {
        customerService.disable(id);
    }
}
