package com.duoc.notificador.controller;

import com.duoc.notificador.service.ProcesadorDeEnvios;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notificaciones")
@RequiredArgsConstructor
@Slf4j // Lombok: habilita log.info()
class NotificacionController {

    private final ProcesadorDeEnvios procesador;

    // GET http://localhost:8080/api/v1/notificaciones/test
    @GetMapping("/test")
    public String healthCheck() {
        return "Servicio arriba y funcionando en Java 21";
    }

    // POST http://localhost:8080/api/v1/notificaciones/enviar?mensaje=Hola
    @PostMapping("/enviar")
    public String enviar(@RequestParam String mensaje) {
        log.info("Recibiendo petición web para enviar: {}", mensaje);
        procesador.ejecutar(mensaje);
        return "Notificación enviada con éxito!";
    }
}