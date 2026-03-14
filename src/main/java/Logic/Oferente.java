package Logic;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@org.springframework.stereotype.Component

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//trabajadores buscando el empleo
public class Oferente {
    @Id
    private String id;
    private String nombre;
    private String telefono;
    private String correoElectronico;
}
