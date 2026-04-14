package projedata.service;

import projedata.domain.Funcionario;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

public class FuncionarioService {
    public void aplicarAumento(List<Funcionario> lista, BigDecimal fator) {
        lista.forEach(f -> {
            BigDecimal novoSalario = f.getSalario().multiply(fator).setScale(2, RoundingMode.HALF_UP);
            f.setSalario(novoSalario);
        });
    }

    public Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> lista) {
        return lista.stream().collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    public List<Funcionario> filtrarAniversariantes(List<Funcionario> lista, int... meses) {
        Set<Integer> mesesSet = Arrays.stream(meses).boxed().collect(Collectors.toSet());
        return lista.stream().filter(f -> mesesSet.contains(f.getDataNascimento().getMonthValue())).collect(Collectors.toList());
    }

    public Optional<Funcionario> encontrarMaisVelho(List<Funcionario> lista) {
        return lista.stream().min(Comparator.comparing(Funcionario::getDataNascimento));
    }

    public BigDecimal calcularSomaSalarios(List<Funcionario> lista) {
        return lista.stream().map(Funcionario::getSalario).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}