package br.com.teste_iniflex.service;

import br.com.teste_iniflex.model.Funcionario;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class FuncionarioService {

    public List<Funcionario> removerFuncionario(List<Funcionario> lista, String nome) {
        return lista.stream()
                .filter(f -> !f.getNome().equalsIgnoreCase(nome))
                .toList();
    }

    public void aplicarAumento(List<Funcionario> lista, BigDecimal percentual) {
        lista.forEach(f -> {
            BigDecimal aumento = f.getSalario().multiply(percentual);
            f.setSalario(f.getSalario().add(aumento));
        });
    }

    public Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> lista) {
        return lista.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    public List<Funcionario> aniversariantesMes(List<Funcionario> lista, int... meses) {
        return lista.stream()
                .filter(f -> {
                    int mes = f.getDataNascimento().getMonthValue();
                    return Arrays.stream(meses).anyMatch(m -> m == mes);
                })
                .toList();
    }

    public Optional<Funcionario> maisVelho(List<Funcionario> lista) {
        return lista.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento));
    }

    public List<Funcionario> ordenarPorNome(List<Funcionario> lista) {
        return lista.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .toList();
    }

    public BigDecimal totalSalarios(List<Funcionario> lista) {
        return lista.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void salariosMinimos(List<Funcionario> lista, BigDecimal salarioMinimo) {
        lista.forEach(f -> {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + ": " + qtd + " salários mínimos");
        });
    }
}
