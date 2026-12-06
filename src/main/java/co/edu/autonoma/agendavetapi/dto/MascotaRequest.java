package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/** Datos que el cliente envía para crear o actualizar una mascota. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MascotaRequest {

    @NotNull(message = "El responsable es obligatorio")
    @Positive(message = "El id del responsable debe ser positivo")
    /** ID del responsable al que pertenece la mascota. */
    private Integer responsableId;
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
    private String nombre;
    @NotBlank(message = "La especie es obligatoria")
    @Size(max = 50, message = "La especie no puede superar 50 caracteres")
    private String especie;
    @Size(max = 80, message = "La raza no puede superar 80 caracteres")
    private String raza;
    @Size(max = 10, message = "El sexo no puede superar 10 caracteres")
    private String sexo;
    private LocalDate fechaNacimiento;
    private Boolean activa;

}
