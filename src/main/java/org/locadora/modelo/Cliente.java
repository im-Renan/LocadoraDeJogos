package org.locadora.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa um cliente do sistema de locadora.
 *
 * Essa entidade contém informações pessoais do cliente, além de relacionamentos
 * com locações e utilizações de consoles.
 */
@Entity
public class Cliente implements EntidadeBase {

    /**
     * Identificador único do cliente.
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Nome do cliente.
     */
    private String nome;

    /**
     * E-mail do cliente.
     */
    private String email;

    /**
     * Telefone de contato do cliente.
     */
    private String telefone;

    /**
     * Senha de acesso do cliente.
     */
    private String senha;

    /**
     * Lista de locações realizadas pelo cliente.
     * Relacionamento um-para-muitos com a entidade Locacao.
     */
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Locacao> locacoes = new ArrayList<>();

    /**
     * Lista de utilizações de console feitas pelo cliente.
     * Relacionamento um-para-muitos com a entidade UtilizacaoDoConsolePeloCliente.
     */
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<UtilizacaoDoConsolePeloCliente> utilizacoes = new ArrayList<>();

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Cliente() {}

    /**
     * Construtor com parâmetros para criação de um cliente.
     *
     * @param nome o nome do cliente
     * @param email o e-mail do cliente
     * @param telefone o telefone de contato
     * @param senha a senha de acesso
     */
    public Cliente(String nome, String email, String telefone, String senha) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
    }

    /**
     * Retorna o ID do cliente.
     *
     * @return o identificador do cliente
     */
    public Integer getId() { return id; }

    /**
     * Retorna o nome do cliente.
     *
     * @return o nome
     */
    public String getNome() { return nome; }

    /**
     * Define o nome do cliente.
     *
     * @param nome o novo nome
     */
    public void setNome(String nome) { this.nome = nome; }

    /**
     * Retorna o e-mail do cliente.
     *
     * @return o e-mail
     */
    public String getEmail() { return email; }

    /**
     * Define o e-mail do cliente.
     *
     * @param email o novo e-mail
     */
    public void setEmail(String email) { this.email = email; }

    /**
     * Retorna o telefone do cliente.
     *
     * @return o telefone
     */
    public String getTelefone() { return telefone; }

    /**
     * Define o telefone do cliente.
     *
     * @param telefone o novo telefone
     */
    public void setTelefone(String telefone) { this.telefone = telefone; }

    /**
     * Retorna a senha do cliente.
     *
     * @return a senha
     */
    public String getSenha() { return senha; }

    /**
     * Define a senha do cliente.
     *
     * @param senha a nova senha
     */
    public void setSenha(String senha) { this.senha = senha; }

    /**
     * Retorna a lista de locações do cliente.
     *
     * @return lista de locações
     */
    public List<Locacao> getLocacoes() { return locacoes; }

    /**
     * Retorna a lista de utilizações de consoles feitas pelo cliente.
     *
     * @return lista de utilizações
     */
    public List<UtilizacaoDoConsolePeloCliente> getUtilizacoes() { return utilizacoes; }

    /**
     * Adiciona uma locação à lista do cliente.
     *
     * @param locacao a locação a ser adicionada
     */
    public void adicionarLocacao(Locacao locacao) {
        this.locacoes.add(locacao);
        locacao.setCliente(this);
    }

    /**
     * Adiciona uma utilização de console à lista do cliente.
     *
     * @param utilizacao a utilização a ser adicionada
     */
    public void adicionarUtilizacao(UtilizacaoDoConsolePeloCliente utilizacao) {
        this.utilizacoes.add(utilizacao);
        utilizacao.setCliente(this);
    }

    /**
     * Compara este cliente com outro objeto para verificar igualdade.
     * Dois clientes são iguais se tiverem o mesmo ID.
     *
     * @param o o objeto a ser comparado
     * @return true se os objetos forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id);
    }

    /**
     * Retorna o hash code baseado no ID do cliente.
     *
     * @return valor do hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
