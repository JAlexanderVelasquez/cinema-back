package com.cinema.api.controller;

import com.cinema.api.dto.PurchaseDTO;
import com.cinema.api.mapper.PurchaseMapper;
import com.cinema.domain.model.Purchase;
import com.cinema.domain.service.PurchaseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseController {
    private final PurchaseService purchaseService;
    private final PurchaseMapper purchaseMapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseDTO purchase(@RequestBody @Valid PurchaseDTO purchaseDTO) {
        Purchase purchase = purchaseService.processPurchase(purchaseDTO);
        return purchaseMapper.toDTO(purchase);
    }

    @GetMapping("/customer/{customerId}")
    public List<PurchaseDTO> getByCustomer(@PathVariable Long customerId) {
        return purchaseMapper.toDTOList(purchaseService.getByCustomer(customerId));
    }
}
