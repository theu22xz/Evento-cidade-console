package repositorio;

import model.Evento;
import model.CategoriaEvento;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EventoRepositorio {
    private static final String FILE_NAME = "eventos.data";

    public List<Evento> carregar() {
        List<Evento> eventos = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return eventos;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = br.readLine()) !=null) {
                String[] partes = linha.split("\\|");
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                String endereco = partes[2];
                CategoriaEvento categoria = CategoriaEvento.valueOf(partes[3]);
                LocalDateTime inicio = LocalDateTime.parse(partes[4]);
                int duracaoMin = Integer.parseInt(partes[5]);
                String descricao = partes[6];
                eventos.add(new Evento(id, nome, endereco, categoria, inicio, duracaoMin, descricao));
             }
        } catch (Exception e) {
            System.out.println("Erro ao carregar evento: " + e.getMessage());
        }
        return eventos;
    }
    public void salvar(List<Evento> eventos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Evento e : eventos) {
                bw.write(e.getId() + "|" + e.getNome() + "|" + e.getEndereco() + "|" + e.getCategoria() + "|" + e.getInicio() + "|" + e.getDuracaoMin() + "|" + e.getDescricao());
                bw.newLine();
            }
        }catch (Exception e) {
            System.out.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }
}
