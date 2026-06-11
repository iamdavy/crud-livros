package crud.livros;

import crud.livros.repository.*;
import crud.livros.service.LivroService;
import crud.livros.ui.MenuConsole;

public class Main {
    public static void main(String[] args) {
        // Alterne entre LivroRepositoryJDBC e LivroRepositoryJPA aqui:
        LivroRepository repo = new LivroRepositoryJPA();

        LivroService service = new LivroService(repo);
        MenuConsole menu = new MenuConsole(service);
        menu.exibir();
    }
}
