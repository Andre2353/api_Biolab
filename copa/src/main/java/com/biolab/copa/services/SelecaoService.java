package com.biolab.copa.services;

import com.biolab.copa.dto.SelecaoRequestDTO;
import com.biolab.copa.dto.SelecaoResponseDTO;
import com.biolab.copa.entities.Selecao;
import com.biolab.copa.exception.ResourceNotFoundException;
import com.biolab.copa.repositories.SelecaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SelecaoService {

    private final SelecaoRepository selecaoRepository;

    public SelecaoService(SelecaoRepository selecaoRepository) {
        this.selecaoRepository = selecaoRepository;
    }

    @Transactional(readOnly = true)
    public List<SelecaoResponseDTO> listarTodas() {
        return selecaoRepository.findAll()
                .stream()
                .map(SelecaoResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public SelecaoResponseDTO buscarPorId(Long id) {
        Selecao selecao = selecaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seleção não encontrada com id: " + id));
        return SelecaoResponseDTO.fromEntity(selecao);
    }

    @Transactional
    public SelecaoResponseDTO criar(SelecaoRequestDTO dto) {
        validarDados(dto);
        Selecao selecao = new Selecao(
                dto.nome().trim(),
                dto.uniforme().trim(),
                dto.mascote().trim()
        );
        Selecao salva = selecaoRepository.save(selecao);
        return SelecaoResponseDTO.fromEntity(salva);
    }

    @Transactional
    public SelecaoResponseDTO atualizar(Long id, SelecaoRequestDTO dto) {
        validarDados(dto);
        Selecao selecao = selecaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seleção não encontrada com id: " + id));
        selecao.setNome(dto.nome().trim());
        selecao.setUniforme(dto.uniforme().trim());
        selecao.setMascote(dto.mascote().trim());
        Selecao atualizada = selecaoRepository.save(selecao);
        return SelecaoResponseDTO.fromEntity(atualizada);
    }

    @Transactional
    public void deletar(Long id) {
        if (!selecaoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Seleção não encontrada com id: " + id);
        }
        selecaoRepository.deleteById(id);
    }

    private void validarDados(SelecaoRequestDTO dto) {
        if (dto == null || dto.nome() == null || dto.nome().isBlank()) {
            throw new IllegalArgumentException("O campo 'nome' é obrigatório.");
        }
        if (dto.uniforme() == null || dto.uniforme().isBlank()) {
            throw new IllegalArgumentException("O campo 'uniforme' é obrigatório.");
        }
        if (dto.mascote() == null || dto.mascote().isBlank()) {
            throw new IllegalArgumentException("O campo 'mascote' é obrigatório.");
        }
    }
}
