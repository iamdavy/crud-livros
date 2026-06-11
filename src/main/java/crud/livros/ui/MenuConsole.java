package crud.livros.ui;

import crud.livros.model.Livro;
import crud.livros.service.LivroService;
import java.util.Optional;
import java.util.Scanner;

public class MenuConsole {
    private final LivroService service;
    private final Scanner scanner = new Scanner(System.in);

    public MenuConsole(LivroService service) {
        this.service = service;
    }

    private int lerInteiro(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número inteiro válido.");
            }
        }
    }

    private double lerDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido (ex: 10.5).");
            }
        }
    }

    private Long lerLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um ID válido (número).");
            }
        }
    }

    // Returns currentValue when input is blank, allowing 0 as a valid value
    private int lerInteiroOpcional(String prompt, int currentValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) return currentValue;
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número inteiro válido ou deixe em branco para manter.");
            }
        }
    }

    // Returns currentValue when input is blank, allowing 0.0 as a valid value
    private double lerDoubleOpcional(String prompt, double currentValue) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) return currentValue;
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Erro: Digite um número válido (ex: 10.5) ou deixe em branco para manter.");
            }
        }
    }

    public void exibir() {
        int opcao = -1;
        while (opcao != 6) {
            System.out.println("\n===== CRUD de Livros =====");
            System.out.println("1. Cadastrar novo livro");
            System.out.println("2. Listar todos os livros");
            System.out.println("3. Buscar livro por ID");
            System.out.println("4. Atualizar livro");
            System.out.println("5. Remover livro");
            System.out.println("6. Sair");
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> atualizar();
                case 5 -> remover();
                case 6 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void listar() {
        System.out.println("\n--- Lista de Livros ---");
        var livros = service.listarLivros();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            livros.forEach(System.out::println);
        }
    }

    private void cadastrar() {
        System.out.println("\n--- Cadastrar Novo Livro ---");
        System.out.print("Título: "); String titulo = scanner.nextLine();
        System.out.print("Autor: "); String autor = scanner.nextLine();
        System.out.print("ISBN: "); String isbn = scanner.nextLine();
        int ano = lerInteiro("Ano de Publicação: ");
        double preco = lerDouble("Preço: ");

        Livro novo = new Livro(titulo, autor, isbn, ano, preco);
        service.cadastrarLivro(novo);
        System.out.println("Livro cadastrado com sucesso! ID: " + novo.getId());
    }

    private void buscar() {
        System.out.println("\n--- Buscar Livro ---");
        Long id = lerLong("ID do livro: ");
        service.buscarLivro(id).ifPresentOrElse(
            l -> System.out.println("Resultado: " + l),
            () -> System.out.println("Livro com ID " + id + " não encontrado.")
        );
    }

    private void atualizar() {
        System.out.println("\n--- Atualizar Livro ---");
        Long id = lerLong("ID do livro a atualizar: ");
        Optional<Livro> opt = service.buscarLivro(id);
        if (opt.isEmpty()) {
            System.out.println("Livro não encontrado.");
            return;
        }
        Livro l = opt.get();

        System.out.println("Deixe em branco para manter o valor atual.");

        System.out.print("Novo Título [" + l.getTitulo() + "]: ");
        String titulo = scanner.nextLine();
        if (!titulo.isBlank()) l.setTitulo(titulo);

        System.out.print("Novo Autor [" + l.getAutor() + "]: ");
        String autor = scanner.nextLine();
        if (!autor.isBlank()) l.setAutor(autor);

        System.out.print("Novo ISBN [" + l.getIsbn() + "]: ");
        String isbn = scanner.nextLine();
        if (!isbn.isBlank()) l.setIsbn(isbn);

        l.setAnoPublicacao(lerInteiroOpcional(
            "Novo Ano [" + l.getAnoPublicacao() + "] (Enter para manter): ", l.getAnoPublicacao()));

        l.setPreco(lerDoubleOpcional(
            "Novo Preço [" + l.getPreco() + "] (Enter para manter): ", l.getPreco()));

        service.atualizarLivro(l);
        System.out.println("Livro atualizado com sucesso!");
    }

    private void remover() {
        System.out.println("\n--- Remover Livro ---");
        Long id = lerLong("ID do livro a remover: ");
        service.buscarLivro(id).ifPresentOrElse(
            l -> {
                service.removerLivro(id);
                System.out.println("Livro removido com sucesso.");
            },
            () -> System.out.println("Livro não encontrado.")
        );
    }
}
