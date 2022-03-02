package bo.gob.pbja.bancarizacion.daoSecondary;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.pbja.bancarizacion.entitiesSecondary.Persona;

public interface IPersonaDao extends JpaRepository<Persona, Long>{
	
    @Query(value = "select cast(Id as bigint) as Id, cast(NombreCompleto as text) as NombreCompleto, cast(DocumentoIdentidad as text) as DocumentoIdentidad, \n"
    		+ "COALESCE(cast(REPLACE(CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(CodigoUnico as bigint) CodigoUnico, cast(PrimerNombre as text) as PrimerNombre, \n"
    		+ "cast(SegundoNombre as text) as SegundoNombre, cast(TercerNombre as text) as TercerNombre,\n"
    		+ "cast(PrimerApellido as text) as PrimerApellido, cast(SegundoApellido as text) as SegundoApellido, \n"
    		+ "cast(TercerApellido as text) as TercerApellido, cast(FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(AbonoCuenta as text) as AbonoCuenta \n"
    		+ "from BJACENTRAL.dbo.Madres \n"
    		+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and EstadoRegistro !=2  and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0 \n"
    		+ "union all \n"
    		+ "select cast(Id as bigint) as Id, cast(NombreCompleto as text) as NombreCompleto, cast(DocumentoIdentidad as text) as DocumentoIdentidad, \n"
    		+ "COALESCE(cast(REPLACE(CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(CodigoUnico as bigint) CodigoUnico, cast(PrimerNombre as text) as PrimerNombre, \n"
    		+ "cast(SegundoNombre as text) as SegundoNombre, cast(TercerNombre as text) as TercerNombre,\n"
    		+ "cast(PrimerApellido as text) as PrimerApellido, cast(SegundoApellido as text) as SegundoApellido, \n"
    		+ "cast(TercerApellido as text) as TercerApellido, cast(FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(AbonoCuenta as text) as AbonoCuenta \n"
    		+ "from BJACENTRAL.dbo.Tutores \n"
    		+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like CONCAT('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and EstadoRegistro !=2 and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0" ,
    		countQuery = "select count(mt.id)\n"
    				+ "from (\n"
    				+ "select cast(Id as bigint) as Id\n"
    				+ "from BJACENTRAL.dbo.Madres \n"
    				+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and EstadoRegistro !=2  and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0 \n"
    				+ "union all \n"
    				+ "select cast(Id as bigint) as Id \n"
    				+ "from BJACENTRAL.dbo.Tutores \n"
    				+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like CONCAT('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and EstadoRegistro !=2 and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0\n"
    				+ ") mt",
    		nativeQuery = true)
    Page<Persona> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda, String estado);
    
    @Modifying
    @Transactional
    @Query(value = "update BJACENTRAL.dbo.Madres set AbonoCuenta = :estado where Id = :id  and CodigoUnico  = :codigoUnico ;\n"
    		+ "update BJACENTRAL.dbo.Tutores set AbonoCuenta = :estado where Id = :id  and CodigoUnico  = :codigoUnico ; ", nativeQuery = true)
    void updatePersonaAbonoCuenta(Long id, Long codigoUnico, String estado);
}
