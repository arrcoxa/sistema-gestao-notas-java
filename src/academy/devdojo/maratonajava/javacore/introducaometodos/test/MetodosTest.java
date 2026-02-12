package academy.devdojo.maratonajava.javacore.introducaometodos.test;

import academy.devdojo.maratonajava.javacore.introducaometodos.dominio.Metodos;

public class MetodosTest {
    public static void main(String[] args) {
        Metodos metodo = new Metodos();
        metodo.somarDoisNumeros();

        metodo.multiplicarDoisNumeros(2,2);

        double result = metodo.dividirDoisNumeros(2,0);
        System.out.println(result);

    }
}
