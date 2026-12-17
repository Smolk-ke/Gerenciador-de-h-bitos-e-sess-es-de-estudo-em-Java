package app;

import modelo.Materia;
import servico.Cronometro;
import servico.Planejador;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MenuTerminal {
    private Planejador planejador = new Planejador();
    private Cronometro cronometro = new Cronometro();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        String opcao = "";

        while (!opcao.equals("0")) {
            System.out.println("1 - Cadastrar matéria");
            System.out.println("2 - Listar matérias");
            System.out.println("3 - Alterar meta semanal");
            System.out.println("4 - Registrar estudo");
            System.out.println("5 - Listar estudos");
            System.out.println("6 - Estudar com cronômetro");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    cadastrar();
                    break;

                case "2":
                    planejador.listarMaterias();
                    break;

                case "3":
                    alterarMeta();
                    break;

                case "4":
                    registrarEstudos();
                    break;

                case "5":
                    planejador.listarSessoes();
                    break;

                case "6":
                    estudarComCronometro();
                    break;

                case "0":
                    System.out.println("Encerrando o programa");
                    break;

                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }
    }

    private void cadastrar() {
        String nome;
        int meta;

        System.out.print("Informe a matéria: ");
        nome = sc.nextLine();
        System.out.printf("Informe a meta semanal da matéria %s: ", nome);
        try {
            meta = Integer.parseInt(sc.nextLine());
            planejador.cadastrarMateria(nome, meta);
        } catch (NumberFormatException e) {
            System.out.println("A meta precisa ser um número inteiro.");
        } catch (IllegalArgumentException e) {
            System.out.println("Recusou: " + e.getMessage());
        }
    }

    private void alterarMeta() {
        System.out.print("Informe a matéria: ");
        String nomeMateria = sc.nextLine();
        System.out.print("Informe a nova meta: ");
        try {
            int novaMeta = Integer.parseInt(sc.nextLine());
            planejador.alterarMeta(nomeMateria, novaMeta);
        } catch (NumberFormatException e) {
            System.out.println("A meta precisa ser um número inteiro.");
        } catch (IllegalArgumentException e) {
            System.out.println("Recusou: " + e.getMessage());
        }
    }

    private void registrarEstudos() {
        System.out.print("Informe a matéria estudada: ");
        String materia = sc.nextLine();
        System.out.print("Informe a duração, em minutos, da sessão de estudos: ");

        try {
            int duracao = Integer.parseInt(sc.nextLine());
            planejador.registrarSessao(materia, LocalDateTime.now(), duracao);
        } catch (NumberFormatException e) {
            System.out.println("A meta precisa ser um número inteiro.");
        } catch (IllegalArgumentException e) {
            System.out.println("Recusou: " + e.getMessage());
        }

    }

    private void estudarComCronometro(){
        System.out.print("Informe a matéria: ");
        String materia = sc.nextLine();

        try {
            planejador.buscarMateria(materia);
            cronometro.iniciar();
            System.out.print("Estudando! Aperte Enter pra parar. ");
            sc.nextLine();
            int duracao = cronometro.calcularMinutos();
            planejador.registrarSessao(materia, cronometro.getInicio(), duracao);
        } catch (IllegalArgumentException e){
            System.out.println("Recusou: " + e.getMessage());
        }
    }
}