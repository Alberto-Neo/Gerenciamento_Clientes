package Gerenciamento.Clientes.Controller;

import Gerenciamento.Clientes.Models.ClienteModel;
import Gerenciamento.Clientes.Service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Clientes")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<ClienteModel> Listar() {
        return clienteService.Listar();
    }

    @PostMapping
    public ClienteModel criar(@RequestBody ClienteModel livroModel) {
        return clienteService.criar(livroModel);
    }

    @GetMapping("/{id}")
    public ClienteModel buscar(@PathVariable Long id) {
        return clienteService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        clienteService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

}
