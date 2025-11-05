package com.biblioteca.accesos.controller;
import com.biblioteca.accesos.dto.CodigoRequest;
import com.biblioteca.accesos.service.AccesoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/accesos")
public class AccesoController{
 private final AccesoService service;
 public AccesoController(AccesoService s){this.service=s;}
 @PostMapping("/entrada") public ResponseEntity<Void> entrada(@Valid @RequestBody CodigoRequest req){
  service.registrarEntrada(req.getCodigo()); return ResponseEntity.noContent().build();
 }
 @PostMapping("/salida") public ResponseEntity<String> salida(@Valid @RequestBody CodigoRequest req){
  service.registrarSalida(req.getCodigo());
  return ResponseEntity.ok("Usuario "+req.getCodigo()+" salió correctamente");
 }
 @GetMapping("/ocupacion") public String ocup(){return "Ocupación actual: "+service.ocupacion()+"/25";}
}