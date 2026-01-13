package com.cinema.domain.service;

import com.cinema.domain.model.Purchase;
import com.cinema.domain.model.Ticket;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {
    public void sendConfirmation(Purchase purchase) {
        StringBuilder detail = new StringBuilder();
        for (Ticket t : purchase.getTickets()) {
            detail.append("- ").append(t.getMovie().getTitle())
                    .append(" (").append(t.getQuantity()).append(" tickets)\n");
        }

        log.info("Sending confirmation email to: {}", purchase.getCustomer().getEmail());
        log.info("Subject: Ticket Purchase Confirmation");
        log.info("Content:\nDear {},\n\nYour purchase of {} was successful.\nDetails:\n{}\nTotal: ${}\nStatus: {}",
                purchase.getCustomer().getFirstName(),
                purchase.getPurchaseDate(),
                detail.toString(),
                purchase.getTotalAmount(),
                purchase.getPaymentStatus());
    }
}
