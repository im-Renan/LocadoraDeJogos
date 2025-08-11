package org.locadora.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa um console de videogame disponível na locadora.
 *
 * Contém informações como nome, preço por hora e os relacionamentos
 * com acessórios e utilizações pelos clientes.
 */
@Entity
public class Console implements EntidadeBase {

    /**
     * Identificador único do console.
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Nome do console.
     */
    private String nome;

    /**
     * Preço cobrado por hora de utilização do console.
     */
    private BigDecimal precoPorHora;

    /**
     * Lista de acessórios associados a este console.
     * Relacionamento um-para-muitos com a entidade Acessorio.
     */
    @OneToMany(mappedBy = "console", cascade = CascadeType.ALL)
    private List<Acessorio> acessorios = new ArrayList<>();

    /**
     * Lista de utilizações deste console feitas por clientes.
     * Relacionamento um-para-muitos com a entidade UtilizacaoDoConsolePeloCliente.
     */
    @OneToMany(mappedBy = "console", cascade = CascadeType.ALL)
    private List<UtilizacaoDoConsolePeloCliente> utilizacoes = new ArrayList<>();

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Console() {}

    /**
     * Construtor com parâmetros para criação de um console.
     *
     * @param nome o nome do console
     * @param precoPorHora o valor cobrado por hora de uso
     */
    public Console(String nome, BigDecimal precoPorHora) {
        this.nome = nome;
        this.precoPorHora = precoPorHora;
    }

    /**
     * Retorna o ID do console.
     *
     * @return o identificador do console
     */
    public Integer getId() { return id; }

    /**
     * Retorna o nome do console.
     *
     * @return o nome
     */
    public String getNome() { return nome; }

    /**
     * Define o nome do console.
     *
     * @param nome o novo nome
     */
    public void setNome(String nome) { this.nome = nome; }

    /**
     * Retorna o preço por hora de utilização do console.
     *
     * @return o preço por hora
     */
    public BigDecimal getPrecoPorHora() { return precoPorHora; }

    /**
     * Define o preço por hora de utilização do console.
     *
     * @param precoPorHora o novo preço por hora
     */
    public void setPrecoPorHora(BigDecimal precoPorHora) { this.precoPorHora = precoPorHora; }

    /**
     * Retorna a lista de acessórios associados ao console.
     *
     * @return lista de acessórios
     */
    public List<Acessorio> getAcessorios() { return acessorios; }

    /**
     * Retorna a lista de utilizações do console por clientes.
     *
     * @return lista de utilizações
     */
    public List<UtilizacaoDoConsolePeloCliente> getUtilizacoes() { return utilizacoes; }

    /**
     * Adiciona um acessório à lista do console.
     *
     * @param acessorio o acessório a ser adicionado
     */
    public void adicionarAcessorio(Acessorio acessorio) {
        this.acessorios.add(acessorio);
        acessorio.setConsole(this);
    }

    /**
     * Adiciona uma utilização à lista do console.
     *
     * @param utilizacao a utilização a ser adicionada
     */
    public void adicionarUtilizacao(UtilizacaoDoConsolePeloCliente utilizacao) {
        this.utilizacoes.add(utilizacao);
        utilizacao.setConsole(this);
    }

    /**
     * Compara este console com outro objeto para verificar igualdade.
     * Dois consoles são iguais se tiverem o mesmo ID.
     *
     * @param o o objeto a ser comparado
     * @return true se os objetos forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Console console = (Console) o;
        return Objects.equals(id, console.id);
    }

    /**
     * Retorna o hash code baseado no ID do console.
     *
     * @return valor do hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
