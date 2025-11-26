public class ItemCardapio {
    private String nome;
    private int calorias; // Atributo privado

    public ItemCardapio(String nome, int calorias) {
        this.nome = nome;
        this.calorias = calorias;
    }
    public String getNome() {
        return nome;
    }
    public int getCalorias() {
        return calorias;
    }
}