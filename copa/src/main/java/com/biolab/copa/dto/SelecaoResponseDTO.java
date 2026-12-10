package com.biolab.copa.dto;

import com.biolab.copa.entities.Selecao;

public record SelecaoResponseDTO(Long id, String nome, String uniforme, String mascote) {

    public static SelecaoResponseDTO fromEntity(Selecao selecao) {
        return new SelecaoResponseDTO(
                selecao.getId(),
                selecao.getNome(),
                selecao.getUniforme(),
                selecao.getMascote()
        );
    }
}
