package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/** Datos enviados para registrar o reemplazar un bloque de disponibilidad. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DisponibilidadRequest {

    /** ID del profesional propietario del bloque. */
    @NotNull(message = "El profesional es obligatorio")
    @Positive(message = "El id del profesional debe ser positivo")
    private Integer profesionalId;
    /** Inicio y fin del rango disponible; deben incluir zona horaria. */
    @NotNull(message = "La fecha de inicio es obligatoria")
    private OffsetDateTime fechaInicio;
    @NotNull(message = "La fecha de fin es obligatoria")
    private OffsetDateTime fechaFin;

}
