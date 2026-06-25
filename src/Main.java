import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Funcionario f1 = new Funcionario("Ana", 1980, 2500, true, 24);
        Funcionario f2 = new Funcionario("Bruno", 1978, 3200, true, 30);
        Funcionario f3 = new Funcionario("Carlos", 1982, 2800, true, 23);
        Funcionario f4 = new Funcionario("Diana", 1998, 1800, true, 22);
        Funcionario f5 = new Funcionario("Eduardo", 2001, 5000, true, 21);

        Empresa e1 = new Empresa("Empresa A", Arrays.asList(f1, f2));
        Empresa e2 = new Empresa("Empresa B", Arrays.asList(f3, f4, f5));

        List<Empresa> empresas = Arrays.asList(e1, e2);

        System.out.println("1 - Funcionários filtrados:");
        StreamUtils.filtrarFuncionarios(empresas)
                .forEach(System.out::println);

        System.out.println("\n2 - Soma dos pares:");
        System.out.println(StreamUtils.somarPares(Arrays.asList(1,2,3,4,5,6,7,8)));

        System.out.println("\n3 - Top 30 salários CLT < 25:");
        StreamUtils.top30Salarios(empresas)
                .forEach(System.out::println);
    }
}