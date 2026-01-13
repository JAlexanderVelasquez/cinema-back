package com.cinema.api.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PurchaseDTO {
    private Long id;
    private Long customerId;
    private LocalDateTime purchaseDate;
    private Double totalAmount;
    private String paymentStatus;
    private List<TicketDTO> tickets;
}
