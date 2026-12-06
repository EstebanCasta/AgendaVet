package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import co.edu.autonoma.agendavetapi.entities.EstadoCita;
import jakarta.validation.constraints.NotNull;

/** JSON de entrada para solicitar un cambio de estado de una cita. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CambioEstadoCitaRequest {

    /** Estado destino; debe ser uno de los valores de EstadoCita. */
    @NotNull(message = "El nuevo estado es obligatorio")
    private EstadoCita estado;

}
