package sumativa3back.sum3.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "RESULTADOS_ANALISIS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResultadoAnalisis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "resultado_seq")
    @SequenceGenerator(name = "resultado_seq", sequenceName = "RESULTADO_SEQ", allocationSize = 1)
    @Column(name = "ID_RESULTADO")
    private Long idResultado;

    @Column(name = "ID_USUARIO", nullable = false)
    private Long idUsuario; 

    @Column(name = "ID_LABORATORIO", nullable = false)
    private Long idLaboratorio;

    @Column(name = "ID_ANALISIS", nullable = false)
    private Long idAnalisis;

    @Column(name = "FECHA_EMISION", nullable = false)
    private LocalDateTime fechaEmision;

    @Column(name = "VALOR_RESULTADO")
    private String valorResultado; 

    @Column(name = "ESTADO_CLINICO", nullable = false)
    private String estadoClinico; 
    
    @Column(name = "DOCUMENTO_URL")
    private String documentoUrl; 
}