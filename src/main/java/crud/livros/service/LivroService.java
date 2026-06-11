package crud.livros.service;

import crud.livros.model.Livro;
import crud.livros.repository.LivroRepository;
import java.util.List;
import java.util.Optional;

public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public void cadastrarLivro(Livro livro) {
        repository.salvar(livro);
    }

    public List<Livro> listarLivros() {
        return repository.listarTodos();
    }

    public Optional<Livro> buscarLivro(Long id) {
        return repository.buscarPorId(id);
    }

    public void atualizarLivro(Livro livro) {
        repository.atualizar(livro);
    }

    public void removerLivro(Long id) {
        repository.remover(id);
    }
}
