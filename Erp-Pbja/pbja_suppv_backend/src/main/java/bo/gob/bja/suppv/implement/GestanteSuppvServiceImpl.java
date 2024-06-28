package bo.gob.bja.suppv.implement;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.IGestanteSuppvDao;
import bo.gob.bja.suppv.entitiesSecondary.GestanteSuppv;
import bo.gob.bja.suppv.services.IGestanteSuppvService;

@Service
public class GestanteSuppvServiceImpl implements IGestanteSuppvService {

	@Autowired
	private IGestanteSuppvDao gestanteSuppvDao;

	@Override
	@Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaGestanteBja(String documento, Date nacimiento) {
		return gestanteSuppvDao.buscaDatosPersonaGestanteBja(documento, nacimiento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaGestanteBjaPic(String documento, Date nacimiento) {
		return gestanteSuppvDao.buscaDatosPersonaGestanteBjaPic(documento, nacimiento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaTitularGestantePic(String documento, Date nacimiento) {
		return gestanteSuppvDao.buscaDatosPersonaTitularGestantePic(documento, nacimiento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<GestanteSuppv> buscaDatosPersonaElegible(String documento, Date nacimiento) {
		return gestanteSuppvDao.buscaDatosPersonaElegible(documento, nacimiento);
	}

	@Override
	@Transactional(readOnly = true)
	public List<GestanteSuppv> buscaGestanteSuppv(String documento, Date nacimiento) {
		return gestanteSuppvDao.buscaGestanteSuppv(documento, nacimiento);
	}

	@Override
	@Transactional
	public void updateDataBeneficiaria(String primerNombre, String segundoNombre, String tercerNombre,
			String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
			String nroDocumento) {

		gestanteSuppvDao.updateDataBeneficiaria(primerNombre, segundoNombre, tercerNombre, primerApellido,
				segundoApellido, tercerApellido, fechaNacimiento, nroDocumento);
	}

	@Override
	public void updateDataBeneficiariaBJA(String primerNombre, String segundoNombre, String tercerNombre,
			String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
			String nroDocumento, Long tipoDocumentoIdentidad, Long idLugarExpedido, String sexo, String celular, Integer idEstadoCivil) {

		gestanteSuppvDao.updateDataBeneficiariaBJA(primerNombre, segundoNombre, tercerNombre, primerApellido,
				segundoApellido, tercerApellido, fechaNacimiento, nroDocumento, tipoDocumentoIdentidad, idLugarExpedido,
				sexo, celular, idEstadoCivil);
	}

	public void updateDataBeneficiaria(String primerNombre, String segundoNombre, String tercerNombre,
			String primerApellido, String segundoApellido, String tercerApellido, LocalDate fechaNacimiento,
			String numeroDocumento, Long expedicion, String ci) {
				
		gestanteSuppvDao.updateDataBeneficiaria(primerNombre, segundoNombre, tercerNombre, primerApellido,
				segundoApellido, tercerApellido, fechaNacimiento, numeroDocumento, expedicion, ci);
	}
}
