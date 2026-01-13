package com.cinema.domain.service;

import com.cinema.api.dto.PurchaseDTO;
import com.cinema.api.dto.TicketDTO;
import com.cinema.domain.model.Customer;
import com.cinema.domain.model.Movie;
import com.cinema.domain.model.Purchase;
import com.cinema.domain.model.Ticket;
import com.cinema.domain.repository.MovieRepository;
import com.cinema.domain.repository.PurchaseRepository;
import com.cinema.api.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final CustomerService customerService;
    private final MovieRepository movieRepository;
    private final EmailService emailService;

    @Transactional
    public Purchase processPurchase(PurchaseDTO purchaseDTO) {
        Customer customer = customerService.getById(purchaseDTO.getCustomerId());

        Purchase purchase = Purchase.builder()
                .customer(customer)
                .purchaseDate(LocalDateTime.now())
                .paymentStatus("COMPLETED") // Mock payment success
                .tickets(new ArrayList<>())
                .build();

        double totalAmount = 0;

        for (TicketDTO ticketDTO : purchaseDTO.getTickets()) {
            Movie movie = movieRepository.findById(ticketDTO.getMovieId())
                    .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

            Ticket ticket = Ticket.builder()
                    .purchase(purchase)
                    .movie(movie)
                    .quantity(ticketDTO.getQuantity())
                    .build();

            purchase.getTickets().add(ticket);
            totalAmount += ticketDTO.getQuantity() * 10000; // Flat price for mock
        }

        purchase.setTotalAmount(totalAmount);
        Purchase savedPurchase = purchaseRepository.save(purchase);

        emailService.sendConfirmation(savedPurchase);

        return savedPurchase;
    }

    public List<Purchase> getByCustomer(Long customerId) {
        return purchaseRepository.findByCustomerId(customerId);
    }
}
