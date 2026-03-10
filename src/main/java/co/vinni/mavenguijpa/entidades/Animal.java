package co.vinni.mavenguijpa.entidades;

import jakarta.persistence.*;
import lombok.*;
/**
 * @Author Vinni - 2026
 */

@Entity
@Table(name = "animales")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    @Enumerated(EnumType.STRING)
    private TipoAnimal tipo;
    private int edad;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "id_dueno")
    private Dueno dueno;
}
