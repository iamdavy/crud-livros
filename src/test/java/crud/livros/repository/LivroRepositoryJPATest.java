package crud.livros.repository;

import crud.livros.model.Livro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class LivroRepositoryJPATest {

    private LivroRepository repository;

    @BeforeEach
    public void setUp() {
        repository = new LivroRepositoryJPA();
    }

    @Test
    public void testSalvarEBuscarPorId() {
        Livro livro = new Livro("O Alquimista", "Paulo Coelho", "978-0062315007", 1988, 25.0);
        repository.salvar(livro);

        assertNotNull(livro.getId());

        Optional<Livro> buscado = repository.buscarPorId(livro.getId());
        assertTrue(buscado.isPresent());
        assertEquals("O Alquimista", buscado.get().getTitulo());
    }

    @Test
    public void testListarTodos() {
        Livro l1 = new Livro("Livro 1", "Autor 1", "ISBN1", 2001, 10.0);
        Livro l2 = new Livro("Livro 2", "Autor 2", "ISBN2", 2002, 20.0);
        repository.salvar(l1);
        repository.salvar(l2);

        List<Livro> todos = repository.listarTodos();
        assertTrue(todos.size() >= 2);
    }
}
