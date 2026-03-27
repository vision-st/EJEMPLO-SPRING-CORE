package com.duoc.notificador.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProcesadorDeEnvios {
    private final Notificador notificador;

    public void ejecutar(String msj) {
        notificador.enviar(msj);
    }
}