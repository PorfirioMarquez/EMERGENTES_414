package PROYECTO_414.demo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

@RestController
@RequestMapping("/api")
public class PerfilController {

    @GetMapping("/Datos")
    public Map<String, Object> obtenerPerfil() {

        Map<String, Object> datos = new LinkedHashMap<>();

        datos.put("Nombre y Apellido", "Porfirio Marquez Mamani");
        datos.put("Edad", 24);
        datos.put("Genero", "Masculino");
        datos.put("Nacionalidad", "Bolivia");
        datos.put("Carrera", "Ingeniería de Sistemas");
        datos.put("Universidad", "Universidad Autónoma Tomás Frías");
        datos.put("Año", 2026);

        List<String> materias = new ArrayList<>();

        materias.add("SIS-414 Tecnologías Emergentes");
        materias.add("SIS-518 Taller de Base de Datos");
        materias.add("SIS-420 Sistemas Digitales");
        materias.add("SIS-517 Análisis de Sistemas II");
        materias.add("SIS-443 Investigación Operativa I");

        datos.put("Materias Programadas", materias);

        return datos;
    }
}