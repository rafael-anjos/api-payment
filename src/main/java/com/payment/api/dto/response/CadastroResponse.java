package com.payment.api.dto.response;

public record CadastroResponse(
    Long id,
    String nome,
    double saldo
) {}
