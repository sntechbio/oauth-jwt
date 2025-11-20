package br.com.oauthjwt.controller;

import br.com.oauthjwt.dto.ProdutoRequestDTO;
import br.com.oauthjwt.dto.ProdutoResponseDTO;
import br.com.oauthjwt.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController(ProdutoService produtoService) {
        this.service = produtoService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADM_LISTAR', 'CLIENTE_LISTAR')")
    public List<ProdutoResponseDTO> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADM_LISTAR', 'CLIENTE_LISTAR')")
    public ProdutoResponseDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADM_CRIAR')")
    public ProdutoResponseDTO criar(@RequestBody @Valid ProdutoRequestDTO dto) {
        return service.criar(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADM_EDITAR')")
    public ProdutoResponseDTO atualizar(@PathVariable Long id,
                                        @RequestBody @Valid ProdutoRequestDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADM_DELETAR')")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

}
