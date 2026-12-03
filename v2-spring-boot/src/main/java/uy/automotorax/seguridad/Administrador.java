package uy.automotorax.seguridad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Usuario con acceso a la gestión. En la v1 la contraseña se guardaba en texto plano; acá es un hash BCrypt. */
@Entity
@Table(name = "administradores")
public class Administrador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String usuario;

    @Column(name = "hash_contrasenia", nullable = false, length = 100)
    private String hashContrasenia;

    protected Administrador() {
        // para JPA
    }

    public Administrador(String usuario, String hashContrasenia) {
        this.usuario = usuario;
        this.hashContrasenia = hashContrasenia;
    }

    public Long getId() {
        return id;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getHashContrasenia() {
        return hashContrasenia;
    }
}
