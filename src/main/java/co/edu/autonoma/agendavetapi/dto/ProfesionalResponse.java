package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AccessLevel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import co.edu.autonoma.agendavetapi.entities.ProfesionalEntity;
import co.edu.autonoma.agendavetapi.entities.ServicioEntity;

/** Datos de un profesional junto con los IDs de sus servicios asociados. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProfesionalResponse {

    private Integer id;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String correo;
    @Getter(AccessLevel.NONE)
    private boolean activo;
    private List<Integer> serviciosIds;

    public boolean getActivo() {
        return activo;
    }

    /** Convierte la entidad y sus servicios a una respuesta JSON. */
    public static ProfesionalResponse desde(ProfesionalEntity profesional) {
        List<Integer> serviciosIds = new ArrayList<>();
        for (ServicioEntity servicio : profesional.getServicios()) {
            serviciosIds.add(servicio.getId());
        }
        Collections.sort(serviciosIds);
        return new ProfesionalResponse(profesional.getId(), profesional.getNombre(), profesional.getApellido(),
                profesional.getEspecialidad(), profesional.getCorreo(), profesional.isActivo(), serviciosIds);
    }

}
