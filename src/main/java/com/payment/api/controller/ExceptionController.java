package com.payment.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.payment.api.entity.Erro;
import com.payment.api.exceptions.NotFoundException;

@RestControllerAdvice
public class ExceptionController {
    
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Erro> handleNotFound(NotFoundException ex){
        Erro erro = new Erro(
            HttpStatus.NOT_FOUND.value(),
            "Recurso não encontrado.",
            ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }


}
