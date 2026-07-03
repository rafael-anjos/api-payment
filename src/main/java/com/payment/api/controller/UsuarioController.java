package com.payment.api.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payment.api.dto.request.CadastroRequest;
import com.payment.api.dto.response.CadastroResponse;
import com.payment.api.entity.Usuario;
import com.payment.api.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<Usuario>> getUsuarios(){
        return ResponseEntity.ok(usuarioService.getList());
    }

    @GetMapping("/totalsaldo")
    public ResponseEntity<Map<String, Double>> getTotal(){
        return ResponseEntity.ok(usuarioService.totalSum());
    }

    @GetMapping("/maxsaldo")
    public ResponseEntity<Usuario> getMaxSaldo(){
        return ResponseEntity.ok(usuarioService.getMaxSaldo());
    }

    @PostMapping
    public ResponseEntity<CadastroResponse> postUsuarios(@RequestBody CadastroRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
        .body(usuarioService.save(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioId(@PathVariable Long id){
        return ResponseEntity.ok().body(usuarioService.findById(id));
    }
}
