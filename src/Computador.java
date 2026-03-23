public class Computador {
    private int id;
    private String marca;
    private Processador processador;

    public Computador(int id, String marca, String marcaProcessador, String modeloProcessador, double frequencia) {
        this.id = id;
        this.marca = marca;
        this.processador = new Processador(marcaProcessador, modeloProcessador, frequencia);
    }

    @Override
    public String toString() {
        return "Computador{" +
                "id=" + id +
                ", marca='" + marca + '\'' +
                ", " + processador +
                '}';
    }
}