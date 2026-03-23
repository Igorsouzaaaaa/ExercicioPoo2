public class TestaEx4 {

    public static void main(String[] args) {
        Programador p1 = new Programador(1, "Igor", "Java");
        Programador p2 = new Programador(2, "Carlos", "Python");
        Programador p3 = new Programador(3, "Marina", "JavaScript");

        Projeto projeto = new Projeto(1, "Sistema de Estoque");

        projeto.adicionarProgramador(p1);
        projeto.adicionarProgramador(p2);
        projeto.adicionarProgramador(p3);

        projeto.listarProgramadores();
    }
}