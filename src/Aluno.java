public class Aluno extends Pessoa {
    private String matricula;
    private double saldoCredito;

    public Aluno(String cpf, String nome, String matricula, double saldoInicial) {
        super(cpf, nome);
        this.matricula = matricula;
        this.saldoCredito = saldoInicial;
    }

    @Override
    public void exibirInfoBasica() {
        super.exibirInfoBasica();
        System.out.println("  Matrícula: " + matricula + ", Saldo: R$" + saldoCredito);
    }

    public boolean debitarRefeicao(double valor) {
        if (this.saldoCredito >= valor) {
            this.saldoCredito -= valor;
            return true;
        }
        return false;
    }

    public String getMatricula() {
        return matricula;
    }
}