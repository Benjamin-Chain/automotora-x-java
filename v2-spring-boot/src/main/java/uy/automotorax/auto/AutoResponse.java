package uy.automotorax.auto;

import java.math.BigDecimal;

public record AutoResponse(Long id, String matricula, String modelo, String color, int anio,
        BigDecimal costoDiario, EstadoAuto estado) {

    public static AutoResponse de(Auto auto) {
        return new AutoResponse(auto.getId(), auto.getMatricula(), auto.getModelo(), auto.getColor(),
                auto.getAnio(), auto.getCostoDiario(), auto.getEstado());
    }
}
