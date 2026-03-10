package co.vinni.mavenguijpa.repositorios;

import co.vinni.mavenguijpa.entidades.Dueno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
/**
 * @Author Vinni - 2026
 */

public interface DuenoRepositorio extends JpaRepository<Dueno, Long> {
    Optional<Dueno> findById(Long id);
    Optional<Dueno> findByIdentificacion(Long identificacion);
}
