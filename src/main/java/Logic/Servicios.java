package Logic;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@org.springframework.stereotype.Service

//spring
public class Servicios {
    @Autowired
    private Servicios servicios;

    public List<Oferente> getAllOferentes() {
       return servicios.getAllOferentes();
    }

    public void addOferente(Oferente oferente) {
        /*if(servicios.existeId(oferente.getId())){ //por hacer
            throw new IllegalArgumentException("El ID ya existe");
        } else {
            servicios.addOferente(oferente);
        }*/
    }
}
