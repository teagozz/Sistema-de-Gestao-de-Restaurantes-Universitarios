import java.util.ArrayList;
import java.util.List;

public class mainRU {

    public static void main(String[] args) {
        System.out.println("Simulação do Sistema de Gestão do Restaurante Universitário (RU) \n");
        System.out.println("--- 1. Cadastro de Pessoas ---");
        Aluno a1 = new Aluno("111.222.333-44", "Maria Souza", "A2024001", 10.00);

        Funcionario_ru f1 = new Funcionario_ru("555.666.777-88", "Carlos Almeida", "Caixa");

        a1.exibirInfoBasica();
        f1.exibirInfoBasica();

        List<Pessoa> cadastroGeral = new ArrayList<>();
        cadastroGeral.add(a1);
        cadastroGeral.add(f1);

        System.out.println("\n--- 2. Criação do Cardápio ---");
        Cardapio almoco = new Cardapio("26/11/2025 - Almoço");

        almoco.adicionarItem("Arroz Branco", 200);
        almoco.adicionarItem("Frango Grelhado", 250);
        almoco.adicionarItem("Salada Mista", 50);

        almoco.exibirCardapio();
        System.out.println("\n--- 3. Registro de Consumo ---");
        double precoRefeicao = 3.50;

        RegistroConsumo reg1 = new RegistroConsumo(a1, almoco, "26/11/2025 12:30", precoRefeicao);
        reg1.registrarTransacao();
        a1.exibirInfoBasica();

        Aluno a2 = new Aluno("999.000.111-22", "João", "A2024002", 2.00);
        RegistroConsumo reg2 = new RegistroConsumo(a2, almoco, "26/11/2025 13:00", precoRefeicao);
        reg2.registrarTransacao();
        a2.exibirInfoBasica();

    }
}
