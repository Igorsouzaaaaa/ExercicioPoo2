public class TestaExc3 {
    public static void main(String[] args) {
        Atleta atleta1 = new Atleta(1, "Lucas Silva", "Armador");
        Atleta atleta2 = new Atleta(2, "João Pedro", "Ala");

        Time time = new Time(1, "Franca Basquete", "Helinho");
        time.contratarAtleta(atleta1);
        time.contratarAtleta(atleta2);

        time.listarAtletas();

        System.out.println("\nAnulando o objeto Time...");
        time = null;

        System.out.println("O atleta continua existindo:");
        System.out.println(atleta1);
    }
}