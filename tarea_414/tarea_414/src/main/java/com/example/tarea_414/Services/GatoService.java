package com.example.tarea_414.Services;

import com.example.tarea_414.Datos.GatoDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service

public class GatoService {





    List<GatoDTO> gatos = new ArrayList<>();

    public GatoService() {}

    public List<GatoDTO> obtenerGatos() {
        return gatos;
    }

    public GatoDTO obtenerGato(String nombre) {
        GatoDTO gato = gatos.stream()
                .filter(g -> g.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);

        return gato;
    }

    public GatoDTO crearGato(GatoDTO gatoNuevo) {
        gatos.add(gatoNuevo);
        return gatoNuevo;
    }

    public GatoDTO editarGato(String nombre, GatoDTO gatoEditado) {

        GatoDTO temporal = obtenerGato(nombre);

        if (temporal == null) {
            throw new RuntimeException("GATO NO ENCONTRADO");
        }

        if (gatoEditado.getNombre() != null) {
            temporal.setNombre(gatoEditado.getNombre());
        }

        if (gatoEditado.getRaza() != null) {
            temporal.setRaza(gatoEditado.getRaza());
        }

        if (gatoEditado.getColor() != null) {
            temporal.setColor(gatoEditado.getColor());
        }

        if (gatoEditado.getEdad() != null) {
            temporal.setEdad(gatoEditado.getEdad());
        }

        return temporal;
    }

    public GatoDTO eliminarGato(String nombre) {

        GatoDTO temporal = obtenerGato(nombre);

        if (temporal == null) {
            throw new RuntimeException("GATO NO ENCONTRADO");
        }

        gatos.remove(temporal);

        return temporal;
    }
}
