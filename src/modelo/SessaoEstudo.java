package modelo;

import servico.Planejador;

import java.time.LocalDateTime;

public class SessaoEstudo{
    private LocalDateTime inicio;
    private Materia materiaSessao;
    private int duracaoMinutos;

    public SessaoEstudo(LocalDateTime inicio, Materia materiaSessao, int duracaoMinutos){
        this.inicio = inicio;
        this.materiaSessao = materiaSessao;
        this.duracaoMinutos = duracaoMinutos;
    }

    public void validaMateria(Materia materia){
        if (materia == null){
            throw new IllegalArgumentException("Matéria deve conter valor.");
        }
    }

    public void validarInicio(LocalDateTime inicio){
        if (inicio == null){
            throw new IllegalArgumentException("Início deve conter valor.");
        }
    }

    public void validarDuracao(int duracaoMinutos){
        if (duracaoMinutos == 0 || duracaoMinutos < 0){
            throw new IllegalArgumentException("Duracao deve conter valor maior que 0.");
        }
    }

    public LocalDateTime getInicio(){
        return inicio;
    }

    public int getDuracaoMinutos(){
        return duracaoMinutos;
    }

    public Materia getMateriaSessao(){
        return materiaSessao;
    }

}