package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Datos recibidos para crear o reemplazar un servicio del catálogo. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServicioRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String nombre;
    @Size(max = 255, message = "La descripción no puede superar 255 caracteres")
    private String descripcion;
    @Positive(message = "La duración debe ser mayor que cero")
    /** Tiempo en minutos usado para calcular la duración de la cita. */
    private Integer duracionMinutos;
    private Boolean activo;

}
