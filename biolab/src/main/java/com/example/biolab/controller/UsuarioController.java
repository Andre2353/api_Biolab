package com.example.biolab.controller;

import com.example.biolab.entities.Usuario;
import com.example.biolab.repositories.UsuarioRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("usuario")
public class UsuarioController {

   private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    @PostMapping
   public Usuario criarUsuario(@RequestBody Usuario u){
       Usuario usuario = new Usuario(u.getNome(),u.getEmail());
       usuarioRepository.save (usuario);
        return usuario;
   }
    @GetMapping
    public List<Usuario> mostrarUsuarios(){
        List<Usuario>  listarUsuarios = usuarioRepository.findAll();

        return listarUsuarios;
    }

}
