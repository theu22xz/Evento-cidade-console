package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Evento {
    private int id;
    private String nome;
    private String endereco;
    private CategoriaEvento categoria;
    private LocalDateTime inicio;
    private int duracaoMin;
    private String descricao;

    public Evento(int id, String nome, String endereco, CategoriaEvento categoria,
                  LocalDateTime inicio, int duracaoMin, String descricao) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.inicio = inicio;
        this.duracaoMin = duracaoMin;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public CategoriaEvento getCategoria() {
        return categoria;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public int getDuracaoMin() {
        return duracaoMin;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDateTime getFim() {
        return inicio.plusMinutes(duracaoMin);
    }

    public boolean isAtivoAgora() {
        LocalDateTime agora = LocalDateTime.now();
        return !agora.isBefore(inicio) && agora.isBefore(getFim());
    }

    public boolean isFinalizado() {
        return LocalDateTime.now().isAfter(getFim());
    }

    public String formatarData() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return inicio.format(f);
    }

    @Override
    public String toString() {
        return id + " - " + nome + " | " + categoria + " | " + formatarData() + " | " + descricao;
    }
}
