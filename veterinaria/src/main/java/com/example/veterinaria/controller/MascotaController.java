package com.example.veterinaria.controller;

import com.example.veterinaria.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class MascotaController {

    private List<Mascota> mascotas = new ArrayList<>();

    public MascotaController() {
        mascotas.add(new Mascota(1L, "Luna", "Perro", LocalDate.of(2023, 5, 10), "Carlos Pérez"));
        mascotas.add(new Mascota(2L, "Michi", "Gato", LocalDate.of(2021, 8, 3), "Ana Torres"));
        mascotas.add(new Mascota(3L, "Rocky", "Perro", LocalDate.of(2024, 1, 20), "Juan López"));
    }

    @GetMapping("/mascotas")
    public ResponseEntity<List<Mascota>> obtenerMascotas() {
        return ResponseEntity.ok(mascotas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota> obtenerMascotaPorId(@PathVariable Long id){

        for(Mascota mascota : mascotas){
            if(mascota.getId().equals(id)){
                return ResponseEntity.ok(mascota);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/mascotas/menores")
    public ResponseEntity<List<Mascota>>obtenerMascotasMenores(@RequestParam int edad){
        List<Mascota>mascotasMenores=new ArrayList<>();

        for(Mascota mascota : mascotas){
            int edadMascota = Period.between(mascota.getFechaNacimiento(), LocalDate.now()).getYears();
            if(edadMascota < edad ){
                mascotasMenores.add(mascota);
            }
        }
        return  ResponseEntity.ok(mascotasMenores);
    }

    @PostMapping
    public ResponseEntity<Mascota>crearMascota(@RequestBody Mascota mascota){
        mascota.setId((long)(mascotas.size()+1));
        mascotas.add(mascota);

        return ResponseEntity.status(HttpStatus.CREATED).body(mascota);
    }
}
