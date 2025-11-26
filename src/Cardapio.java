import java.util.ArrayList;
import java.util.List;

public class Cardapio {
    private String data;
    private List<ItemCardapio> itens;

    public Cardapio(String data) {
        this.data = data;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(String nome, int calorias) {
        ItemCardapio novoItem = new ItemCardapio(nome, calorias);
        this.itens.add(novoItem);
        System.out.println(" Item '" + nome + "' adicionado.");
    }

    public void exibirCardapio() {
        System.out.println("\n--- Cardápio do dia " + data + " ---");
        for (ItemCardapio item : itens) {
            System.out.println("- " + item.getNome() + " (" + item.getCalorias() + " kcal)");
        }
    }
}