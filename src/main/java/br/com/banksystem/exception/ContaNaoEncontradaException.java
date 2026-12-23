package br.com.banksystem.exception;

public class ContaNaoEncontradaException extends ValidacaoException {

    public ContaNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}