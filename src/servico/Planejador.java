package servico;

import modelo.Materia;
import modelo.SessaoEstudo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Planejador {
    private List<Materia> materias = new ArrayList<>();
    private List<SessaoEstudo> sessoes = new ArrayList<>();

    public void cadastrarMateria(String nome, int metaSemanal){
        for (Materia mat : materias){
            if (mat.getNome().equalsIgnoreCase(nome)){
                throw new IllegalArgumentException("Matéria já existente.");
            }
        }
        Materia m = new Materia(nome, metaSemanal);
        materias.add(m);
    }

    public void listarMaterias(){
        for (Materia m : materias){
            System.out.println("Matéria" + m.getNome());
            System.out.println("Meta semanal: " + m.getMetaSemanal());
            System.out.println("=======================================");
        }
    }

    public void alterarMeta(String nome, int novaMeta){
        Materia m = buscarMateria(nome);
        m.setMetaSemanal(novaMeta);
    }

    public Materia buscarMateria(String nome){
        for(Materia m : materias){
            if (m.getNome().equalsIgnoreCase(nome)){
            return m;
            }
        }
        throw new IllegalArgumentException("Matéria não encontrada.");
    }

    public void registrarSessao(String nomeMateria, LocalDateTime inicio, int duracaoMinutos){
        Materia materiaSalvar = buscarMateria(nomeMateria);
        sessoes.add(new SessaoEstudo(inicio, materiaSalvar, duracaoMinutos));
    }

    public void listarSessoes(){
        for (SessaoEstudo s : sessoes){
            System.out.println("Materia: " + s.getMateriaSessao().getNome());
            System.out.println("Início: " + s.getInicio());
            System.out.println("Duração: " + s.getDuracaoMinutos());
            System.out.println("=======================================");
        }
    }

    public int somarMinutos(String nomeMateria){
        int total = 0;
        for(SessaoEstudo s : sessoes){
            if (s.getMateriaSessao().getNome().equalsIgnoreCase(nomeMateria)){
                total += s.getDuracaoMinutos();
            }
        }
        return total;
    }
}