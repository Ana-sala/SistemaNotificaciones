package model;

public class NotificacionSMS extends Notificacion {

    private String numeroTelefono;

    public NotificacionSMS(Noticia noticia, String numeroTelefono) {
        super(noticia);
        this.numeroTelefono = numeroTelefono;
    }

    @Override
    public EstadoNoticia enviar() {
        try {
            System.out.printf("  [SMS] Enviando '%s' → %s%n",
                    noticia.getTitulo(), numeroTelefono);

            if (numeroTelefono == null || numeroTelefono.trim().isEmpty()) {
                throw new IllegalArgumentException("Número de teléfono inválido");
            }

            noticia.actualizarEstado(EstadoNoticia.ENVIADA);
            System.out.printf("  [SMS] ✔ Enviado exitosamente a %s%n", numeroTelefono);
            return EstadoNoticia.ENVIADA;

        } catch (Exception e) {
            System.out.printf("  [SMS] ✘ Error al enviar: %s%n", e.getMessage());
            noticia.actualizarEstado(EstadoNoticia.NO_ENVIADA);
            return EstadoNoticia.NO_ENVIADA;
        }
    }

    @Override
    public String getDestino() { return numeroTelefono; }

    @Override
    public String getCanal() { return "SMS"; }

    public String getNumeroTelefono() { return numeroTelefono; }
}