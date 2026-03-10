package co.vinni.mavenguijpa.servicios;

import co.vinni.mavenguijpa.entidades.Animal;
import co.vinni.mavenguijpa.entidades.Dueno;
import co.vinni.mavenguijpa.repositorios.AnimalRepositorio;
import co.vinni.mavenguijpa.repositorios.DuenoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
/**
 * @Author Vinni - 2026
 */

@Service
@Transactional
public class AnimalServicio {
    @Autowired
    private AnimalRepositorio animalRepositorio;

    @Autowired
    private DuenoRepositorio duenoRepositorio;

    public Animal registrarAnimalConDueno(Animal animal, Dueno duenoAsignado){
        Dueno duenoBuscar = duenoRepositorio.findByIdentificacion(duenoAsignado.getIdentificacion())
                .orElseGet(()->{
                    Dueno nuevo = Dueno
                            .builder()
                            .identificacion(duenoAsignado.getIdentificacion())
                            .build();
                    return nuevo;
                        }

                );
        duenoBuscar.setNombreCompleto(duenoAsignado.getNombreCompleto());
        animal.setDueno(duenoBuscar);
        return animalRepositorio.save(animal);
    }

    public Animal buscarAnimalPorID(Long id){
        return animalRepositorio.findById(id).orElse(null);
    }
    public List<Animal> consultarTodos(){
        return animalRepositorio.findAll();
    }

}
