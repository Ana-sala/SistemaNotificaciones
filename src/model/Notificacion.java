package model;

import interfaces.Enviable;

public abstract class Notificacion implements Enviable {

    protected Noticia noticia;

    public Notificacion(Noticia noticia) {
        this.noticia = noticia;
    }

    public Noticia getNoticia() { return noticia; }

    @Override
    public String toString() {
        return String.format("Notificacion[canal=%s, destino=%s, noticia='%s']",
                getCanal(), getDestino(), noticia.getTitulo());
    }
}