import br.com.teste_iniflex.model.Funcionario;
import br.com.teste_iniflex.service.FuncionarioService;
import br.com.teste_iniflex.util.Formatador;
import br.com.teste_iniflex.util.LocalDateDeserializer;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.FileReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {

        // 3.1 - Carrega do arquivo JSON
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateDeserializer())
                .create();
        
        List<Funcionario> funcionarios = gson.fromJson(
            new FileReader("resources/funcionarios.json"),
            new TypeToken<List<Funcionario>>(){}.getType()
        );

        FuncionarioService service = new FuncionarioService();

        // 3.3 - Imprimir todos os funcionários antes de remover
        System.out.println("=== 3.3 - FUNCIONÁRIOS INICIAIS ===\n");
        imprimirFuncionarios(funcionarios);

        // 3.2 - Remover o funcionário "João"
        funcionarios = service.removerFuncionario(funcionarios, "João");
        System.out.println("\n=== APÓS REMOVER JOÃO ===\n");
        imprimirFuncionarios(funcionarios);

        // 3.4 - Aplicar aumento de 10%
        service.aplicarAumento(funcionarios, new BigDecimal("0.10"));
        System.out.println("\n=== 3.4 - APÓS AUMENTO DE 10% ===\n");
        imprimirFuncionarios(funcionarios);

        // 3.5 e 3.6 - Agrupar por função e imprimir
        Map<String, List<Funcionario>> agrupados = service.agruparPorFuncao(funcionarios);
        System.out.println("\n=== 3.6 - FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO ===\n");
        agrupados.forEach((funcao, lista) -> {
            System.out.println("Função: " + funcao);
            lista.forEach(f -> {
                System.out.println("  " + f.getNome() + " - " + Formatador.formatarSalario(f.getSalario()));
            });
            System.out.println();
        });

        // 3.8 - Imprimir funcionários que fazem aniversário nos meses 10 e 12
        System.out.println("=== 3.8 - ANIVERSARIANTES NOS MESES 10 E 12 ===\n");
        List<Funcionario> aniversariantes = service.aniversariantesMes(funcionarios, 10, 12);
        if (aniversariantes.isEmpty()) {
            System.out.println("Nenhum funcionário faz aniversário nos meses 10 e 12.");
        } else {
            aniversariantes.forEach(f -> {
                System.out.println(f.getNome() + " - Data de nascimento: " + Formatador.formatarData(f.getDataNascimento()));
            });
        }

        // 3.9 - Encontrar e imprimir o funcionário com maior idade (nome e idade)
        System.out.println("\n=== 3.9 - FUNCIONÁRIO COM MAIOR IDADE ===\n");
        service.maisVelho(funcionarios).ifPresentOrElse(
                f -> {
                    int idade = Period.between(f.getDataNascimento(), LocalDate.now()).getYears();
                    System.out.println("Nome: " + f.getNome() + "\nIdade: " + idade + " anos");
                },
                () -> System.out.println("Lista de funcionários vazia.")
        );

        // 3.10 - Imprimir funcionários ordenado alfabeticamente
        System.out.println("\n=== 3.10 - FUNCIONÁRIOS EM ORDEM ALFABÉTICA ===\n");
        List<Funcionario> ordenados = service.ordenarPorNome(funcionarios);
        imprimirFuncionarios(ordenados);

        // 3.11 - Calcular e imprimir o total dos salários
        System.out.println("\n=== 3.11 - TOTAL DOS SALÁRIOS ===\n");
        BigDecimal totalSalarios = service.totalSalarios(funcionarios);
        System.out.println("Total: " + Formatador.formatarSalario(totalSalarios));

        // 3.12 - Calcular quantos salários mínimos cada funcionário ganha
        System.out.println("\n=== 3.12 - SALÁRIOS MÍNIMOS (Mínimo = R$ 1.212,00) ===\n");
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        service.salariosMinimos(funcionarios, salarioMinimo);
    }

    /**
     * Método utilitário para imprimir funcionários de forma padronizada
     */
    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        funcionarios.forEach(f -> {
            System.out.println(
                    f.getNome() + " | " +
                    Formatador.formatarData(f.getDataNascimento()) + " | " +
                    Formatador.formatarSalario(f.getSalario()) + " | " +
                    f.getFuncao()
            );
        });
    }
}
