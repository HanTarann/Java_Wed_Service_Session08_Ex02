package ra.edu.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.request.BookTicketRequest;
import ra.edu.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public ResponseEntity<?> bookTicket(
            @Valid
            @RequestBody
            BookTicketRequest request
    ) {

        return ResponseEntity.ok(
                ticketService.bookTicket(request)
        );
    }

    @PostMapping("/cancel/{ticketId}")
    public ResponseEntity<?> cancelTicket(
            @PathVariable Long ticketId
    ) {

        ticketService.cancelTicket(ticketId);

        return ResponseEntity.ok(
                "Hủy vé thành công"
        );
    }
}