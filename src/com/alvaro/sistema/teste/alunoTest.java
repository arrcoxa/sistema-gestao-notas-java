package com.alvaro.sistema.teste;


import com.alvaro.sistema.dominio.Aluno;
import com.alvaro.sistema.dominio.ArquivoServico;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class alunoTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Aluno> listaAlunos = new ArrayList<>();

        System.out.println("--- Sistema de Notas Álvaro ---");

        while (true) {
            System.out.print("Digite o nome do aluno (ou 'fim' para sair): ");
            String nome = scanner.nextLine();
            if (nome.equalsIgnoreCase("fim"))
                break;



            float n1;
            while (true) {
                System.out.print("Digite a nota 1 (0 a 10): ");
                try {
                    n1 = Float.parseFloat(scanner.nextLine());
                    if (n1 >= 0 && n1 <= 10) break;
                    System.out.println("⚠️ Erro: A nota deve estar entre 0 e 10!");
                } catch (NumberFormatException e) {
                    System.out.println("❌ Erro: Por favor, digite apenas números (use ponto para decimais).");
                }
            }

            float n2;
            while (true) {
                System.out.print("Digite a nota 2 (0 a 10): ");
                try {
                    n2 = Float.parseFloat(scanner.nextLine());
                    if (n2 >= 0 && n2 <= 10) break;
                    System.out.println("⚠️ Erro: A nota deve estar entre 0 e 10!");
                } catch (NumberFormatException e) {
                    System.out.println("❌ Erro: Por favor, digite apenas números.");
                }
            }

                listaAlunos.add(new Aluno(nome, n1, n2));
            }


            System.out.println("\n--- RELATÓRIO FINAL ---");
            for (Aluno a : listaAlunos) {
                System.out.printf("%-15s | Média: %5.2f | Status: %s%n",
                        a.getNome(), a.calcularMedia(), a.getStatus());
            }
        ArquivoServico.salvarAlunos(listaAlunos);
        scanner.close();

        }



    }

