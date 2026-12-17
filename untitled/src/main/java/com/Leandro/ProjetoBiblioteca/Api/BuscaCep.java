package com.Leandro.ProjetoBiblioteca.Api;

import com.Leandro.ProjetoBiblioteca.Model.Endereco;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BuscaCep {

    private final Gson gson = new Gson();
    private static final HttpClient client = HttpClient.newHttpClient();
    private static final String URL_BASE = "https://viacep.com.br/ws/%s/json/";

    public Endereco bucarCep(String cep){

        String url = String.format(URL_BASE, cep);
        URI uri = URI.create(url);

        try {

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(uri)
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return gson.fromJson(response.body() ,Endereco.class);

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


}
