package modelo;

import servico.Planejador;

import java.time.LocalDateTime;

public class SessaoEstudo{
    private final LocalDateTime inicio;
    private final Materia materiaSessao;
    private final int duracaoMinutos;

    public SessaoEstudo(LocalDateTime inicio, Materia materiaSessao, int duracaoMinutos){
        validaMateria(materiaSessao);
        validarDuracao(duracaoMinutos);
        validarInicio(inicio);

        this.inicio = inicio;
        this.materiaSessao = materiaSessao;
        this.duracaoMinutos = duracaoMinutos;
    }

    private void validaMateria(Materia materia){
        if (materia == null){
            throw new IllegalArgumentException("Matéria deve conter valor.");
        }
    }

    private void validarInicio(LocalDateTime inicio){
        if (inicio == null){
            throw new IllegalArgumentException("Início deve conter valor.");
        }
    }

    private void validarDuracao(int duracaoMinutos){
        if (duracaoMinutos <= 0){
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