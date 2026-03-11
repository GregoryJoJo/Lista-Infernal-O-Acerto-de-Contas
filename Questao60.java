import java.util.ArrayList;
import java.util.Scanner;

class Livro {
    private String titulo;
    private String autor;

    public Livro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String toString() {
        return "\"" + titulo + "\" - " + autor;
    }
}

public class Questao60 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Livro> biblioteca = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1 - Adicionar livro");
            System.out.println("2 - Buscar por título");
            System.out.println("3 - Listar todos");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            if (opcao == 1) {
                System.out.print("Título: ");
                String titulo = scanner.nextLine();
                System.out.print("Autor: ");
                String autor = scanner.nextLine();
                
                Livro novoLivro = new Livro(titulo, autor);
                biblioteca.add(novoLivro);
                System.out.println("\nLivro adicionado: \"" + titulo + "\" por " + autor);
                
            } else if (opcao == 2) {
                System.out.print("Digite o título para busca: ");
                String termoBusca = scanner.nextLine().toLowerCase();
                boolean encontrou = false;
                
                System.out.println("\n=== RESULTADOS DA BUSCA ===");
                for (Livro livro : biblioteca) {
                    if (livro.getTitulo().toLowerCase().contains(termoBusca)) {
                        System.out.println(livro.toString());
                        encontrou = true;
                    }
                }
                if (!encontrou) {
                    System.out.println("Nenhum livro encontrado com esse título.");
                }
                
            } else if (opcao == 3) {
                System.out.println("\n=== BIBLIOTECA ===");
                int cont = 1;
                for (Livro livro : biblioteca) {
                    System.out.println(cont + ". " + livro.toString());
                    cont++;
                }
                System.out.println("Total: " + biblioteca.size() + " livro(s)");
                
            } else if (opcao == 0) {
                System.out.println("Encerrando o sistema da biblioteca...");
            } else {
                System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}