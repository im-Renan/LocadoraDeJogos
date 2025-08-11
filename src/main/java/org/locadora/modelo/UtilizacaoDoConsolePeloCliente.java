package org.locadora.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Representa o registro de utilização de um console por um cliente,
 * incluindo o período de início e fim da utilização.
 */
@Entity
public class UtilizacaoDoConsolePeloCliente implements EntidadeBase {

    /**
     * Identificador único da utilização.
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Data e hora de início da utilização do console.
     */
    private LocalDateTime inicio;

    /**
     * Data e hora de fim da utilização do console.
     */
    private LocalDateTime fim;

    /**
     * Cliente que utilizou o console.
     * Relacionamento muitos-para-um.
     */
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    /**
     * Console que foi utilizado.
     * Relacionamento muitos-para-um.
     */
    @ManyToOne
    @JoinColumn(name = "console_id")
    private Console console;

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public UtilizacaoDoConsolePeloCliente() {}

    /**
     * Construtor com parâmetros para criação da utilização.
     *
     * @param inicio data e hora de início da utilização
     * @param fim data e hora de fim da utilização
     * @param cliente cliente que utilizou o console
     * @param console console utilizado
     */
    public UtilizacaoDoConsolePeloCliente(LocalDateTime inicio, LocalDateTime fim, Cliente cliente, Console console) {
        this.inicio = inicio;
        this.fim = fim;
        this.cliente = cliente;
        this.console = console;
    }

    /**
     * Retorna o ID da utilização.
     *
     * @return identificador único
     */
    public Integer getId() { return id; }

    /**
     * Retorna o horário de início da utilização.
     *
     * @return data e hora de início
     */
    public LocalDateTime getInicio() { return inicio; }

    /**
     * Define o horário de início da utilização.
     *
     * @param inicio data e hora de início
     */
    public void setInicio(LocalDateTime inicio) { this.inicio = inicio; }

    /**
     * Retorna o horário de fim da utilização.
     *
     * @return data e hora de fim
     */
    public LocalDateTime getFim() { return fim; }

    /**
     * Define o horário de fim da utilização.
     *
     * @param fim data e hora de fim
     */
    public void setFim(LocalDateTime fim) { this.fim = fim; }

    /**
     * Retorna o cliente associado a esta utilização.
     *
     * @return cliente
     */
    public Cliente getCliente() { return cliente; }

    /**
     * Define o cliente desta utilização.
     *
     * @param cliente cliente a ser associado
     */
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    /**
     * Retorna o console utilizado.
     *
     * @return console
     */
    public Console getConsole() { return console; }

    /**
     * Define o console utilizado.
     *
     * @param console console a ser associado
     */
    public void setConsole(Console console) { this.console = console; }

    // --- equals() e hashCode() ---

    /**
     * Compara esta utilização com outro objeto para verificar igualdade pelo ID.
     *
     * @param o objeto a ser comparado
     * @return true se forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UtilizacaoDoConsolePeloCliente that = (UtilizacaoDoConsolePeloCliente) o;
        return Objects.equals(id, that.id);
    }

    /**
     * Retorna o hash code baseado no ID da utilização.
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
