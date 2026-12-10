package com.example.biolab.services;

import com.example.biolab.dto.UsuarioRequestDTO;
import com.example.biolab.dto.UsuarioResponseDTO;
import com.example.biolab.entities.Usuario;
import com.example.biolab.exception.ResourceNotFoundException;
import com.example.biolab.repositories.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void deveListarTodosUsuarios() {
        when(usuarioRepository.findAll()).thenReturn(List.of(
                new Usuario(1L, "Ana Silva", "ana@biolab.com")
        ));

        List<UsuarioResponseDTO> resultado = usuarioService.listarTodos();

        assertEquals(1, resultado.size());
        assertEquals("Ana Silva", resultado.get(0).nome());
    }

    @Test
    void deveCriarUsuarioComSucesso() {
        UsuarioRequestDTO request = new UsuarioRequestDTO("Carlos Souza", "carlos@biolab.com");
        when(usuarioRepository.save(any(Usuario.class)))
                .thenReturn(new Usuario(1L, "Carlos Souza", "carlos@biolab.com"));

        UsuarioResponseDTO response = usuarioService.criar(request);

        assertEquals(1L, response.id());
        assertEquals("carlos@biolab.com", response.email());
    }

    @Test
    void deveLancarExcecaoQuandoEmailInvalido() {
        UsuarioRequestDTO request = new UsuarioRequestDTO("Carlos", "email-invalido");

        assertThrows(IllegalArgumentException.class, () -> usuarioService.criar(request));
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioNaoEncontrado() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> usuarioService.buscarPorId(99L));
    }

    @Test
    void deveDeletarUsuarioExistente() {
        when(usuarioRepository.existsById(1L)).thenReturn(true);

        usuarioService.deletar(1L);

        verify(usuarioRepository).deleteById(1L);
    }
}
