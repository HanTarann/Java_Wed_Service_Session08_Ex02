package ra.edu.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import ra.edu.model.dto.request.BookTicketRequest;

@Aspect
@Component
public class SanitizationAspect {

    @Around("""
            execution(* ra.edu.service.TicketService.bookTicket(..))
            """)
    public Object sanitizePassengerName(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {

        Object[] args = joinPoint.getArgs();

        BookTicketRequest request =
                (BookTicketRequest) args[0];

        String cleanName = request
                .getPassengerName()
                .trim()
                .toUpperCase();

        request.setPassengerName(cleanName);

        args[0] = request;

        return joinPoint.proceed(args);
    }
}