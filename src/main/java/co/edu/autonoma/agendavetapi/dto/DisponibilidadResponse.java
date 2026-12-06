package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import co.edu.autonoma.agendavetapi.entities.DisponibilidadEntity;

/** Datos públicos de un bloque de disponibilidad. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DisponibilidadResponse {

    private Integer id;
    private Integer profesionalId;
    private OffsetDateTime fechaInicio;
    private OffsetDateTime fechaFin;

    /** Convierte la entidad y la relación con el profesional a IDs sencillos. */
    public static DisponibilidadResponse desde(DisponibilidadEntity disponibilidad) {
        return new DisponibilidadResponse(disponibilidad.getId(), disponibilidad.getProfesional().getId(),
                disponibilidad.getFechaInicio(), disponibilidad.getFechaFin());
    }

}
