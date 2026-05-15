package com.payment.api.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.payment.api.entity.Usuario;

@Repository
public class UsuarioRepository {

    private final List<Usuario> list = new ArrayList<>();

    public List<Usuario> getList(){
        return list;
    }
}
