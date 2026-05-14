package interfaces;
import model.EstadoNoticia;

public interface Enviable {

    EstadoNoticia enviar();

    String getDestino();

    String getCanal();
}