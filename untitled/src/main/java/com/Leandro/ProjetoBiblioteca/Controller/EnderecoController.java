package com.Leandro.ProjetoBiblioteca.Controller;

import com.Leandro.ProjetoBiblioteca.Service.EnderecoService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EnderecoController {

    EnderecoService endereco;

    public EnderecoController(EnderecoService endereco) {
        this.endereco = endereco;
    }

}
