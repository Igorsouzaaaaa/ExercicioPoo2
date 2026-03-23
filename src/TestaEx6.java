public class TestaEx6 {
    public static void main(String[] args) {
        Edificio edificio = new Edificio("Residencial Primavera", "Rua das Flores, 123");

        edificio.construirApartamento(101, 1);
        edificio.construirApartamento(102, 1);
        edificio.construirApartamento(201, 2);

        System.out.println(edificio);
        edificio.listarApartamentos();
    }
}