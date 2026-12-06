package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AccessLevel;

import co.edu.autonoma.agendavetapi.entities.ServicioEntity;

/** Datos del servicio que se devuelven en las respuestas HTTP. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServicioResponse {

    private Integer id;
    private String nombre;
    private String descripcion;
    private Integer duracionMinutos;
    @Getter(AccessLevel.NONE)
    private boolean activo;

    public boolean getActivo() {
        return activo;
    }

    /** Convierte una entidad de servicio al formato de salida de la API. */
    public static ServicioResponse desde(ServicioEntity servicio) {
        return new ServicioResponse(servicio.getId(), servicio.getNombre(), servicio.getDescripcion(),
                servicio.getDuracionMinutos(), servicio.isActivo());
    }

}
