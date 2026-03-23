public class TestaEx7 {
    public static void main(String[] args) {
        Produto p1 = new Produto(1, "Arroz", 25.00);
        Produto p2 = new Produto(2, "Feijão", 9.50);
        Produto p3 = new Produto(3, "Leite", 6.80);

        Cliente cliente = new Cliente(1, "Igor Souza");

        Venda venda = new Venda(1, cliente);

        venda.adicionarItem(1, 2, p1);
        venda.adicionarItem(2, 3, p2);
        venda.adicionarItem(3, 4, p3);

        System.out.println(venda);
        venda.listarItens();
    }
}