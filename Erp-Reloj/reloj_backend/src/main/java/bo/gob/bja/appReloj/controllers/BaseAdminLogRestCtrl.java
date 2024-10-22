package bo.gob.bja.appReloj.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.appReloj.entitiesSecondary.BaseAdminLog;
import bo.gob.bja.appReloj.services.IBaseAdminLogService;

@RestController
@RequestMapping("/api")
public class BaseAdminLogRestCtrl {
    

    @Autowired
    private IBaseAdminLogService baseAdminLogService;
    
    @GetMapping("/baseAdminLog")
    public List<BaseAdminLog> index(){
        return baseAdminLogService.findAll();
    }
}
