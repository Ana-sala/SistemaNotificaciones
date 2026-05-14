package model;

public class NotificacionPush extends Notificacion {

    private String idDispositivo;

    public NotificacionPush(Noticia noticia, String idDispositivo) {
        super(noticia);
        this.idDispositivo = idDispositivo;
    }

    @Override
    public EstadoNoticia enviar() {
        try {
            System.out.printf("  [PUSH] Enviando '%s' → dispositivo:%s%n",
                    noticia.getTitulo(), idDispositivo);

            if (idDispositivo == null || idDispositivo.trim().isEmpty()) {
                throw new IllegalArgumentException("ID de dispositivo inválido");
            }

            noticia.actualizarEstado(EstadoNoticia.ENVIADA);
            System.out.printf("  [PUSH] ✔ Enviado exitosamente al dispositivo %s%n",
                    idDispositivo);
            return EstadoNoticia.ENVIADA;

        } catch (Exception e) {
            System.out.printf("  [PUSH] ✘ Error al enviar: %s%n", e.getMessage());
            noticia.actualizarEstado(EstadoNoticia.NO_ENVIADA);
            return EstadoNoticia.NO_ENVIADA;
        }
    }

    @Override
    public String getDestino() { return idDispositivo; }

    @Override
    public String getCanal() { return "PUSH"; }

    public String getIdDispositivo() { return idDispositivo; }
}