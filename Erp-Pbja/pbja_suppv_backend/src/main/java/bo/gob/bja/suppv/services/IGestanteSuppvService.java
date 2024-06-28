package bo.gob.bja.suppv.services;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.suppv.entitiesSecondary.GestanteSuppv;

public interface IGestanteSuppvService {

    public List<GestanteSuppv> buscaDatosPersonaGestanteBja(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaDatosPersonaGestanteBjaPic(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaDatosPersonaTitularGestantePic(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaDatosPersonaElegible(String documento, Date nacimiento);

    public List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento);

    public void updateDataBeneficiaria(String primerNombre, String segundoNombre, String tercerNombre,
            String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
            String nroDocumento);

    void updateDataBeneficiariaBJA(String primerNombre, String segundoNombre, String tercerNombre,
            String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
            String nroDocumento, Long tipoDocumentoIdentidad, Long idLugarExpedido, String sexo, String celular, Integer idEstadoCivil);

    public void updateDataBeneficiaria(String primerNombre, String segundoNombre, String tercerNombre,
            String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
            String numeroDocumento, Long expedicion, String ci);
}
