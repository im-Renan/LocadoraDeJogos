package org.locadora.modelo;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa um jogo disponível na locadora.
 *
 * Cada jogo pode estar associado a diferentes plataformas.
 */
@Entity
public class Jogo implements EntidadeBase {

    /**
     * Identificador único do jogo.
     * Gerado automaticamente pelo banco de dados.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    /**
     * Título do jogo.
     */
    private String titulo;

    /**
     * Lista de plataformas nas quais o jogo está disponível.
     * Relacionamento um-para-muitos com a entidade JogoPlataforma.
     */
    @OneToMany(mappedBy = "jogo", cascade = CascadeType.ALL)
    private List<JogoPlataforma> plataformas = new ArrayList<>();

    /**
     * Construtor padrão exigido pelo JPA.
     */
    public Jogo() {}

    /**
     * Construtor com parâmetro para criação de um jogo com título.
     *
     * @param titulo o título do jogo
     */
    public Jogo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Retorna o ID do jogo.
     *
     * @return identificador do jogo
     */
    public Integer getId() { return id; }

    /**
     * Retorna o título do jogo.
     *
     * @return o título
     */
    public String getTitulo() { return titulo; }

    /**
     * Define o título do jogo.
     *
     * @param titulo o novo título
     */
    public void setTitulo(String titulo) { this.titulo = titulo; }

    /**
     * Retorna a lista de plataformas associadas ao jogo.
     *
     * @return lista de JogoPlataforma
     */
    public List<JogoPlataforma> getPlataformas() { return plataformas; }

    /**
     * Adiciona uma nova plataforma à lista do jogo.
     *
     * @param jogoPlataforma o objeto que associa o jogo à plataforma
     */
    public void adicionarPlataforma(JogoPlataforma jogoPlataforma) {
        this.plataformas.add(jogoPlataforma);
        jogoPlataforma.setJogo(this);
    }

    /**
     * Compara este jogo com outro objeto para verificar igualdade.
     * Dois jogos são iguais se tiverem o mesmo ID.
     *
     * @param o o objeto a ser comparado
     * @return true se forem iguais, false caso contrário
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jogo jogo = (Jogo) o;
        return Objects.equals(id, jogo.id);
    }

    /**
     * Retorna o hash code baseado no ID do jogo.
     *
     * @return valor do hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
