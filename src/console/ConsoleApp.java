package console;

import model.*;
import servico.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {
    private static Scanner sc = new Scanner (System.in);
    private static servicoevento servicoevento = new servicoevento();
    private static participacaoservico participacaoservico = new participacaoservico();

    public static void main(String[] args) {
        // Usuário fixo de São Roque - SP
        User user = new User(1, "Matheus", "matheus@email.com", "São Roque - SP");

        int opcao;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1) Cadastrar evento");
            System.out.println("2) Listar evento");
            System.out.println("3) Meus eventos confirmados");
            System.out.println("4) Eventos ocorrendo agora");
            System.out.println("5) Eventos ja ocorridos");
            System.out.println("0) Sair");
            System.out.print("Opção: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1 -> cadastrarEvento();
                case 2 -> listarEvento(user);
                case 3 -> listarConfirmados(user);
                case 4 -> listarAtivos();
                case 5 -> listarFinalizados();
            }
        } while (opcao != 0);
    }

    private static void cadastrarEvento() {
        System.out.print("Nome: ");
        String nome =  sc.nextLine();
        System.out.print("Endereço: ");
        String endereco = sc.nextLine();
        System.out.print("Categoria (FESTA, SHOW, ESPORTE, FEIRA, PALESTRA): ");
        CategoriaEvento categoria = CategoriaEvento.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Data e hora (dd/MM/yyyy HH:mm) ");
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime inicio = LocalDateTime.parse(sc.nextLine(), f);

        System.out.print("Duração em minutos: ");
        int duracao = Integer.parseInt(sc.nextLine());

        System.out.print("Descrição: ");
        String desc = sc.nextLine();

        servicoevento.cadastrar(nome, endereco, categoria, inicio, duracao, desc);
        System.out.println("Evento cadastrado!");
    }

    private static void listarEvento(User user) {
        List<Evento> eventos = servicoevento.listarTodos();
        for (Evento e : eventos) {
            System.out.println(e);
        }
        System.out.print("Digite o ID do evento para confirmar/cancelar (0 para voltar): ");
        int id = Integer.parseInt(sc.nextLine());
        if (id != 0) {
            Evento escolhido = servicoevento.buscarPorId(id);
            if (escolhido != null) {
                System.out.print("1) Confirmar | 2) Cancelar: ");
                int acao = Integer.parseInt(sc.nextLine());
                if (acao == 1) {
                    participacaoservico.confirmar(user, escolhido);
                    System.out.println("Confirmado!");
                } else if (acao == 2) {
                    participacaoservico.cancelar(user, escolhido);
                    System.out.println("Cancelado!");
                }
            }
        }
    }

    private static void listarConfirmados(User user) {
        List<Evento> lista = participacaoservico.listarConfirmados(user);
        if (lista.isEmpty()) {
            System.out.println("Nenhum evento confirmado.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private static void listarAtivos() {
        List<Evento> lista = servicoevento.listarAtivos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum evento ocorrendo agora.");
        } else {
            lista.forEach(System.out::println);
        }
    }

    private static void listarFinalizados() {
        List<Evento> lista = servicoevento.listarFinalizados();
        if (lista.isEmpty()) {
            System.out.println("Nenhum evento finalizado.");
        } else {
            lista.forEach(System.out::println);
        }
    }
}