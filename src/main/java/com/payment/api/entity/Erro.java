package com.payment.api.entity;

import java.time.LocalDateTime;

public class Erro {
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private String erro;

    public Erro(int status, String message, String erro){
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
        this.erro = erro;
    }

    public LocalDateTime getTime(){
        return timestamp;
    }

    public int getStatus(){
        return status;
    }

    public String getMessage(){
        return message;
    }

    public String getErro(){
        return erro;
    }

    public void setTime(LocalDateTime timestamp){
        this.timestamp = LocalDateTime.now();
    }

    public void setStatus(int status){
        this.status = status;
    }

    public void setMessage(String message){
        this.message = message;
    }

    public void setErro(String erro){
        this.erro = erro;
    }
}
