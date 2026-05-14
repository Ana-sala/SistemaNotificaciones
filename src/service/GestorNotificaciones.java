package service;

import interfaces.Enviable;
import model.*;

import java.util.*;
import java.util.stream.Collectors;

public class GestorNotificaciones {

    private List<Noticia> noticias;
    private List<Notificacion> notificaciones;

    public GestorNotificaciones() {
        this.noticias = new ArrayList<>();
        this.notificaciones = new ArrayList<>();
    }

    public void agregarNoticia(Noticia noticia) {
        noticias.add(noticia);
    }

    public void agregarNotificacion(Notificacion notificacion) {
        notificaciones.add(notificacion);
    }

    public void enviarATodosLosCanales() {
        System.out.println("Enviando por todos los canales...");
        for (Notificacion notificacion : notificaciones) {
            notificacion.enviar();
        }
    }

    public void enviarPorCanal(String canal) {
        notificaciones.stream()
                .filter(n -> n.getCanal().equalsIgnoreCase(canal))
                .forEach(Enviable::enviar);
    }

    // Consultar noticias PENDIENTES por palabra clave
    public List<Noticia> consultarNoticiasPendientesPorPalabraClave(String palabraClave) {
        if (palabraClave == null || palabraClave.trim().isEmpty()) {
            return new ArrayList<>();
        }
        return noticias.stream()
                .filter(n -> n.getEstado() == EstadoNoticia.PENDIENTE)
                .filter(n -> n.getTitulo().toLowerCase()
                        .contains(palabraClave.toLowerCase().trim()))
                .collect(Collectors.toList());
    }

    // Buscar etiqueta más usada
    public Optional<String> buscarEtiquetaMasUsada() {
        Map<String, Long> frecuencias = noticias.stream()
                .flatMap(n -> n.getEtiquetas().stream())
                .collect(Collectors.groupingBy(
                        e -> e.toLowerCase().trim(),
                        Collectors.counting()
                ));

        if (frecuencias.isEmpty()) {
            return Optional.empty();
        }

        return frecuencias.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey);
    }

    public List<Noticia> getNoticias() { return noticias; }
    public List<Notificacion> getNotificaciones() { return notificaciones; }
}