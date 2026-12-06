package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import co.edu.autonoma.agendavetapi.entities.ResponsableEntity;

/** Datos del responsable que la API devuelve al cliente. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponsableResponse {

    private Integer id;
    private String nombre;
    private String apellido;
    private String tipoDocumento;
    private String numeroDocumento;
    private String telefono;
    private String correo;
    private OffsetDateTime fechaRegistro;

    /** Convierte la entidad de responsable a su DTO de salida. */
    public static ResponsableResponse desde(ResponsableEntity responsable) {
        return new ResponsableResponse(responsable.getId(), responsable.getNombre(), responsable.getApellido(),
                responsable.getTipoDocumento(), responsable.getNumeroDocumento(), responsable.getTelefono(),
                responsable.getCorreo(), responsable.getFechaRegistro());
    }

}
