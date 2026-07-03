package com.payment.api.dto.request;

public record CadastroRequest(
    String nome,
    double saldo
) {}
