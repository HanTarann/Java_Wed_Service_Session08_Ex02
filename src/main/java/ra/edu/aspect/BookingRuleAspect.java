package ra.edu.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import ra.edu.model.entity.Flight;
import ra.edu.model.entity.Ticket;
import ra.edu.repository.FlightRepository;
import ra.edu.repository.TicketRepository;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class BookingRuleAspect {

    private final TicketRepository ticketRepository;

    private final FlightRepository flightRepository;

    @Before("""
            execution(* ra.edu.service.TicketService.cancelTicket(..))
            && args(ticketId)
            """)
    public void checkCancelRule(Long ticketId) {

        Ticket ticket = ticketRepository
                .findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy vé"
                        ));

        Flight flight = flightRepository
                .findById(ticket.getFlightId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy chuyến bay"
                        ));

        long hours = Duration.between(
                LocalDateTime.now(),
                flight.getDepartureTime()
        ).toHours();

        if (hours < 24) {

            throw new RuntimeException(
                    "Không thể hủy vé trước giờ bay dưới 24h"
            );
        }
    }
}