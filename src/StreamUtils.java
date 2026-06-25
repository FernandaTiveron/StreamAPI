import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StreamUtils {

    // 1) Filtrar funcionários (1975–1985 e salário <= 3000)
    public static List<Funcionario> filtrarFuncionarios(List<Empresa> empresas) {

        return empresas.stream()
                .flatMap(emp -> emp.getFuncionarios().stream())
                .filter(f -> f.getAnoNascimento() >= 1975 && f.getAnoNascimento() <= 1985)
                .filter(f -> f.getSalario() <= 3000)
                .collect(Collectors.toList());
    }

    // 2) Soma de números pares
    public static int somarPares(List<Integer> numeros) {

        return numeros.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    // 3) Top 30 maiores salários CLT < 25 anos
    public static List<Funcionario> top30Salarios(List<Empresa> empresas) {

        return empresas.stream()
                .flatMap(e -> e.getFuncionarios().stream())
                .filter(Funcionario::isClt)
                .filter(f -> f.getIdade() < 25)
                .sorted(Comparator.comparingDouble(Funcionario::getSalario).reversed())
                .limit(30)
                .collect(Collectors.toList());
    }
}