package academy.devdojo.maratonajava.javacore.introducaometodos.dominio;

public class Metodos {

    public void somarDoisNumeros(){
        System.out.println("10 + 10 = 20");
    }

    public void multiplicarDoisNumeros(int num1, int num2){
        System.out.println(num1*num2);
    }

    public double dividirDoisNumeros(double num1, double num2){
        if(num1 == 0 || num2 == 0){
            System.out.println("não existe divisão por 0");
        }

        return num1/num2;
    }

}
