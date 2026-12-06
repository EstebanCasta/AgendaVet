package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import co.edu.autonoma.agendavetapi.entities.CitaEntity;
import co.edu.autonoma.agendavetapi.entities.EstadoCita;

/** Datos de una cita que la API devuelve al cliente. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CitaResponse {

    /** Identificador generado para la cita. */
    private Integer id;
    /** Identificadores de los registros relacionados con la cita. */
    private Integer mascotaId;
    private Integer profesionalId;
    private Integer servicioId;
    private Integer disponibilidadId;
    /** Inicio y fin calculado de la atención. */
    private OffsetDateTime fechaInicio;
    private OffsetDateTime fechaFin;
    /** Estado vigente y nota breve asociada a la cita. */
    private EstadoCita estado;
    private String notas;
    /** Fechas de creación y última actualización del registro. */
    private OffsetDateTime fechaCreacion;
    private OffsetDateTime fechaActualizacion;

    /** Convierte la entidad persistida al DTO que se serializa como JSON. */
    public static CitaResponse desde(CitaEntity cita) {
        return new CitaResponse(cita.getId(), cita.getMascota().getId(), cita.getProfesional().getId(),
                cita.getServicio().getId(), cita.getDisponibilidad().getId(), cita.getFechaInicio(),
                cita.getFechaFin(), cita.getEstado(), cita.getNotas(), cita.getFechaCreacion(),
                cita.getFechaActualizacion());
    }

}
