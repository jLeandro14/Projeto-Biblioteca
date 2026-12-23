package com.Leandro.ProjetoBiblioteca.Model;

import com.Leandro.ProjetoBiblioteca.Exception.ErroDocumentoInvalido;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Column(unique = true)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false, length = 11)
    private String cpf;

    @Column
    private String nome;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "endereco_id")
    private Endereco endereco;

    @Column(name = "dataNascimento")
    private LocalDate dataNascimento;

    protected Cliente(){}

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
