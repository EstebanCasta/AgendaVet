package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import co.edu.autonoma.agendavetapi.entities.EstadoCita;
import co.edu.autonoma.agendavetapi.entities.HistorialEstadoCitaEntity;

/** Cambio de estado de una cita que se devuelve al consultar su historial. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HistorialEstadoCitaResponse {

    private Integer id;
    private Integer citaId;
    private EstadoCita estadoAnterior;
    private EstadoCita estadoNuevo;
    private OffsetDateTime fechaCambio;

    /** Convierte el movimiento persistido en un DTO sin exponer la entidad. */
    public static HistorialEstadoCitaResponse desde(HistorialEstadoCitaEntity historial) {
        return new HistorialEstadoCitaResponse(historial.getId(), historial.getCita().getId(),
                historial.getEstadoAnterior(), historial.getEstadoNuevo(), historial.getFechaCambio());
    }

}
