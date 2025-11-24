package sumativa3back.sum3.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "USUARIOS")
@Data 
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuario_seq")
    @SequenceGenerator(name = "usuario_seq", sequenceName = "USUARIO_SEQ", allocationSize = 1)
    @Column(name = "ID_USUARIO")
    private Long idUsuario;

    @Column(name = "NOMBRE_COMPLETO", nullable = false)
    private String nombreCompleto;

    @Column(name = "EMAIL", unique = true, nullable = false)
    private String email;

    @Column(name = "CONTRASENA", nullable = false)
    private String contrasena; 

    @ManyToOne(fetch = FetchType.EAGER) 
    @JoinColumn(name = "ID_ROL", nullable = false)
    private Rol rol;
    
    @Column(name = "TELEFONO")
    private String telefono;
}
