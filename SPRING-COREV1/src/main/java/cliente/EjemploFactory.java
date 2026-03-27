package cliente;

import Notificadores.NotificadorEmail;
import factoria.NotificadorFactory;
import interfaces.Notificador;

public class EjemploFactory {

    public static void main(String[]args){
        Notificador miNotificador = NotificadorFactory.crearNotificador("SMS");
        miNotificador.enviar("Hola, soy un mensaje");
    }

}
