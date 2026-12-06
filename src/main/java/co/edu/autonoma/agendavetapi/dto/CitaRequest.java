package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Datos que el cliente envía para crear o reprogramar una cita. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CitaRequest {

    /** ID de la mascota que recibirá la atención. */
    @NotNull(message = "La mascota es obligatoria")
    @Positive(message = "El id debe ser positivo")
    private Integer mascotaId;
    /** ID del profesional que atenderá la cita. */
    @NotNull(message = "El profesional es obligatorio")
    @Positive(message = "El id debe ser positivo")
    private Integer profesionalId;
    /** ID del servicio; su duración determina la fecha final. */
    @NotNull(message = "El servicio es obligatorio")
    @Positive(message = "El id debe ser positivo")
    private Integer servicioId;
    /** ID del bloque de disponibilidad donde se agenda. */
    @NotNull(message = "La disponibilidad es obligatoria")
    @Positive(message = "El id debe ser positivo")
    private Integer disponibilidadId;
    /** Momento inicial de la cita, incluyendo zona horaria. */
    @NotNull(message = "La fecha de inicio es obligatoria")
    private OffsetDateTime fechaInicio;
    /** Nota breve de carácter administrativo; no usar para historia clínica. */
    @Size(max = 255, message = "Las notas no pueden superar 255 caracteres")
    private String notas;

}
