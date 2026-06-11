package crud.livros.service;

import crud.livros.model.Livro;
import crud.livros.repository.LivroRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LivroServiceTest {

    @Mock
    private LivroRepository repository;

    @InjectMocks
    private LivroService service;

    @Test
    void deveCadastrarLivroComSucesso() {
        Livro livro = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "1234567890", 1954, 50.0);

        service.cadastrarLivro(livro);

        verify(repository, times(1)).salvar(livro);
    }

    @Test
    void deveListarLivrosComSucesso() {
        List<Livro> livros = Arrays.asList(
            new Livro("Livro 1", "Autor 1", "111", 2001, 10.0),
            new Livro("Livro 2", "Autor 2", "222", 2002, 20.0)
        );
        when(repository.listarTodos()).thenReturn(livros);

        List<Livro> resultado = service.listarLivros();

        assertEquals(2, resultado.size());
        assertEquals("Livro 1", resultado.get(0).getTitulo());
        verify(repository, times(1)).listarTodos();
    }

    @Test
    void deveBuscarLivroPorIdComSucesso() {
        Livro livro = new Livro("O Hobbit", "J.R.R. Tolkien", "0987654321", 1937, 30.0);
        livro.setId(1L);
        when(repository.buscarPorId(1L)).thenReturn(Optional.of(livro));

        Optional<Livro> resultado = service.buscarLivro(1L);

        assertTrue(resultado.isPresent());
        assertEquals("O Hobbit", resultado.get().getTitulo());
        verify(repository, times(1)).buscarPorId(1L);
    }

    @Test
    void deveRetornarOptionalVazioAoBuscarLivroInexistente() {
        when(repository.buscarPorId(1L)).thenReturn(Optional.empty());

        Optional<Livro> resultado = service.buscarLivro(1L);

        assertTrue(resultado.isEmpty());
        verify(repository, times(1)).buscarPorId(1L);
    }

    @Test
    void deveAtualizarLivroComSucesso() {
        Livro livro = new Livro("O Hobbit", "J.R.R. Tolkien", "0987654321", 1937, 35.0);
        livro.setId(1L);

        service.atualizarLivro(livro);

        verify(repository, times(1)).atualizar(livro);
    }

    @Test
    void deveRemoverLivroComSucesso() {
        service.removerLivro(1L);

        verify(repository, times(1)).remover(1L);
    }
}
