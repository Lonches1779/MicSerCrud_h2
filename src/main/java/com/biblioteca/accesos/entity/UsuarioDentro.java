package com.biblioteca.accesos.entity;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="usuarios_dentro",uniqueConstraints=@UniqueConstraint(columnNames="codigo"))
public class UsuarioDentro{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @Column(length=8,nullable=false) private String codigo;
 @Column(nullable=false) private LocalDateTime ingreso=LocalDateTime.now();
 public UsuarioDentro(){} public UsuarioDentro(String c){this.codigo=c;}
 public Long getId(){return id;} public String getCodigo(){return codigo;}
 public void setCodigo(String c){this.codigo=c;} public LocalDateTime getIngreso(){return ingreso;}
}