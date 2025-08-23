package servico;

import model.Evento;
import model.participacao;
import model.User;

import java.util.ArrayList;
import java.util.List;

public class participacaoservico {
    private List<participacao> participacoes = new ArrayList<>();

    public void confirmar(User user, Evento evento) {
        participacao p = buscar(user, evento);
        if (p == null) {
            participacoes.add(new participacao(user, evento,true));
        } else {
            p.setConfirmada(true);
        }
    }
    
    public void cancelar(User user, Evento evento) {
        participacao p = buscar(user, evento);
        if (p != null) {
            p.setConfirmada(false);  
        }
    }

    public List<Evento> listarConfirmados(User user) {
        List<Evento> lista = new ArrayList<>();
        for (participacao p : participacoes) {
            if (p.getUser().getId() == user.getId() && p.isConfirmada()) {
                lista.add(p.getEvento());
            }
        }
        return lista;
    }

    private participacao buscar(model.User user, Evento evento) {
        for (participacao p : participacoes) {
            if (p.getUser().getId() == user.getId() && p.getEvento().getId() == evento.getId()) {
                return p;
            }
        }
        return null;
    }
}
