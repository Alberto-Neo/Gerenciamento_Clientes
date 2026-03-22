package Gerenciamento.Clientes.Service;

import Gerenciamento.Clientes.Models.ClienteModel;
import Gerenciamento.Clientes.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteModel> Listar() {
        return clienteRepository.findAll();
    }

    public ClienteModel salvar(ClienteModel clienteModel){
        return clienteRepository.save(clienteModel);
    }

    public void deletarLivro(Long id){
        clienteRepository.deleteById(id);
    }

    public ClienteModel buscar(Long id){
        return clienteRepository.findById(id).get();
    }

}
