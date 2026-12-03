package uy.automotorax.auto;

import java.util.Locale;

final class Matricula {

    private Matricula() {
    }

    /** "sba1234" o "SBA 1234" → "SBA 1234". El formato ya lo validó @Pattern. */
    static String normalizar(String texto) {
        String limpia = texto.replaceAll("\\s+", "").toUpperCase(Locale.ROOT);
        return limpia.substring(0, 3) + " " + limpia.substring(3);
    }
}
