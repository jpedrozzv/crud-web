package com.programacao.web.fatec.api_fatec.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /* 
    Caso queira que o nome da coluna seja outro use @Column
    @Id
    @Column(name="codigo")
    private Long id; 
    Essa propriedade nullable faz com que acoluna do BD não possa ser nula*/
    @Column(nullable = false, length = 60)
    private String nome;
    @Column(nullable = false, length = 60)
    private String endereco;
    
    public Cliente() {
        
    }

    public Cliente(Long cod, String nome, String endereco) {
      this.id = cod;
      this.nome = nome;
      this.endereco = endereco;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
