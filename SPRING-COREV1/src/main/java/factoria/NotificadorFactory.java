package factoria;

import Notificadores.NotificadorEmail;
import Notificadores.NotificadorSMS;
import interfaces.Notificador;

public class NotificadorFactory {
    public static Notificador crearNotificador(String tipo){
        if(tipo.equalsIgnoreCase("EMAIL")){
            return new NotificadorEmail();
        } else if (tipo.equalsIgnoreCase("SMS")){
            return new NotificadorSMS();
        }
        throw new IllegalArgumentException("Tipo de notificacion desconocido");
    }
}
