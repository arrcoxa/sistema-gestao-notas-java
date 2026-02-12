package academy.devdojo.maratonajava.introducao;

public class Operadores {
    public static void main(String[] args) {
        /*
        int contador=0;
        System.out.println(contador++);
        System.out.println(contador);
        */

        int n1=20;
        int n2=10;

        int soma = n1+n2;
        int sub = n1-n2;
        int mult = n1*n2;
        float div = n1/n2;
        int res = n1%n2;

        System.out.println("O resultado da soma entre os 2 números informados é: "+soma);
        System.out.println("O resultado da subtração entre os 2 números informados é: "+sub);
        System.out.println("O resultado da multiplicação entre os 2 números informados é: "+mult);
        System.out.println("O resultado da divisão entre os 2 números informados é: "+div);
        System.out.println("O resultado do resto entre os 2 números informados é: "+res);

    }

}
