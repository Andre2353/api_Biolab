package com.biolab.copa.services;

import com.biolab.copa.dto.SelecaoRequestDTO;
import com.biolab.copa.dto.SelecaoResponseDTO;
import com.biolab.copa.entities.Selecao;
import com.biolab.copa.exception.ResourceNotFoundException;
import com.biolab.copa.repositories.SelecaoRepository;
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
class SelecaoServiceTest {

    @Mock
    private SelecaoRepository selecaoRepository;

    @InjectMocks
    private SelecaoService selecaoService;

    @Test
    void deveListarTodasSelecoes() {
        when(selecaoRepository.findAll()).thenReturn(List.of(
                new Selecao(1L, "Brasil", "Amarelo e Verde", "Canarinho")
        ));

        List<SelecaoResponseDTO> resultado = selecaoService.listarTodas();

        assertEquals(1, resultado.size());
        assertEquals("Brasil", resultado.get(0).nome());
    }

    @Test
    void deveCriarSelecaoComSucesso() {
        SelecaoRequestDTO request = new SelecaoRequestDTO("Brasil", "Amarelo e Verde", "Canarinho");
        when(selecaoRepository.save(any(Selecao.class)))
                .thenReturn(new Selecao(1L, "Brasil", "Amarelo e Verde", "Canarinho"));

        SelecaoResponseDTO response = selecaoService.criar(request);

        assertEquals(1L, response.id());
        assertEquals("Canarinho", response.mascote());
    }

    @Test
    void deveLancarExcecaoQuandoDadosObrigatoriosFaltando() {
        SelecaoRequestDTO request = new SelecaoRequestDTO("Brasil", "", "Canarinho");

        assertThrows(IllegalArgumentException.class, () -> selecaoService.criar(request));
    }

    @Test
    void deveLancarExcecaoQuandoSelecaoNaoEncontrada() {
        when(selecaoRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> selecaoService.buscarPorId(99L));
    }

    @Test
    void deveDeletarSelecaoExistente() {
        when(selecaoRepository.existsById(1L)).thenReturn(true);

        selecaoService.deletar(1L);

        verify(selecaoRepository).deleteById(1L);
    }
}
