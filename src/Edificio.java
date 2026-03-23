import java.util.ArrayList;

public class Edificio {
    private String nome;
    private String endereco;
    private ArrayList<Apartamento> apartamentos;

    public Edificio(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.apartamentos = new ArrayList<>();
    }

    public void construirApartamento(int num, int andar) {
        Apartamento apartamento = new Apartamento(num, andar);
        apartamentos.add(apartamento);
    }

    public void listarApartamentos() {
        System.out.println("Apartamentos do edifício " + nome + ":");
        for (Apartamento a : apartamentos) {
            System.out.println(a);
        }
    }

    @Override
    public String toString() {
        return "Edificio{" +
                "nome='" + nome + '\'' +
                ", endereco='" + endereco + '\'' +
                ", quantidadeApartamentos=" + apartamentos.size() +
                '}';
    }
}