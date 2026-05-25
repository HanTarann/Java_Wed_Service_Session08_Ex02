package ra.edu.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
import ra.edu.model.entity.ErrorLog;
import ra.edu.repository.ErrorLogRepository;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class ErrorLoggingAspect {

    private final ErrorLogRepository errorLogRepository;

    @AfterThrowing(
            pointcut = """
                    execution(* ra.edu.service.TicketService.*(..))
                    """,
            throwing = "ex"
    )
    public void logError(Exception ex) {

        ErrorLog errorLog = ErrorLog.builder()
                .timestamp(LocalDateTime.now())
                .methodName("TicketService")
                .exceptionMessage(ex.getMessage())
                .build();

        errorLogRepository.save(errorLog);
    }
}