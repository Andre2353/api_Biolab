package com.example.biolab.dto;

import com.example.biolab.entities.Usuario;

public record UsuarioResponseDTO(Long id, String nome, String email) {

    public static UsuarioResponseDTO fromEntity(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );
    }
}
