package crud.livros.repository;

import crud.livros.model.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class LivroRepositoryJDBCTest {

    private LivroRepository repository;

    @BeforeEach
    public void setUp() {
        repository = new LivroRepositoryJDBC();
    }

    @Test
    void deveSalvarEBuscarLivroPorId() {
        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", "978-0195106275", 1899, 39.90);
        repository.salvar(livro);

        assertNotNull(livro.getId());

        Optional<Livro> buscado = repository.buscarPorId(livro.getId());
        assertTrue(buscado.isPresent());
        assertEquals("Dom Casmurro", buscado.get().getTitulo());
    }

    @Test
    void deveListarTodos() {
        Livro l1 = new Livro("Livro JDBC 1", "Autor 1", "JDBC-001", 2001, 10.0);
        Livro l2 = new Livro("Livro JDBC 2", "Autor 2", "JDBC-002", 2002, 20.0);
        repository.salvar(l1);
        repository.salvar(l2);

        List<Livro> todos = repository.listarTodos();
        assertTrue(todos.size() >= 2);
    }

    @Test
    void deveAtualizarLivro() {
        Livro livro = new Livro("Título Original", "Autor", "ISBN-ATU", 2020, 15.0);
        repository.salvar(livro);

        livro.setTitulo("Título Atualizado");
        repository.atualizar(livro);

        Optional<Livro> atualizado = repository.buscarPorId(livro.getId());
        assertTrue(atualizado.isPresent());
        assertEquals("Título Atualizado", atualizado.get().getTitulo());
    }

    @Test
    void deveRemoverLivro() {
        Livro livro = new Livro("Livro a Remover", "Autor", "ISBN-REM", 2020, 5.0);
        repository.salvar(livro);
        Long id = livro.getId();

        repository.remover(id);

        Optional<Livro> removido = repository.buscarPorId(id);
        assertTrue(removido.isEmpty());
    }

    @Test
    void deveLancarExcecaoAoAtualizarIdInexistente() {
        Livro fantasma = new Livro("Fantasma", "Autor", "ISBN-FAN", 2020, 1.0);
        fantasma.setId(99999L);

        assertThrows(RuntimeException.class, () -> repository.atualizar(fantasma));
    }

    @Test
    void deveLancarExcecaoAoRemoverIdInexistente() {
        assertThrows(RuntimeException.class, () -> repository.remover(99999L));
    }
}
