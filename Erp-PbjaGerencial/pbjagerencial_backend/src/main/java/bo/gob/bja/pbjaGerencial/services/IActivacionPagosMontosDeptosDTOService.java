package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.GestionDeptosActivados;

public interface IActivacionPagosMontosDeptosDTOService {
    List<GestionDeptosActivados> listGestionDepto(Integer gestion);   
}
