package crud.livros.repository;

import crud.livros.model.Livro;
import java.util.List;
import java.util.Optional;

public interface LivroRepository {
    void salvar(Livro livro);
    List<Livro> listarTodos();
    Optional<Livro> buscarPorId(Long id);
    void atualizar(Livro livro);
    void remover(Long id);
}
