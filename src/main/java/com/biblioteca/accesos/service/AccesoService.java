package com.biblioteca.accesos.service;
import com.biblioteca.accesos.entity.UsuarioDentro;
import com.biblioteca.accesos.repository.UsuarioDentroRepository;
import com.biblioteca.accesos.exception.CapacidadLlenaException;
import com.biblioteca.accesos.exception.NotFoundException;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service public class AccesoService{
 private static final long MAX=25L; private final UsuarioDentroRepository repo;
 public AccesoService(UsuarioDentroRepository r){this.repo=r;}
 @Transactional public void registrarEntrada(String codigo){
  long ocup=repo.count();
  boolean existe=repo.existsByCodigo(codigo);
  if(!existe && ocup>=MAX) throw new CapacidadLlenaException("Aforo máximo alcanzado");
  if(!existe) repo.save(new UsuarioDentro(codigo));
 }
 @Transactional public void registrarSalida(String codigo){
  if(!repo.existsByCodigo(codigo)) throw new NotFoundException("Usuario no está dentro");
  repo.deleteByCodigo(codigo);
 }
 public long ocupacion(){return repo.count();}
 public java.util.List<UsuarioDentro> listar(){return repo.findAll();}
}