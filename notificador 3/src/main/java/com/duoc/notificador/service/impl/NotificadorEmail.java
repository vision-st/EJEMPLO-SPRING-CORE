package com.duoc.notificador.service.impl;

import com.duoc.notificador.service.Notificador;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") // Una instancia nueva por cada inyección
class NotificadorEmail implements Notificador {
    private int contador = 0;

    @Override
    public void enviar(String mensaje) {
        contador++;
        System.out.println("[Email #" + contador + "] Contenido: " + mensaje);
    }
}