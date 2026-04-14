package projedata.application;

import projedata.domain.Funcionario;
import projedata.service.FuncionarioService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {

    //constantes para não usar magic numbers e não repetir valores
    private static final BigDecimal FATOR_AUMENTO = new BigDecimal("1.10");
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final NumberFormat FORMATADOR_SALARIO = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    static {FORMATADOR_SALARIO.setMinimumFractionDigits(2);}

    public static void main(String[] args) {
        FuncionarioService service = new FuncionarioService();
        List<Funcionario> funcionarios = inicializarDados();

        //remover João
        funcionarios.removeIf(f -> f.getNome().equals("João"));

        //imprimir todos os funcionários
        System.out.println("Lista de funcionários");
        imprimirLista(funcionarios);

        //aplicar aumento de 10%
        service.aplicarAumento(funcionarios, FATOR_AUMENTO);

        //agrupar por função e imprimir
        System.out.println("\nFuncionários agrupados por função");
        Map<String, List<Funcionario>> agrupados = service.agruparPorFuncao(funcionarios);
        agrupados.forEach((funcao, lista) -> {
            System.out.println("Função: " + funcao);
            lista.forEach(f -> System.out.println(f.getNome()));
        });

        //aniversariantes meses 10 ou 12
        System.out.println("\nAniversariantes dos meses 10 ou 12");
        List<Funcionario> aniversariantes = service.filtrarAniversariantes(funcionarios, 10, 12);
        aniversariantes.forEach(f -> System.out.println(
                f.getNome() + " - " + f.getDataNascimento().format(FORMATADOR_DATA)
        ));

        //funcionário mais velho
        System.out.println("\nFuncionário mais velho");
        service.encontrarMaisVelho(funcionarios).ifPresent(f -> {
            int idade = Period.between(f.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("Nome: " + f.getNome() + " | Idade: " + idade + " anos");
        });

        //lista em ordem alfabética
        System.out.println("\nLista de funcionários em ordem alfabética");
        //copiar para não alterar a ordem da lista original
        List<Funcionario> ordemAlfabetica = new ArrayList<>(funcionarios);
        ordemAlfabetica.sort(Comparator.comparing(Funcionario::getNome));
        imprimirLista(ordemAlfabetica);

        //soma total dos salários
        System.out.println("\nSoma total dos salários");
        BigDecimal total = service.calcularSomaSalarios(funcionarios);
        System.out.println("Total: " + FORMATADOR_SALARIO.format(total));

        //salários mínimos
        System.out.println("\nQuantos salários mínimos cada um recebe");
        funcionarios.forEach(f -> {
            BigDecimal qtd = f.getSalario().divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + " ganha " + qtd + " salários mínimos.");
        });
    }

    private static void imprimirLista(List<Funcionario> funcionarios) {
        funcionarios.forEach(f -> System.out.println(
                "Nome: " + f.getNome() + " | Data: " + f.getDataNascimento().format(FORMATADOR_DATA) + " | Salário: " + FORMATADOR_SALARIO.format(f.getSalario()) + " | Função: " + f.getFuncao()
        ));
    }

    private static List<Funcionario> inicializarDados() {
        return new ArrayList<>(Arrays.asList(
                new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"),
                new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"),
                new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"),
                new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"),
                new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"),
                new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"),
                new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"),
                new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"),
                new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"),
                new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente")
        ));
    }
}