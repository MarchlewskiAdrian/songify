package com.songify.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@ControllerAdvice
class ArtistErrorHandler {
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(ConstraintViolationException.class)
    public GeneralError handleException(ConstraintViolationException ignoredE){
        return new GeneralError(HttpStatus.BAD_REQUEST.value(), "nickname field required");
    }
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(DataIntegrityViolationException.class) //TODO: Leci dla każdej encji
    public GeneralError handleException(DataIntegrityViolationException ignoredE){
        return new GeneralError(HttpStatus.BAD_REQUEST.value(), "Artist has related albums");
    }
}
