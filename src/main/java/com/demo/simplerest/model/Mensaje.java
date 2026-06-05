package com.demo.simplerest.model;

import java.time.LocalDateTime;

public class Mensaje {
    
    private int id;
    private String autor;
    private String contenido;
    private String fechaHora;

    // Constructor vacío requerido por Spring/JSON
    public Mensaje() {}

    public Mensaje(int id, String autor, String contenido) {
        this.id = id;
        this.autor = autor;
        this.contenido = contenido;
        this.fechaHora = LocalDateTime.now().toString().substring(0, 16).replace("T", " ");
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    
    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
}
