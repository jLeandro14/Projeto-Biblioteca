package com.Leandro.ProjetoBiblioteca;

import com.Leandro.ProjetoBiblioteca.Exception.ErroDuplicidade;
import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.Proxy;

@RestControllerAdvice
public class TratamentoErros {

@ExceptionHandler(ErroValorNaoEncontrado.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String tratarErroValorNaoEncontrado(ErroValorNaoEncontrado erro){
        return erro.getMessage();
}

@ExceptionHandler(ErroDuplicidade.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String tratarErroDuplicidade(ErroDuplicidade  duplicidade){
        return duplicidade.getMessage();
}
}
