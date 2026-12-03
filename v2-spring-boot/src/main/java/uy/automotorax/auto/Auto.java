package uy.automotorax.auto;

import java.math.BigDecimal;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import uy.automotorax.error.ConflictoException;

@Entity
@Table(name = "autos")
public class Auto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 8)
    private String matricula;

    @Column(nullable = false, length = 60)
    private String modelo;

    @Column(nullable = false, length = 30)
    private String color;

    @Column(nullable = false)
    private int anio;

    @Column(name = "costo_diario", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoDiario;

    // VARCHAR y no ENUM nativo de MySQL: agregar un estado no exige alterar la columna.
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private EstadoAuto estado = EstadoAuto.DISPONIBLE;

    // Bloqueo optimista: si dos administradores editan el mismo auto a la vez, el segundo recibe 409.
    @Version
    private long version;

    protected Auto() {
        // para JPA
    }

    public Auto(String matricula, String modelo, String color, int anio, BigDecimal costoDiario) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.anio = anio;
        this.costoDiario = costoDiario;
    }

    public void actualizar(String matricula, String modelo, String color, int anio, BigDecimal costoDiario) {
        this.matricula = matricula;
        this.modelo = modelo;
        this.color = color;
        this.anio = anio;
        this.costoDiario = costoDiario;
    }

    public void alquilar() {
        if (estado != EstadoAuto.DISPONIBLE) {
            throw new ConflictoException(
                    "El auto " + matricula + " no está disponible: está " + estado.descripcion() + ".");
        }
        estado = EstadoAuto.ALQUILADO;
    }

    public void devolver() {
        estado = EstadoAuto.DISPONIBLE;
    }

    /** Mantenimiento y vuelta a disponible. Pasar a alquilado solo se hace con un alquiler. */
    public void cambiarEstado(EstadoAuto nuevo) {
        if (nuevo == EstadoAuto.ALQUILADO) {
            throw new ConflictoException("Un auto pasa a alquilado solo con un alquiler (POST /api/alquileres).");
        }
        if (estado == EstadoAuto.ALQUILADO) {
            throw new ConflictoException("El auto " + matricula + " está alquilado: primero registrá la devolución.");
        }
        estado = nuevo;
    }

    public Long getId() {
        return id;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getModelo() {
        return modelo;
    }

    public String getColor() {
        return color;
    }

    public int getAnio() {
        return anio;
    }

    public BigDecimal getCostoDiario() {
        return costoDiario;
    }

    public EstadoAuto getEstado() {
        return estado;
    }
}
