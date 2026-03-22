package Gerenciamento.Clientes.Repository;

import Gerenciamento.Clientes.Models.ClienteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {
}
