package bo.gob.bja.suppv.implement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IPaqueteHabilitadoDao;
import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entitiesDtos.DetallePaqueteDTO;
import bo.gob.bja.suppv.entitiesDtos.PackageToActivateDTO;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;

@Service
public class PaqueteHabilitadoServiceImpl implements IPaqueteHabilitadoService {

    @Autowired
    private IPaqueteHabilitadoDao paqueteHabilitadoDao;

    @Override
    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado) {
        return paqueteHabilitadoDao.save(paqueteHabilitado);
    }

    @Override
    public List<PaqueteHabilitado> findPaqueteHabilitadosBySubsidio(Long idSubsidio) {
        return paqueteHabilitadoDao.findPaqueteHabilitadosBySubsidio(idSubsidio);
    }

    @Override
    public PaqueteHabilitado findPrimerPaqueteHabilitadoBySubsidio(Long idSubsidio) {
        return paqueteHabilitadoDao.findPrimerPaqueteHabilitadoBySubsidio(idSubsidio);
    }

    @Override
    public PaqueteHabilitado findByid(Long id) {
        return paqueteHabilitadoDao.findById(id).orElse(null);
    }

    @Override
    public PaqueteHabilitado verificarPrimerPaquete(Long idSubsidio) {
        return paqueteHabilitadoDao.verificarPrimerPaquete(idSubsidio);
    }

    @Override
    public PaqueteHabilitado findByIdPaqueteHabilitadoAndEstado(Long idPaquete, String estado) {
        return paqueteHabilitadoDao.findByIdPaqueteHabilitadoAndEstado(idPaquete, estado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PackageToActivateDTO> getAllPackageToActive(LocalDate fechaInicial, LocalDate fechaFinal) {

        List<Object[]> packagesToActiveDTO = paqueteHabilitadoDao.getAllPackageToActive(fechaInicial, fechaFinal);
        List<PackageToActivateDTO> packagesToActive = new ArrayList<PackageToActivateDTO>();

        for (Object[] dataPackage : packagesToActiveDTO) {

            PackageToActivateDTO packageToActive = new PackageToActivateDTO();

            packageToActive.setNroDocumento(dataPackage[0].toString());
            packageToActive.setFechaNacimiento(LocalDate.parse(dataPackage[1].toString()));
            packageToActive.setNombreCompleto(dataPackage[2].toString());
            packageToActive.setFechaHabilitacion(LocalDate.parse(dataPackage[3].toString()));
            packageToActive.setNumeroFormulario(dataPackage[4].toString());
            packageToActive.setNumeroPaquete(Integer.parseInt(dataPackage[5].toString()));

            packagesToActive.add(packageToActive);
        }
        return packagesToActive;
    }

    @Override
    public PaqueteHabilitado getFechaUltimoPaquete(Long idSubsidio) {
        return paqueteHabilitadoDao.getFechaUltimoPaquete(idSubsidio);
    }

    @Override
    public List<DetallePaqueteDTO> getDetallePaquetesHabilitados(Long idSubsidio) {

        List<Object[]> datos = paqueteHabilitadoDao.getDetallePaquetesHabilitados(idSubsidio);
        List<DetallePaqueteDTO> paquetesHabilitados = new ArrayList<DetallePaqueteDTO>();

        for (Object[] objeto : datos) {
            DetallePaqueteDTO paqueteHabilitado = new DetallePaqueteDTO();

            paqueteHabilitado.setEstado(objeto[0].toString());
            paqueteHabilitado.setIdPaqueteHabilitado(Long.parseLong(objeto[1].toString()));
            paqueteHabilitado.setArea(objeto[2].toString());
            paqueteHabilitado.setNumeroPaquete(Integer.parseInt(objeto[3].toString()));
            paqueteHabilitado.setFechaVigente(LocalDate.parse(objeto[4].toString()));
            paqueteHabilitado.setPuntoDistribucion(objeto[5].toString());
            paqueteHabilitado.setFechaEntrega(objeto[6].toString());
            paqueteHabilitado.setHoraEntrega(objeto[7].toString());
            paqueteHabilitado.setEntregaBrigada(Boolean.parseBoolean(objeto[8].toString()));

            paquetesHabilitados.add(paqueteHabilitado);
        }
        return paquetesHabilitados;
    }

    @Override
    public List<PaqueteHabilitado> verificarPaqueteHabilitado(Long idSubsidio, Integer nroPaquete) {
        return paqueteHabilitadoDao.verificarPaqueteHabilitado(idSubsidio, nroPaquete);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PackageToActivateDTO> paquetesHabilitadoNoVigentes(String usuarioCreacion,Integer param) {

        List<Object[]> packagesToActiveDTO = paqueteHabilitadoDao.paquetesHabilitadoNoVigentes(usuarioCreacion, param);
        List<PackageToActivateDTO> packagesToActive = new ArrayList<PackageToActivateDTO>();

        for (Object[] dataPackage : packagesToActiveDTO) {

            PackageToActivateDTO packageToActive = new PackageToActivateDTO();

            packageToActive.setNroDocumento(dataPackage[0].toString());
            packageToActive.setFechaNacimiento(LocalDate.parse(dataPackage[1].toString()));
            packageToActive.setNombreCompleto(dataPackage[2].toString());
            packageToActive.setFechaHabilitacion(LocalDate.parse(dataPackage[3].toString()));
            packageToActive.setNumeroFormulario(dataPackage[4].toString());
            packageToActive.setNumeroPaquete(Integer.parseInt(dataPackage[5].toString()));

            packagesToActive.add(packageToActive);
        }
        return packagesToActive;
    }
}
