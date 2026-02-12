# 🎓 Sistema de Gestão de Notas - Java Professional

Este projeto foi desenvolvido por **Álvaro** para demonstrar competências em Java voltadas para o desenvolvimento de software robusto. O sistema gerencia o cadastro de alunos, realiza o cálculo de médias e garante a integridade dos dados através de validações e persistência em arquivo.

## 🚀 Funcionalidades Principais
* **Cadastro Dinâmico:** Entrada de nome e notas de múltiplos alunos.
* **Resiliência e Tratamento de Erros:** Utilização de blocos `try-catch` para impedir que o sistema trave caso o usuário digite letras ou caracteres inválidos no lugar das notas.
* **Validação de Regras de Negócio:** Notas restritas ao intervalo de 0 a 10.
* **Cálculo de Média e Status:** Processamento automático para definir Aprovação/Reprovação (Média 6.0).
* **Persistência em Arquivo (I/O):** Os dados são exportados automaticamente para um arquivo `alunos.csv`, facilitando a auditoria e integração com outras ferramentas como Excel.
* **Relatórios Formatados:** Saída profissional no console com alinhamento tabular via `printf`.

## 🛠️ Tecnologias e Conceitos Aplicados
* **Linguagem:** Java 17/21.
* **Paradigma:** Orientação a Objetos (Classes de Domínio e de Serviço).
* **Gestão de Dependências:** Maven.
* **Tratamento de Exceções:** `NumberFormatException`.
* **Fluxo de Dados:** `FileWriter` e `PrintWriter` com `try-with-resources`.

## 📂 Como Usar
1. Importe o projeto no **IntelliJ IDEA**.
2. Execute a classe `alunoTest`.
3. Siga as instruções no console. Caso digite algo inválido, o sistema fornecerá um aviso amigável sem fechar.
4. Digite `fim` no nome do aluno para encerrar e gerar o relatório final.
5. Verifique o arquivo `alunos.csv` gerado na raiz do projeto para ver os dados salvos.

---
*Projeto desenvolvido para fins de portfólio e demonstração técnica.*