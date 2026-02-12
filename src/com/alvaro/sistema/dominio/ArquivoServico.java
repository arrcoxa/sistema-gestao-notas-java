package com.alvaro.sistema.dominio;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ArquivoServico {

    public static void salvarAlunos(List<Aluno> alunos) {
        // Criamos o arquivo "alunos.csv"
        try (FileWriter fw = new FileWriter("alunos.csv");
             PrintWriter pw = new PrintWriter(fw)) {

            // Cabeçalho do arquivo
            pw.println("Nome;Nota1;Nota2;Media;Status");

            // Gravando cada aluno
            for (Aluno a : alunos) {
                pw.printf("%s;%.2f;%.2f;%.2f;%s%n",
                        a.getNome(), a.getNota1(), a.getNota2(),
                        a.calcularMedia(), a.getStatus());
            }

            System.out.println("\nDados gravados com sucesso em 'alunos.csv'!");

        } catch (IOException e) {
            System.err.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }
}
