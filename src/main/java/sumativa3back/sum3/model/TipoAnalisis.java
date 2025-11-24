package sumativa3back.sum3.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "TIPOS_ANALISIS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoAnalisis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "analisis_seq")
    @SequenceGenerator(name = "analisis_seq", sequenceName = "ANALISIS_SEQ", allocationSize = 1)
    @Column(name = "ID_ANALISIS")
    private Long idAnalisis;

    @Column(name = "NOMBRE", nullable = false, unique = true)
    private String nombre; 

    @Column(name = "DESCRIPCION")
    private String descripcion;
    
    @Column(name = "COSTO")
    private Double costo;
}
