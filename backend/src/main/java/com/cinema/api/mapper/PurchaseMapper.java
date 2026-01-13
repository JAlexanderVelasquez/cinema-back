package com.cinema.api.mapper;

import com.cinema.api.dto.PurchaseDTO;
import com.cinema.api.dto.TicketDTO;
import com.cinema.domain.model.Purchase;
import com.cinema.domain.model.Ticket;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PurchaseMapper {
    public PurchaseDTO toDTO(Purchase purchase) {
        if (purchase == null)
            return null;
        PurchaseDTO dto = new PurchaseDTO();
        dto.setId(purchase.getId());
        dto.setCustomerId(purchase.getCustomer() != null ? purchase.getCustomer().getId() : null);
        dto.setPurchaseDate(purchase.getPurchaseDate());
        dto.setTotalAmount(purchase.getTotalAmount());
        dto.setPaymentStatus(purchase.getPaymentStatus());
        if (purchase.getTickets() != null) {
            dto.setTickets(purchase.getTickets().stream().map(this::toTicketDTO).collect(Collectors.toList()));
        }
        return dto;
    }

    public TicketDTO toTicketDTO(Ticket ticket) {
        if (ticket == null)
            return null;
        TicketDTO dto = new TicketDTO();
        dto.setId(ticket.getId());
        dto.setMovieId(ticket.getMovie() != null ? ticket.getMovie().getId() : null);
        dto.setMovieTitle(ticket.getMovie() != null ? ticket.getMovie().getTitle() : null);
        dto.setQuantity(ticket.getQuantity());
        return dto;
    }

    public List<PurchaseDTO> toDTOList(List<Purchase> purchases) {
        if (purchases == null)
            return null;
        return purchases.stream().map(this::toDTO).collect(Collectors.toList());
    }
}
