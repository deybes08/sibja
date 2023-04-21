package bo.gob.bja.suppv.utils;

public class Utils {

    public static synchronized Integer generarNroFormulario(Integer nroFormulario) {
        Integer contador = nroFormulario == null ? 0 : nroFormulario;
        contador++;
        return contador;
    }

}
