package com.demo.simplerest.controller;

import com.demo.simplerest.model.Mensaje;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;

import java.util.List;

/**
 * Este es el controlador para el FRONTEND en Java (usando Thymeleaf).
 * No devuelve JSON, devuelve páginas web HTML pre-renderizadas.
 * 
 * Para demostrar cómo funciona la API REST, este Frontend actuará como un "Cliente",
 * consumiendo la API de MensajeRestController a través de peticiones HTTP.
 */
@Controller
public class MensajeWebController {

    // Clase de Spring para hacer peticiones HTTP a la API REST
    private RestTemplate restTemplate = new RestTemplate();
    private final String URL_API_REST = "http://localhost:8081/api/mensajes";

    /**
     * Pantalla principal del Frontend.
     * Consumirá la API REST (método GET) y mostrará los resultados en la vista.
     */
    @GetMapping("/")
    public String mostrarPaginaPrincipal(Model model) {
        
        // 1. EL FRONTEND HACE UNA PETICIÓN GET A LA API REST
        ResponseEntity<List<Mensaje>> respuesta = restTemplate.exchange(
                URL_API_REST,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Mensaje>>() {}
        );

        // 2. Extraemos los mensajes del JSON devuelto por la API
        List<Mensaje> mensajesDesdeLaApi = respuesta.getBody();

        // 3. Enviamos estos datos a la plantilla HTML (Thymeleaf) para que los dibuje
        model.addAttribute("mensajes", mensajesDesdeLaApi);
        
        // Retorna el nombre del archivo HTML ubicado en src/main/resources/templates/index.html
        return "index";
    }

    /**
     * Recibe los datos del formulario web y los envía a la API REST.
     */
    @PostMapping("/enviar-mensaje-web")
    public String enviarMensajeDesdeFormulario(@RequestParam String autor, @RequestParam String contenido) {
        
        // Creamos un objeto con los datos del formulario
        Mensaje nuevoMensaje = new Mensaje();
        nuevoMensaje.setAutor(autor);
        nuevoMensaje.setContenido(contenido);

        // 1. EL FRONTEND HACE UNA PETICIÓN POST A LA API REST
        // Enviamos el objeto (que se convierte en JSON) a la URL de nuestra API
        restTemplate.postForObject(URL_API_REST, nuevoMensaje, Mensaje.class);

        // 2. Redirigimos de vuelta a la página principal para ver el nuevo mensaje
        return "redirect:/";
    }
}
