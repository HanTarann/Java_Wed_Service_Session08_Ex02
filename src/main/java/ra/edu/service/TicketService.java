package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.BookTicketRequest;
import ra.edu.model.dto.response.TicketResponse;
import ra.edu.model.entity.Flight;
import ra.edu.model.entity.Ticket;
import ra.edu.repository.FlightRepository;
import ra.edu.repository.TicketRepository;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final FlightRepository flightRepository;

    private final TicketRepository ticketRepository;

    public TicketResponse bookTicket(
            BookTicketRequest request
    ) {

        Flight flight = flightRepository
                .findByFlightNumber(
                        request.getFlightNumber()
                )
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy chuyến bay"
                        ));

        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("Hết vé");
        }

        flight.setAvailableSeats(
                flight.getAvailableSeats() - 1
        );

        flightRepository.save(flight);

        Ticket ticket = Ticket.builder()
                .passengerName(
                        request.getPassengerName()
                )
                .flightId(flight.getId())
                .status("BOOKED")
                .build();

        Ticket savedTicket =
                ticketRepository.save(ticket);

        return TicketResponse.builder()
                .id(savedTicket.getId())
                .passengerName(
                        savedTicket.getPassengerName()
                )
                .status(savedTicket.getStatus())
                .build();
    }

    public void cancelTicket(Long ticketId) {

        Ticket ticket = ticketRepository
                .findById(ticketId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy vé"
                        ));

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);
    }
}