package Exercicio03;

public class Main {
    public static void main(String[] args) {
        Departamento ti = new Departamento("TI");
        Departamento rh = new Departamento("RH");

        Funcionario f1 = new Funcionario("Alice", 5000.0, ti);
        Funcionario f2 = new Funcionario("Bob", 4500.0, rh);
        Funcionario f3 = new Funcionario("Carlos", 6000.0, ti);

        ti.adicionarFuncionario(f1);
        rh.adicionarFuncionario(f2);
        ti.adicionarFuncionario(f3);

        ti.listarFuncionarios();
        rh.listarFuncionarios();
    }
}
