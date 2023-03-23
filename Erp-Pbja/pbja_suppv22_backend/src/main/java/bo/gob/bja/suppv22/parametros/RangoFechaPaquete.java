package bo.gob.bja.suppv22.parametros;
import lombok.Data;

@Data
public class RangoFechaPaquete {
    private int numeroPaquete;
    private String fechaDesde;
    private String fechaHasta;
}
