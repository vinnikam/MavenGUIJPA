package co.vinni.mavenguijpa.servicios;

import co.vinni.mavenguijpa.entidades.Dueno;
import co.vinni.mavenguijpa.repositorios.DuenoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
/**
 * @Author Vinni - 2026
 */

@Service
public class DuenoServicio {
    @Autowired
    DuenoRepositorio duenoRepositorio;

    public Dueno consultarPorIdentificacion(Long identificacion){
        return duenoRepositorio.findByIdentificacion(identificacion).orElse(null);

    }

}
