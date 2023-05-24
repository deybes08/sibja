package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.TestSubsidio;

public interface ITestSubsidioService {

    public TestSubsidio save(TestSubsidio testSubsidio);
    
    public TestSubsidio getNroUltimoFormulario();
}
