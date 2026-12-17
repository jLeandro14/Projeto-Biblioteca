package com.Leandro.ProjetoBiblioteca.Exception;

public class ErroDuplicidade extends RuntimeException {
    public ErroDuplicidade() {
        super("Duplicidade, por favor, verifique o cadastro.");
    }
}
