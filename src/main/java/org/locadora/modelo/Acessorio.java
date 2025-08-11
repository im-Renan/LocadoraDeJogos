package org.locadora.modelo;

import jakarta.persistence.*;
import java.util.Objects;

/**
 * Representa um acessório associado a um console na locadora.
 *
 * Essa classe é uma entidade JPA que será mapeada para uma tabela no banco de dados.
 */
@Entity
public class Acessorio implements EntidadeBase {

    /**
     * Identificador único do acessório.
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Nome do acessório.
     */
    private String nome;

    /**
     * Console ao qual o acessório pertence.
     * Relacionamento muitos-para-um com a entidade Console.
     */
    @ManyToOne
    @JoinColumn(name = "console_id")
    private Console console;

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Acessorio() {}

    /**
     * Construtor com parâmetros para facilitar a criação de objetos Acessorio.
     *
     * @param nome o nome do acessório
     * @param console o console ao qual o acessório pertence
     */
    public Acessorio(String nome, Console console) {
        this.nome = nome;
        this.console = console;
    }

    // --- Getters e Setters ---

    /**
     * Retorna o ID do acessório.
     *
     * @return o identificador do acessório
     */
    public Integer getId() { return id; }

    /**
     * Retorna o nome do acessório.
     *
     * @return o nome
     */
    public String getNome() { return nome; }

    /**
     * Define o nome do acessório.
     *
     * @param nome o novo nome do acessório
     */
    public void setNome(String nome) { this.nome = nome; }

    /**
     * Retorna o console associado a este acessório.
     *
     * @return o console
     */
    public Console getConsole() { return console; }

    /**
     * Define o console associado a este acessório.
     *
     * @param console o novo console
     */
    public void setConsole(Console console) { this.console = console; }

    // --- equals() e hashCode() ---

    /**
     * Compara este acessório com outro objeto para verificar igualdade.
     * Dois acessórios são considerados iguais se tiverem o mesmo ID.
     *
     * @param o o objeto a ser comparado
     * @return true se os objetos forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Acessorio acessorio = (Acessorio) o;
        return Objects.equals(id, acessorio.id);
    }

    /**
     * Retorna o hash code baseado no ID do acessório.
     *
     * @return o valor do hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
