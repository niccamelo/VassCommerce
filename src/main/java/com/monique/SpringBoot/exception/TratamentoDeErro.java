package com.monique.SpringBoot.exception;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestControllerAdvice
public class TratamentoDeErro {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, Object> handleValidation(MethodArgumentNotValidException ex) {

        List<Map<String, String>> fields = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> {
                    Map<String, String> map = new HashMap<>();
                    map.put("name", error.getField());
                    map.put("message", error.getDefaultMessage());
                    return map;
                }).toList();

        Map<String, Object> response = new HashMap<>();
        response.put("error", "Invalid input");
        response.put("fields", fields);

        return response;
    }
}