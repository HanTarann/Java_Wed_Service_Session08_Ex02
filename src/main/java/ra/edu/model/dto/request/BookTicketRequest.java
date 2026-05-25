package ra.edu.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookTicketRequest {

    @NotBlank(message = "Flight number không được để trống")
    private String flightNumber;

    @NotBlank(message = "Passenger name không được để trống")
    private String passengerName;
}