package model;

public class NotificacionEmail extends Notificacion {

    private String email;

    public NotificacionEmail(Noticia noticia, String email) {
        super(noticia);
        this.email = email;
    }

    @Override
    public EstadoNoticia enviar() {
        try {
            System.out.printf("  [EMAIL] Enviando '%s' → %s%n",
                    noticia.getTitulo(), email);

            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Email inválido: " + email);
            }

            noticia.actualizarEstado(EstadoNoticia.ENVIADA);
            System.out.printf("  [EMAIL] ✔ Enviado exitosamente a %s%n", email);
            return EstadoNoticia.ENVIADA;

        } catch (Exception e) {
            System.out.printf("  [EMAIL] ✘ Error al enviar: %s%n", e.getMessage());
            noticia.actualizarEstado(EstadoNoticia.NO_ENVIADA);
            return EstadoNoticia.NO_ENVIADA;
        }
    }

    @Override
    public String getDestino() { return email; }

    @Override
    public String getCanal() { return "EMAIL"; }

    public String getEmail() { return email; }
}