public class Funcionario {

    private String nome;
    private int anoNascimento;
    private double salario;
    private boolean clt;
    private int idade;

    public Funcionario(String nome, int anoNascimento, double salario, boolean clt, int idade) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
        this.salario = salario;
        this.clt = clt;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public double getSalario() {
        return salario;
    }

    public boolean isClt() {
        return clt;
    }

    public int getIdade() {
        return idade;
    }

    @Override
    public String toString() {
        return nome + " | " + anoNascimento + " | R$ " + salario + " | CLT: " + clt + " | idade: " + idade;
    }
}