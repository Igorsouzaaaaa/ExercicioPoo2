import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        Leitor leitor = new Leitor(1, "Igor Souza");
        Livro livro = new Livro(1, "Clean Code", "Robert C. Martin");

        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataDevolucao = dataEmprestimo.plusDays(7);

        Emprestimo emprestimo = new Emprestimo(
                dataEmprestimo,
                dataDevolucao,
                leitor,
                livro
        );

        System.out.println("Empréstimo realizado com sucesso!");
        System.out.println(emprestimo);
    }
}