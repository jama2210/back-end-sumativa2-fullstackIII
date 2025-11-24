package sumativa3back.sum3.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.Set; 
import java.util.HashSet; 

@Entity
@Table(name = "LABORATORIOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Laboratorio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "lab_seq")
    @SequenceGenerator(name = "lab_seq", sequenceName = "LAB_SEQ", allocationSize = 1)
    @Column(name = "ID_LABORATORIO")
    private Long idLaboratorio;

    @Column(name = "NOMBRE", nullable = false, unique = true)
    private String nombre; 

    @Column(name = "DIRECCION", nullable = false)
    private String direccion;
    
    @Column(name = "TELEFONO")
    private String telefono;

    @Column(name = "ESTADO")
    private String estado;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
        name = "LABORATORIO_ANALISIS",
        joinColumns = @JoinColumn(name = "ID_LABORATORIO"),
        inverseJoinColumns = @JoinColumn(name = "ID_ANALISIS")
    )
    private Set<TipoAnalisis> tiposAnalisis = new HashSet<>();
}