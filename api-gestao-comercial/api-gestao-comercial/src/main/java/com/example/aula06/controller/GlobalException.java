package com.example.aula06.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {

        Map<String, Object> erro = new HashMap<>();
        erro.put("error", "Invalid input");

        List<Map<String, String>> fields = new ArrayList<>();

        for (FieldError e : ex.getBindingResult().getFieldErrors()) {
            Map<String, String> f = new HashMap<>();
            f.put("name", e.getField());
            f.put("message", e.getDefaultMessage());
            fields.add(f);
        }

        erro.put("fields", fields);

        return ResponseEntity.badRequest().body(erro);
    }
}
    

