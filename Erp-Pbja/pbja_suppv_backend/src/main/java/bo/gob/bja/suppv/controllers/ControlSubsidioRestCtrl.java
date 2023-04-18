package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.ControlSubsidio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.services.IControlSubsidioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api")
public class ControlSubsidioRestCtrl {

    @Autowired
    private IControlSubsidioService controlSubsidioService;

    @GetMapping("/controlSubsidio/{id}")
    public ControlSubsidio show(@PathVariable Long id) {
        return controlSubsidioService.findById(id);
    }

}
