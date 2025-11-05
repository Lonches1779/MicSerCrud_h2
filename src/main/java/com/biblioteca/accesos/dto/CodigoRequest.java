package com.biblioteca.accesos.dto;
import com.biblioteca.accesos.validation.CodigoValido;
import jakarta.validation.constraints.NotBlank;
public class CodigoRequest {
 @NotBlank @CodigoValido
 private String codigo;
 public String getCodigo(){return codigo;}
 public void setCodigo(String c){this.codigo=c;}
}