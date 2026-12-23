package com.Leandro.ProjetoBiblioteca.Service;

import com.Leandro.ProjetoBiblioteca.Exception.ErroDuplicidade;
import com.Leandro.ProjetoBiblioteca.Exception.ErroValorNaoEncontrado;
import com.Leandro.ProjetoBiblioteca.Model.Cliente;
import com.Leandro.ProjetoBiblioteca.Model.Endereco;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryJpaCliente;
import com.Leandro.ProjetoBiblioteca.Repository.RepositoryJpaEndereco;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ClienteService {

//    private RepositoryEndereco repositoryEndereco = new RepositoryEndereco();
    private final RepositoryJpaEndereco jpaEndereco;
    private final EnderecoService enderecoService;
    private final RepositoryJpaCliente jpaCliente;

    public ClienteService(RepositoryJpaCliente jpaCliente, EnderecoService enderecoService, RepositoryJpaEndereco jpaEndereco) {
        this.jpaCliente = jpaCliente;
        this.enderecoService = enderecoService;
        this.jpaEndereco = jpaEndereco;
    }


    //  ADICIONAR CLIENTE COM VALIDAÇÃO DE CPF DUPLICADO

    public Cliente adicionarCliente(Cliente cliente) {
//        Map<Integer, Cliente> clientes = repositoryCliente.carregar();
//
//        boolean duplicado = clientes.values().stream()
//                .anyMatch(c -> c.getCpf().equalsIgnoreCase(cpf));
//
//    if (duplicado){
//        throw new ErroDuplicidade();
//        }
//        boolean existe = repositoryCliente.bucarCpf(cliente.getCpf());
//        if (existe) {
//            throw new ErroDuplicidade();
//        }
//
//    int id = repositoryCliente.gerarID();
//    cliente.setId(id);
//    clientes.put(id, cliente);

        // METODO DE SALVAR USANDO SPRING JPA

        if (jpaCliente.existsByCpf(cliente.getCpf())){
            throw new ErroDuplicidade();
        }

        return jpaCliente.save(cliente);
    }

    //  REMOVER CLIENTE A PARTIR DO ID

    public void removerCliente(int id) {
//        boolean removeu = repositoryCliente.deletar(id);
//        if (!removeu){
//            throw new ErroValorNaoEncontrado("Id invalido");
//        }
        jpaCliente.findById(id).orElseThrow(() ->
                new ErroValorNaoEncontrado("Id não localizado, verifique id"));

        jpaCliente.deleteById(id);

    }

    //  LISTAR CLIENTES

    public List<Cliente> listarClientes() {
//        return repositoryCliente.listar();

        return jpaCliente.findAll();
    }

    // ATUALIZAR ENDERECO

    public Cliente atualizarEndereco(int id, String cep, String numero, String complemento) {

//        Cliente cliente = repositoryCliente.buscarPorId(id);
//
//        if (cliente == null) {
//            throw new RuntimeException("Cliente não encontrado.");
//        }
//

        Cliente cliente = jpaCliente.findById(id).orElseThrow(() ->
                new ErroValorNaoEncontrado("Id não localizado, verifique id"));

        Endereco endereco = cliente.getEndereco();

        Endereco endereco1 = enderecoService.atualizarCep(cep);

        endereco.setCep(cep);
        endereco.setLogradouro(endereco1.getLogradouro());
        endereco.setBairro(endereco1.getBairro());
        endereco.setLocalidade(endereco1.getLocalidade());
        endereco.setNumero(numero);
        endereco.setComplemento(complemento);
        System.out.println(endereco);

        enderecoService.atualizarEndereco(endereco);

        return cliente;

    }

    public Cliente buscarId(int id) {
//        Cliente cliente = repositoryCliente.buscarPorId(id);
//
//        if (cliente == null) {
//            throw new ErroValorNaoEncontrado("Id inexistente");
//        }
//        return cliente;
//    }

        return jpaCliente.findById(id).orElseThrow(() ->
                new ErroValorNaoEncontrado("Id não localizado, verifique id"));

    }
}
