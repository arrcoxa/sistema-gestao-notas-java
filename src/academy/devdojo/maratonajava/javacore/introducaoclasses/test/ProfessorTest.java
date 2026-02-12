package academy.devdojo.maratonajava.javacore.introducaoclasses.test;

import academy.devdojo.maratonajava.javacore.introducaoclasses.dominio.Professor;

public class ProfessorTest {
    public static void main(String[] args) {

        Professor professor = new Professor();
        professor.nome="Mestre Lingua";
        professor.idade=150;
        professor.sexo='M';

        System.out.println(professor.nome+", "+professor.idade+", "+professor.sexo);
    }
}
