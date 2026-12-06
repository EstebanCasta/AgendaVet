package co.edu.autonoma.agendavetapi.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/** Respuesta simple del endpoint que comprueba el estado de la API. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EstadoResponse {

    private String servicio;
    private String estado;

}
