package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.pbjaGerencial.daoSecondary.IActivacionPagosMontosDeptosDTODao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.GestionDeptosActivados;
import bo.gob.bja.pbjaGerencial.services.IActivacionPagosMontosDeptosDTOService;

@Service
public class IActivacionPagosMontosDeptosDTOServiceImpl  implements IActivacionPagosMontosDeptosDTOService{

    @Autowired
    private IActivacionPagosMontosDeptosDTODao activacionPagosMontosDeptosDTODao;

    @Override
    public List<GestionDeptosActivados> listGestionDepto(Integer gestion) {
        return activacionPagosMontosDeptosDTODao.listGestionDepto(gestion);
    }
    
    
}
