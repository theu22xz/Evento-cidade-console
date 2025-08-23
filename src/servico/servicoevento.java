package servico;

import model.Evento;
import model.CategoriaEvento;
import repositorio.EventoRepositorio;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class servicoevento {
    private List<Evento> eventos;
    private EventoRepositorio repositorio;

    public servicoevento() {
        repositorio = new EventoRepositorio();
        eventos = repositorio.carregar();
    }

    public Evento cadastrar(String nome, String endereco, CategoriaEvento categoria, LocalDateTime inicio, int duracaoMin, String descricao) {
        int id = eventos.size() + 1;
        Evento e = new Evento(id, nome, endereco, categoria, inicio, duracaoMin, descricao);
        eventos.add(e);
        repositorio.salvar(eventos);
        return e;
    }

    public List<Evento> listarTodos() {
        return eventos.stream().sorted(Comparator.comparing(Evento::getInicio)).collect(Collectors.toList());
    }

    public List<Evento> listarAtivos() {
        return eventos.stream().filter(Evento::isAtivoAgora).collect(Collectors.toList());
    }

    public List<Evento> listarFinalizados() {
        return eventos.stream().filter(Evento::isFinalizado).collect(Collectors.toList());
    }

    public Evento buscarPorId(int id) {
        return eventos.stream().filter(e -> e.getId() == id).findFirst().orElse(null);
    } 
}
