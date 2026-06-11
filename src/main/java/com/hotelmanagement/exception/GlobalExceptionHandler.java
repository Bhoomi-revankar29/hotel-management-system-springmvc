package com.hotelmanagement.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public String handleRuntimeException(
            RuntimeException exception,
            Model model) {

        model.addAttribute(
                "errorMessage",
                exception.getMessage());

        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(
            Exception exception,
            Model model) {

        model.addAttribute(
                "errorMessage",
                "Something went wrong. Please try again.");

        return "error";
    }
}