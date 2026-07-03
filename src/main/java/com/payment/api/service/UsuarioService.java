package com.payment.api.service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.payment.api.dto.request.CadastroRequest;
import com.payment.api.dto.response.CadastroResponse;
import com.payment.api.entity.Usuario;
import com.payment.api.exceptions.NotFoundException;
import com.payment.api.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private Long id = 0L;

    public UsuarioService(UsuarioRepository usuarioRepository){
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> getList(){
        return usuarioRepository.getList();
    }

    public Usuario findById(Long id){
        return usuarioRepository.getById(id)
        .orElseThrow(() -> new NotFoundException("Usuario " + id + " não encontrado."));
    }

    public CadastroResponse save(CadastroRequest request){
        Usuario usuario = new Usuario(
            id++,
            request.nome(),
            request.saldo());

        usuarioRepository.getList().add(usuario);

        return new CadastroResponse(
            usuario.getId(),
            usuario.getNome(),
            usuario.getSaldo()
        );
    }

    public Map<String, Double> totalSum(){
        double total = 0;
        for(int i = 0; i < usuarioRepository.getList().size(); i++){
            total += usuarioRepository.getList().get(i).getSaldo();
        }
        return Map.of("Saldo Total", total);
    }

    public Usuario getMaxSaldo(){
        Usuario usuario = usuarioRepository.getList().stream()
            .max(Comparator.comparing(Usuario::getSaldo))
            .get();
        return usuario;    
    }
}
