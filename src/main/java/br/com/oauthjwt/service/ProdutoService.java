package br.com.oauthjwt.service;

import br.com.oauthjwt.dto.ProdutoRequestDTO;
import br.com.oauthjwt.dto.ProdutoResponseDTO;
import br.com.oauthjwt.entity.Produto;
import br.com.oauthjwt.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class ProdutoService {

    private final ProdutoRepository  repository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.repository = produtoRepository;

    }

    public List<ProdutoResponseDTO> listarTodos() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ProdutoResponseDTO buscarPorId(Long id) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Produto não encontrado"));
        return toResponse(produto);
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());
        produto.setAtivo(dto.ativo());

        Produto salvo = repository.save(produto);
        return toResponse(salvo);
    }

    public ProdutoResponseDTO atualizar(Long id, ProdutoRequestDTO dto) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Produto não encontrado"));

        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());
        produto.setAtivo(dto.ativo());

        Produto atualizado = repository.save(produto);
        return toResponse(atualizado);
    }

    public void deletar(Long id) {
        Produto produto = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Produto não encontrado"));

        // Padrão mais comum: marca como inativo, em vez de apagar de fato
        produto.setAtivo(false);
        repository.save(produto);

        // Se quiser delete físico:
        // repository.delete(produto);
    }

    private ProdutoResponseDTO toResponse(Produto produto) {
        return new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getAtivo()
        );
    }

}
