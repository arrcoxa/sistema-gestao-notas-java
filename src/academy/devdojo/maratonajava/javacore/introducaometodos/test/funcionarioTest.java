package academy.devdojo.maratonajava.javacore.introducaometodos.test;

import academy.devdojo.maratonajava.javacore.introducaometodos.dominio.Funcionario;

public class funcionarioTest {
    public static void main(String[] args) {

        Funcionario funcionario = new Funcionario();
        funcionario.nome = "Joaquim";
        funcionario.idade=40;
        funcionario.salarios=new float[]{1000, 1500, 2000};

        funcionario.imprimirDados();
        funcionario.mediaSalarios();

    }
}
