package uy.automotorax.cliente;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class CedulaTest {

    @Test
    void calculaElDigitoVerificador() {
        assertThat(Cedula.digitoVerificador("1234567")).isEqualTo(2);
        assertThat(Cedula.digitoVerificador("123456")).isEqualTo(1);
    }

    @Test
    void aceptaCedulasConYSinPuntosYGuion() {
        assertThat(Cedula.esValida("1.234.567-2")).isTrue();
        assertThat(Cedula.esValida("12345672")).isTrue();
        assertThat(Cedula.esValida("123.456-1")).isTrue();
    }

    @Test
    void rechazaDigitoIncorrectoYTextoQueNoEsCedula() {
        assertThat(Cedula.esValida("12345673")).isFalse();
        assertThat(Cedula.esValida("abc")).isFalse();
        assertThat(Cedula.esValida("123")).isFalse();
        assertThat(Cedula.esValida("")).isFalse();
        assertThat(Cedula.esValida(null)).isFalse();
    }

    @Test
    void normalizaQuitandoPuntosGuionYEspacios() {
        assertThat(Cedula.normalizar(" 1.234.567-2 ")).isEqualTo("12345672");
    }
}
