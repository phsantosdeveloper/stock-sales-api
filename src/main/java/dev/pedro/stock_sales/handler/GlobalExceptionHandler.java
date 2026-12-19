package dev.pedro.stock_sales.handler;

import dev.pedro.stock_sales.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handleResourceNotFound(ResourceNotFoundException e, HttpServletRequest request) {
        return buildProblem(HttpStatus.NOT_FOUND, "Resource not found", e.getMessage(), request);
    }

    @ExceptionHandler(DuplicateNameException.class)
    public ProblemDetail handleDuplicateName(DuplicateNameException e, HttpServletRequest request) {
        return buildProblem(HttpStatus.CONFLICT, "Duplicate name", e.getMessage(), request);
    }

    @ExceptionHandler(DuplicateBarcodeException.class)
    public ProblemDetail handleDuplicateBarcode(DuplicateBarcodeException e, HttpServletRequest request) {
        return buildProblem(HttpStatus.CONFLICT, "Duplicate barcode", e.getMessage(), request);
    }

    @ExceptionHandler(NotAllowedException.class)
    public ProblemDetail handleNotAllowedException(NotAllowedException e, HttpServletRequest request) {
        return buildProblem(HttpStatus.CONFLICT, "Not allowed", e.getMessage(), request);
    }

    @ExceptionHandler(InsufficientStockException.class)
    public ProblemDetail handleInsufficientStockException(InsufficientStockException e, HttpServletRequest request) {
        return buildProblem(HttpStatus.CONFLICT, "Insufficient stock", e.getMessage(), request);
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ProblemDetail handleOptimisticLocking(OptimisticLockingFailureException e, HttpServletRequest request) {
        return buildProblem(HttpStatus.CONFLICT, "Concurrent update",
                "The resource was modified by another request. Please reload and try again.", request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException e, HttpServletRequest request) {
        ProblemDetail problem = buildProblem(
                HttpStatus.BAD_REQUEST, "Validation error", "One or more fields are invalid", request);

        List<FieldMessage> errors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> new FieldMessage(error.getField(), error.getDefaultMessage()))
                .toList();

        problem.setProperty("errors", errors);
        return problem;
    }

    private ProblemDetail buildProblem(HttpStatus status, String title, String detail, HttpServletRequest request) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        problem.setInstance(URI.create(request.getRequestURI()));
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }

    public record FieldMessage(String field, String message) {
    }
}
