package co.vinni.mavenguijpa.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
/**
 * @Author Vinni - 2026
 */

@Entity
@Table(name = "duenos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dueno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long identificacion;
    private String nombreCompleto;

    @OneToMany(mappedBy = "dueno", cascade = CascadeType.ALL,  orphanRemoval = true)
    private List<Animal> mascotas;


}
