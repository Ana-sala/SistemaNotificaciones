package model;

import java.util.ArrayList;
import java.util.List;

public class Noticia {

    private String titulo;
    private String descripcion;
    private EstadoNoticia estado;
    private List<String> etiquetas;

    public Noticia(String titulo, String descripcion) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.estado = EstadoNoticia.PENDIENTE;
        this.etiquetas = new ArrayList<>();
    }

    public void actualizarEstado(EstadoNoticia nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void agregarEtiqueta(String etiqueta) {
        this.etiquetas.add(etiqueta);
    }

    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public EstadoNoticia getEstado() { return estado; }
    public List<String> getEtiquetas() { return etiquetas; }

    @Override
    public String toString() {
        return String.format("Noticia[titulo='%s', estado=%s, etiquetas=%s]",
                titulo, estado, etiquetas);
    }
}