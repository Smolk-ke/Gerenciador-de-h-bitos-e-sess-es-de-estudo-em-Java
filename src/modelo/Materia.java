package modelo;

import servico.Planejador;

public class Materia {
    private String nome;
    private int metaSemanal;

    public Materia(String nome, int metaSemanal){
        if (nome == null || nome.isBlank()){
            throw new NomeVazioException("O nome da matéria não pode ser vazio.");
        }
        validarMeta(metaSemanal);

        this.nome = nome;
        this.metaSemanal = metaSemanal;
    }

    private void validarMeta(int meta){
        if (meta < 0){
            throw new IllegalArgumentException("A meta não pode ser negativa.");
        }
    }

    public String getNome(){
        return nome;
    }

    public int getMetaSemanal(){
        return metaSemanal;
    }

    public void setMetaSemanal(int meta){
        validarMeta(meta);
        metaSemanal = meta;
    }
}