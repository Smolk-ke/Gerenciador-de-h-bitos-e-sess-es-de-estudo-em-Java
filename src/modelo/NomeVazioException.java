package modelo;

public class NomeVazioException extends IllegalArgumentException {
    public NomeVazioException(String mensagem){
        super(mensagem);
    }
}