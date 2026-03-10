package co.vinni.mavenguijpa.repositorios;

import co.vinni.mavenguijpa.entidades.Animal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
/**
 * @Author Vinni - 2026
 */

public interface AnimalRepositorio extends JpaRepository<Animal, Long> {
    @Override
    Optional<Animal> findById(Long aLong);
}
