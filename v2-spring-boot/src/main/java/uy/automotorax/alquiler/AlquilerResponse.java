package uy.automotorax.alquiler;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AlquilerResponse(Long id, String cedula, String cliente, Long autoId, String matricula,
        String modelo, LocalDate desde, LocalDate hasta, LocalDate devueltoEl, BigDecimal costoTotal,
        EstadoAlquiler estado) {

    public static AlquilerResponse de(Alquiler alquiler) {
        return new AlquilerResponse(alquiler.getId(), alquiler.getCliente().getCedula(),
                alquiler.getCliente().nombreCompleto(), alquiler.getAuto().getId(),
                alquiler.getAuto().getMatricula(), alquiler.getAuto().getModelo(), alquiler.getDesde(),
                alquiler.getHasta(), alquiler.getDevueltoEl(), alquiler.getCostoTotal(), alquiler.getEstado());
    }
}
