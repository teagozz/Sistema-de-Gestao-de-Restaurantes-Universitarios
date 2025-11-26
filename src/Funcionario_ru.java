public class Funcionario_ru extends Pessoa {
    private String setor;

    public Funcionario_ru(String cpf, String nome, String setor) {
        super(cpf, nome);
        this.setor = setor;
    }
}