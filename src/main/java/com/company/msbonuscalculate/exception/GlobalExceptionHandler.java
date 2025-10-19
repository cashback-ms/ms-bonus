package com.company.msbonuscalculate.exception;

import com.company.common.exception.AlreadyExist;
import com.company.common.exception.ErrorResponse;
import com.company.common.exception.InsufficientBalanceException;
import com.company.common.exception.NotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Optional;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CONFLICT;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private ErrorResponse build(HttpStatus status, String error, String message) {
        return ErrorResponse.builder()
                .status(status.value())
                .error(error)
                .message(message)
                .build();
    }

    @ExceptionHandler(RemoteServiceException.class)
    @ResponseStatus(BAD_REQUEST)
    public ErrorResponse handleRemote(RemoteServiceException ex) {
        return build(BAD_REQUEST, "Remote Service Exception", ex.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(NOT_FOUND)
    public ErrorResponse handleNotFound(NotFoundException ex) {
        return build(NOT_FOUND, "Not Found", ex.getMessage());
    }

    @ExceptionHandler(AlreadyExist.class)
    @ResponseStatus(CONFLICT)
    public ErrorResponse handleAlreadyExist(AlreadyExist ex) {
        return build(CONFLICT, "Already exist", ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(BAD_REQUEST)
    public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
        String msg = Optional.ofNullable(ex.getBindingResult().getFieldError())
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .orElse("Validation error");
        return build(BAD_REQUEST, "VALIDATION_ERROR", msg);
    }

    @ExceptionHandler(InsufficientBalanceException.class)
    @ResponseStatus(BAD_REQUEST)
    public ErrorResponse handleBalance(InsufficientBalanceException ex) {
        return build(BAD_REQUEST, "Insufficient Balance", ex.getMessage());
    }
}
