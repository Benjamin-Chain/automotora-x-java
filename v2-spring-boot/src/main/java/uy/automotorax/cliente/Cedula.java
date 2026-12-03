package uy.automotorax.cliente;

/** Cédula de identidad uruguaya: normalización y dígito verificador. */
public final class Cedula {

    private static final int[] PESOS = { 2, 9, 8, 7, 6, 3, 4 };

    private Cedula() {
    }

    /** "1.234.567-2" → "12345672". */
    public static String normalizar(String texto) {
        return texto == null ? null : texto.replaceAll("[.\\-\\s]", "");
    }

    public static boolean esValida(String texto) {
        String cedula = normalizar(texto);
        if (cedula == null || !cedula.matches("\\d{7,8}")) {
            return false;
        }
        String cuerpo = cedula.substring(0, cedula.length() - 1);
        int digito = cedula.charAt(cedula.length() - 1) - '0';
        return digitoVerificador(cuerpo) == digito;
    }

    /** Recibe la cédula sin el último dígito (6 o 7 cifras). */
    public static int digitoVerificador(String cuerpo) {
        String sieteCifras = "0".repeat(7 - cuerpo.length()) + cuerpo;
        int suma = 0;
        for (int i = 0; i < PESOS.length; i++) {
            suma += (sieteCifras.charAt(i) - '0') * PESOS[i];
        }
        return (10 - suma % 10) % 10;
    }
}
