public class TestaEx5 {
        public static void main(String[] args) {
            Computador computador = new Computador(1, "Dell", "Intel", "i7-12700", 3.6);

            System.out.println(computador);

            computador = null;

            System.out.println("Computador deletado. O processador também deixa de existir junto com ele.");
        }
    }

