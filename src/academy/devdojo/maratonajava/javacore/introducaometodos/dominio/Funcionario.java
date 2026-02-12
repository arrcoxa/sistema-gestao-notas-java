package academy.devdojo.maratonajava.javacore.introducaometodos.dominio;

public class Funcionario {

    public String nome;
    public int idade;
    public float [] salarios;

    public void imprimirDados(){

        System.out.println(this.nome);
        System.out.println(this.idade);
        for (float salario: salarios){
            System.out.println(salario + " ");
        }
    }
    public void mediaSalarios(){
        float media = 0;
        for(float salario: salarios){
            media += salario;
        }
        media /= salarios.length;
        System.out.println(" media salarial "+media);
    }


}
