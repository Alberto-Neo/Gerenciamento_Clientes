package Gerenciamento.Clientes.Models;

import jakarta.persistence.*;

@Entity(name = "cliente")
@Table(name = "tb_cliente")
public class ClienteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "c_nome")
    private String nome;

    @Column(name = "c_email")
    private String email;

    @Column(name = "c_telefone")
    private String telefone;
}
