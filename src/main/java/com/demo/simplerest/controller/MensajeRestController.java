package com.demo.simplerest.controller;

import com.demo.simplerest.model.Mensaje;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Esta clase es una verdadera API REST.
 * No devuelve "vistas" o "páginas web", sino datos puros en formato JSON.
 */
@RestController
@RequestMapping("/api/mensajes")
public class MensajeRestController {

    // Lista en memoria para guardar los mensajes (simula una base de datos)
    private List<Mensaje> baseDeDatosMensajes = new ArrayList<>();
    private int contadorId = 1;

    public MensajeRestController() {
        // Añadir algunos mensajes de prueba iniciales
        baseDeDatosMensajes.add(new Mensaje(contadorId++, "Profesor", "¡Bienvenidos a la clase sobre APIs REST!"));
        baseDeDatosMensajes.add(new Mensaje(contadorId++, "Sistema", "El método GET se usa para leer estos datos."));
    }

    /**
     * MÉTODO GET: Sirve para LEER o SOLICITAR información.
     * Cuando alguien accede a: GET http://localhost:8080/api/mensajes
     */
    @GetMapping
    public List<Mensaje> obtenerTodosLosMensajes() {
        // Spring Boot convierte automáticamente esta lista Java a texto JSON.
        return baseDeDatosMensajes;
    }

    /**
     * MÉTODO POST: Sirve para CREAR o ENVIAR nueva información al servidor.
     * Cuando alguien envía un JSON a: POST http://localhost:8080/api/mensajes
     */
    @PostMapping
    public Mensaje crearNuevoMensaje(@RequestBody Mensaje nuevoMensaje) {
        // Le asignamos un ID y la fecha actual
        nuevoMensaje.setId(contadorId++);
        nuevoMensaje.setFechaHora(java.time.LocalDateTime.now().toString().substring(0, 16).replace("T", " "));
        
        // Lo guardamos en nuestra "base de datos" (la lista)
        baseDeDatosMensajes.add(nuevoMensaje);
        
        // Devolvemos el mensaje creado (también en formato JSON) para confirmar que se guardó
        return nuevoMensaje;
    }
}
