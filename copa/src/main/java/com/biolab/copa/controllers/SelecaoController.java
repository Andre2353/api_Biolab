package com.biolab.copa.controllers;

import com.biolab.copa.dto.SelecaoRequestDTO;
import com.biolab.copa.dto.SelecaoResponseDTO;
import com.biolab.copa.services.SelecaoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/selecoes")
public class SelecaoController {

    private final SelecaoService selecaoService;

    public SelecaoController(SelecaoService selecaoService) {
        this.selecaoService = selecaoService;
    }

    @GetMapping
    public ResponseEntity<List<SelecaoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(selecaoService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SelecaoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(selecaoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<SelecaoResponseDTO> criar(@RequestBody SelecaoRequestDTO dto) {
        SelecaoResponseDTO criada = selecaoService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SelecaoResponseDTO> atualizar(@PathVariable Long id,
                                                        @RequestBody SelecaoRequestDTO dto) {
        return ResponseEntity.ok(selecaoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        selecaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
