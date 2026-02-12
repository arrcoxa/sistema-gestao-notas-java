package academy.devdojo.maratonajava.javacore.introducaometodos.test;

import academy.devdojo.maratonajava.javacore.introducaometodos.dominio.Pessoa;

public class pessoaTest {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
       /*
        pessoa.nome="João do caminhão";
        pessoa.idade=40;
        */
        pessoa.setNome("João do Caminhão");
        pessoa.setIdade(40);
        // pessoa.imprimeDados();

        System.out.println(pessoa.getNome());
        System.out.println(pessoa.getIdade());

    }
}
