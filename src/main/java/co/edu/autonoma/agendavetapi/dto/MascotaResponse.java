package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AccessLevel;

import java.time.LocalDate;
import co.edu.autonoma.agendavetapi.entities.MascotaEntity;

/** Datos básicos de la mascota que se envían en las respuestas HTTP. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MascotaResponse {

    private Integer id;
    private Integer responsableId;
    private String nombre;
    private String especie;
    private String raza;
    private String sexo;
    private LocalDate fechaNacimiento;
    @Getter(AccessLevel.NONE)
    private boolean activa;

    public boolean getActiva() {
        return activa;
    }

    /** Convierte la entidad a DTO y expone al responsable solo por su ID. */
    public static MascotaResponse desde(MascotaEntity mascota) {
        return new MascotaResponse(mascota.getId(), mascota.getResponsable().getId(), mascota.getNombre(),
                mascota.getEspecie(), mascota.getRaza(), mascota.getSexo(), mascota.getFechaNacimiento(),
                mascota.isActiva());
    }

}
