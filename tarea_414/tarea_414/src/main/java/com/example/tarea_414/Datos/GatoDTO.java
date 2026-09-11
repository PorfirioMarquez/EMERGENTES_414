package com.example.tarea_414.Datos;


public class GatoDTO {

    private Long id;
    private String nombre;
    private String raza;
    private String color;
    private Float edad;

    public GatoDTO() {}

    public GatoDTO(Long id, String nombre, String raza, String color, Float edad) {
        this.id = id;
        this.nombre = nombre;
        this.raza = raza;
        this.color = color;
        this.edad = edad;
    }

    public Long getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getRaza() {
        return this.raza;
    }

    public String getColor() {
        return this.color;
    }

    public Float getEdad() {
        return this.edad;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setEdad(Float edad) {
        this.edad = edad;
    }
}

