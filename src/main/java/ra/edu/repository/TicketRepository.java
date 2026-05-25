package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
}