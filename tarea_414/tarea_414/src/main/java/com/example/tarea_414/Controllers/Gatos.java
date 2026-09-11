package com.example.tarea_414.Controllers;

import com.example.tarea_414.Datos.GatoDTO;
import com.example.tarea_414.Services.GatoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")

public class Gatos {

    private final GatoService gatoService;

    public Gatos(GatoService gatoService) {
        this.gatoService = gatoService;
    }

    @GetMapping("/gatos")
    public List<GatoDTO> getGatos() {
        return gatoService.obtenerGatos();
    }

    @GetMapping("/gato/{nombre}")
    public GatoDTO getGatoByName(@PathVariable String nombre) {
        return gatoService.obtenerGato(nombre);
    }

    @PostMapping("/gato")
    public GatoDTO postGato(@RequestBody GatoDTO nuevo) {
        return gatoService.crearGato(nuevo);
    }

    @PutMapping("/gato/{nombre}")
    public GatoDTO putGato(@PathVariable String nombre,
                           @RequestBody GatoDTO editado) {
        return gatoService.editarGato(nombre, editado);
    }

    @DeleteMapping("/gato/{nombre}")
    public GatoDTO deleteGato(@PathVariable String nombre) {
        return gatoService.eliminarGato(nombre);
    }
}


