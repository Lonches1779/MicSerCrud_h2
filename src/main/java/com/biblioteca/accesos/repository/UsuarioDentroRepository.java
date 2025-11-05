package com.biblioteca.accesos.repository;
import com.biblioteca.accesos.entity.UsuarioDentro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface UsuarioDentroRepository extends JpaRepository<UsuarioDentro,Long>{
 Optional<UsuarioDentro> findByCodigo(String codigo);
 boolean existsByCodigo(String codigo);
 void deleteByCodigo(String codigo);
 long count();
}