package com.Leandro.ProjetoBiblioteca.Model;

import com.Leandro.ProjetoBiblioteca.Exception.ErroDocumentoInvalido;

import java.time.LocalDate;

public class Cliente {

    private int id;
    private String nome;
    private Endereco endereco;
    private String cpf;
    private LocalDate dataNascimento;

    public Cliente(String nome, Endereco endereco, String cpf, LocalDate dataNascimento) {
        this.nome = nome;
        this.endereco = endereco;
        if (cpf == null || !cpf.matches("\\d{11}")) {
            throw new ErroDocumentoInvalido("Documento inválido");
        }
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
