package org.locadora.modelo;

import jakarta.persistence.*;
import java.util.Objects;

@Entity // Informa ao JPA que essa classe é uma entidade e será mapeada para uma tabela no banco
public class Plataforma implements EntidadeBase {

    @Id // Define o campo 'id' como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Geração automática do ID pelo banco (auto-incremento)
    private Integer id;

    private String nome; // Nome da plataforma (ex: PC, PlayStation, Xbox...)

    // Construtor vazio obrigatório para o JPA funcionar corretamente
    public Plataforma() {}

    // Construtor que permite instanciar uma plataforma com nome direto
    public Plataforma(String nome) {
        this.nome = nome;
    }

    // Getter do ID (vem da interface EntidadeBase)
    public Integer getId() {
        return id;
    }

    // Getter do nome
    public String getNome() {
        return nome;
    }

    // Setter do nome
    public void setNome(String nome) {
        this.nome = nome;
    }

    // --- equals() e hashCode() são necessários para comparar corretamente objetos da entidade ---

    @Override
    public boolean equals(Object o) {
        // Se for o mesmo objeto na memória, retorna true
        if (this == o) return true;

        // Se o objeto for nulo ou de outra classe, retorna false
        if (o == null || getClass() != o.getClass()) return false;

        // Faz o cast e compara os IDs
        Plataforma that = (Plataforma) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        // Gera hash baseado apenas no ID
        return Objects.hash(id);
    }
}
