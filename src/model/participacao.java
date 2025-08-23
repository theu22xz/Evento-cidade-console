package model;


public class participacao {
    private User user;
    private Evento Evento;
    private boolean confirmada;

    public participacao (User user, Evento Evento, boolean confirmada) {
        this.user = user;
        this.Evento = Evento;
        this.confirmada = confirmada;
    }

    public User getUser() {
        return user;
    }

    public Evento getEvento() {
        return Evento;
    }

    public boolean isConfirmada() {
        return confirmada;
    }

    public void setConfirmada(boolean confirmada) {
        this.confirmada = confirmada;
    }
}
