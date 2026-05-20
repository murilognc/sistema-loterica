public class JogoInvalidoException extends Exception {

    private String mensagem;

    public JogoInvalidoException(String mensagem) {
        super(mensagem);
        this.mensagem = mensagem;
    }

    public String getMensagem() {
        return mensagem;
    }
}