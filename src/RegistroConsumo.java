public class RegistroConsumo {
    private Aluno aluno;
    private Cardapio cardapioConsumido;

    private String dataHora;
    private double valorPago;
    public RegistroConsumo(Aluno aluno, Cardapio cardapio, String dataHora, double valor) {
        this.aluno = aluno;
        this.cardapioConsumido = cardapio;
        this.dataHora = dataHora;
        this.valorPago = valor;
    }
    public void registrarTransacao() {
        if (aluno.debitarRefeicao(valorPago)) {
            System.out.println("\n REGISTRO EFETUADO com sucesso!");
            System.out.println("Aluno: " + aluno.getNome() + " (" + aluno.getMatricula() + ")");
            System.out.println("Valor: R$" + valorPago + " | Data/Hora: " + dataHora);
        } else {
            System.out.println("\n FALHA ao registrar: Saldo insuficiente para o Aluno " + aluno.getNome());
        }
    }
}