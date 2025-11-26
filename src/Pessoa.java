public class Pessoa {
    private String cpf;
    private String nome;
    public Pessoa(String cpf, String nome) {
        this.cpf = cpf;
        this.nome = nome;
    }
    public String getNome() { return nome; }

    public void exibirInfoBasica() {
        System.out.println("CPF: " + cpf + ", Nome: " + nome);
    }
}