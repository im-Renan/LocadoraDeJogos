package org.locadora.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa uma locação realizada por um cliente, contendo a data da locação,
 * o cliente associado e os itens locados.
 */
@Entity
public class Locacao implements EntidadeBase {

    /**
     * Identificador único da locação (chave primária no banco de dados).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Data em que a locação foi realizada.
     */
    private LocalDate data;

    /**
     * Cliente que realizou a locação.
     * Mapeado como muitos-para-um (várias locações podem ser feitas por um mesmo cliente).
     */
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    /**
     * Lista de itens que foram locados nesta locação.
     * Mapeado como um-para-muitos, com remoção em cascata.
     */
    @OneToMany(mappedBy = "locacao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemLocacao> itens = new ArrayList<>();

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Locacao() {}

    /**
     * Construtor para criar uma locação com data e cliente definidos.
     *
     * @param data    Data da locação.
     * @param cliente Cliente que realizou a locação.
     */
    public Locacao(LocalDate data, Cliente cliente) {
        this.data = data;
        this.cliente = cliente;
    }

    /**
     * Retorna o ID da locação.
     *
     * @return ID da locação.
     */
    public Integer getId() { return id; }

    /**
     * Retorna a data da locação.
     *
     * @return Data da locação.
     */
    public LocalDate getData() { return data; }

    /**
     * Retorna o cliente associado à locação.
     *
     * @return Cliente da locação.
     */
    public Cliente getCliente() { return cliente; }

    /**
     * Define o cliente da locação.
     *
     * @param cliente Cliente a ser definido.
     */
    void setCliente(Cliente cliente) { this.cliente = cliente; }

    /**
     * Adiciona um item à locação e associa este item à locação atual.
     *
     * @param item Item de locação a ser adicionado.
     */
    public void adicionarItem(ItemLocacao item) {
        this.itens.add(item);
        item.setLocacao(this);
    }

    /**
     * Retorna a lista de itens locados.
     *
     * @return Lista de itens da locação.
     */
    public List<ItemLocacao> getItens() {
        return this.itens;
    }

    /**
     * Calcula o valor total da locação com base no preço diário,
     * dias de locação e quantidade de cada item.
     *
     * @return Valor total da locação.
     */
    public BigDecimal getValorTotal() {
        return itens.stream()
                .map(item -> {
                    BigDecimal precoDiario = item.getJogoPlataforma().getPrecoDiario();
                    BigDecimal dias = new BigDecimal(item.getDias());
                    BigDecimal quantidade = new BigDecimal(item.getQuantidade());
                    return precoDiario.multiply(dias).multiply(quantidade);
                })
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Compara se duas locações são iguais com base no ID.
     *
     * @param o Objeto a ser comparado.
     * @return true se os objetos forem iguais, false caso contrário.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Locacao locacao = (Locacao) o;
        return Objects.equals(id, locacao.id);
    }

    /**
     * Retorna o hashCode da locação com base no ID.
     *
     * @return hashCode da locação.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
