package bo.gob.bja.observations.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.observations.entitiesSecondary.Holder;

public interface IHolderDao extends JpaRepository<Holder, Integer>{

    @Query(value = "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido,\n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, Documento as codigoDocumento, Expedido as extencionDocumento, Fecha as fechaNacimiento, sexo, celular, \n"
    		+ "coalesce(Observacion,null,'') as codigoObservacion, coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(Campo16,null,'') as campo00, coalesce(Campo17,null,'') as campo01, coalesce(Campo18,null,'') as campo02, '2015' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.[PBTITULAR-201512] WHERE Documento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2016' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR_2016_27032017 WHERE codigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2017' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR_2017 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2018' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR_2018 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2019' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR_2019 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2020' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR_2020 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2021' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR03022022 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2022' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR16012023 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2023' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR23012024 WHERE CodigoDocumento=:ci \n"
    		+ "union \n"
    		+ "select codigoUnico, municipio, coalesce(primerApellido,null,'') as primerApellido, coalesce(segundoApellido,null,'') as segundoApellido, coalesce(tercerApellido,null,'') as tercerApellido, \n"
    		+ "coalesce(nombres,null,'') as nombres, tipoDocumento, codigoDocumento, extencionDocumento, fechaNacimiento, sexo, celular, coalesce(codigoObservacion,null,'') as codigoObservacion, \n"
    		+ "coalesce(mensaje,null,'') as mensaje, transaccion, coalesce(campo00,null,'') as campo00, coalesce(campo01,null,'') as campo01, coalesce(campo02,null,'') as campo02,'2024' as gestion \n"
    		+ "from BDRetornoSintesis.dbo.PBTITULAR WHERE CodigoDocumento=:ci "  ,nativeQuery = true)
    List<Object[]> listObservationBeneficiaryHistoryIEC(String  ci); 

}
