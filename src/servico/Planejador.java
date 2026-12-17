package servico;

import modelo.Materia;

import java.util.ArrayList;
import java.util.List;

public class Planejador {
    private List<Materia> materias = new ArrayList<>();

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
            System.out.println(m.getNome());
            System.out.println(m.getMetaSemanal());
        }
    }

    public void alterarMeta(String nome, int novaMeta){
        for (Materia m : materias){
            if (m.getNome().equalsIgnoreCase(nome)){
                m.setMetaSemanal(novaMeta);
                return;
            }
        }
        throw new IllegalArgumentException("Matéria não encontrada.");
    }
}