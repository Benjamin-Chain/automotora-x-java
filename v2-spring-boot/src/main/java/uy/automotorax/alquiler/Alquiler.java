package uy.automotorax.alquiler;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import uy.automotorax.auto.Auto;
import uy.automotorax.cliente.Cliente;
import uy.automotorax.error.ConflictoException;

@Entity
@Table(name = "alquileres")
public class Alquiler {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auto_id", nullable = false)
    private Auto auto;

    @Column(nullable = false)
    private LocalDate desde;

    @Column(nullable = false)
    private LocalDate hasta;

    @Column(name = "devuelto_el")
    private LocalDate devueltoEl;

    @Column(name = "costo_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoTotal;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private EstadoAlquiler estado = EstadoAlquiler.ACTIVO;

    // Dos devoluciones simultáneas del mismo alquiler: la segunda recibe 409.
    @Version
    private long version;

    protected Alquiler() {
        // para JPA
    }

    public Alquiler(Cliente cliente, Auto auto, LocalDate desde, int dias) {
        this.cliente = cliente;
        this.auto = auto;
        this.desde = desde;
        this.hasta = desde.plusDays(dias);
        this.costoTotal = auto.getCostoDiario().multiply(BigDecimal.valueOf(dias));
    }

    public void registrarDevolucion(LocalDate fecha) {
        if (estado != EstadoAlquiler.ACTIVO) {
            throw new ConflictoException("El alquiler " + id + " ya estaba finalizado.");
        }
        estado = EstadoAlquiler.FINALIZADO;
        devueltoEl = fecha;
        auto.devolver();
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Auto getAuto() {
        return auto;
    }

    public LocalDate getDesde() {
        return desde;
    }

    public LocalDate getHasta() {
        return hasta;
    }

    public LocalDate getDevueltoEl() {
        return devueltoEl;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public EstadoAlquiler getEstado() {
        return estado;
    }
}
