package ra.edu.advice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ra.edu.model.dto.response.ApiError;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiError handleRuntime(
            RuntimeException ex
    ) {

        return new ApiError(
                400,
                ex.getMessage()
        );
    }
}