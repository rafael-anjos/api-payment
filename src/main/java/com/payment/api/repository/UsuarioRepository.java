package com.payment.api.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.payment.api.entity.Usuario;

@Repository
public class UsuarioRepository {

    private final List<Usuario> list = new ArrayList<>();

    public List<Usuario> getList(){
        return list;
    }

    public Optional<Usuario> getById(Long id){
        return list.stream()
        .filter(u -> u.getId().equals(id))
        .findFirst();
    }
}
