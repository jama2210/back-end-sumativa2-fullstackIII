package sumativa3back.sum3.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "ROLES")
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Rol {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rol_seq")
    @SequenceGenerator(name = "rol_seq", sequenceName = "ROL_SEQ", allocationSize = 1)
    @Column(name = "ID_ROL")
    private Long idRol;

    @Column(name = "NOMBRE", unique = true, nullable = false)
    private String nombre;

    @Column(name = "DESCRIPCION")
    private String descripcion;
}
