package bo.gob.bja.bancarizacion.daoSecondary;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.entitiesSecondary.Persona;

public interface IPersonaDao extends JpaRepository<Persona, Long>{
	
    @Query(value = "select cast(coalesce(Id,null,0) as bigint) as Id, cast(coalesce(NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(TercerApellido,null,'') as text) as TercerApellido, cast(FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion, \n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email, \n"
    		+" CASE WHEN rtrim(ltrim(CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Madres \n"
    		+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and EstadoRegistro !=2  and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0 \n"
    		+ "union all \n"
    		+ "select cast(coalesce(t.Id,null,0) as bigint) as Id, cast(coalesce(t.NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(t.DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(t.CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(t.CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(t.PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(t.SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(t.TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(t.PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(t.SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(t.TercerApellido,null,'') as text) as TercerApellido, cast(t.FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(t.celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(t.AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion, \n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email, \n"
    		+" CASE WHEN rtrim(ltrim(t.CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Tutores t \n"
    		+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    		+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and t.EstadoRegistro !=2 and t.AbonoCuenta = :estado and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F'" ,
    		countQuery = "select count(mt.id)\n"
    				+ "from (\n"
    				+ "select cast(Id as bigint) as Id\n"
    				+ "from BJACENTRAL.dbo.Madres \n"
    				+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and EstadoRegistro !=2  and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0 \n"
    				+ "union all \n"
    				+ "select cast(t.id as bigint) as Id \n"
    				+ "from BJACENTRAL.dbo.Tutores t \n"
    				+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    				+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and t.EstadoRegistro !=2 and t.AbonoCuenta = :estado and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F'"
    				+ ") mt",
    		nativeQuery = true)
    Page<Persona> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda, String estado);
    
    @Query(value = "select cast(coalesce(Id,null,0) as bigint) as Id, cast(coalesce(NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(TercerApellido,null,'') as text) as TercerApellido, cast(FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion, \n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email, \n"
    		+" CASE WHEN rtrim(ltrim(CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Madres \n"
    		+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and EstadoRegistro !=2  and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0 and DepartamentoBancarizacion=:departamento\n"
    		+ "union all \n"
    		+ "select cast(coalesce(t.Id,null,0) as bigint) as Id, cast(coalesce(t.NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(t.DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(t.CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(t.CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(t.PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(t.SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(t.TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(t.PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(t.SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(t.TercerApellido,null,'') as text) as TercerApellido, cast(t.FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(t.celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(t.AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion, \n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email, \n"
    		+" CASE WHEN rtrim(ltrim(t.CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Tutores t \n"
    		+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    		+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and t.EstadoRegistro !=2 and t.AbonoCuenta = :estado and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F' and t.DepartamentoBancarizacion=:departamento" ,
    		countQuery = "select count(mt.id)\n"
    				+ "from (\n"
    				+ "select cast(Id as bigint) as Id\n"
    				+ "from BJACENTRAL.dbo.Madres \n"
    				+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and EstadoRegistro !=2  and AbonoCuenta = :estado and not CodigoUnico is null and CodigoUnico > 0 and DepartamentoBancarizacion=:departamento\n"
    				+ "union all \n"
    				+ "select cast(t.id as bigint) as Id \n"
    				+ "from BJACENTRAL.dbo.Tutores t \n"
    				+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    				+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and t.EstadoRegistro !=2 and t.AbonoCuenta = :estado and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F' and t.DepartamentoBancarizacion=:departamento"
    				+ ") mt",
    		nativeQuery = true)
    Page<Persona> findAllPersonasSinAbonoCuentaDepartamento(Pageable pageable, String busqueda, String estado, String departamento);
    
    @Modifying
    @Transactional
    @Query(value = "update BJACENTRAL.dbo.Madres set AbonoCuenta = :estado, DepartamentoBancarizacion =:departamentoBancarizacion where Id = :id  and CodigoUnico  = :codigoUnico ;\n"
    		+ "update BJACENTRAL.dbo.Tutores set AbonoCuenta = :estado, DepartamentoBancarizacion =:departamentoBancarizacion where Id = :id  and CodigoUnico  = :codigoUnico ; ", nativeQuery = true)
    void updatePersonaAbonoCuenta(Long id, Long codigoUnico, String estado, String departamentoBancarizacion);
    
    @Modifying
    @Transactional
    @Query(value = "select distinct 0 as Id, at.observacion as NombreCompleto, '' as DocumentoIdentidad, 0 as CuentaBancaria, 0 as CodigoUnico, \n"
    		+ "'' as PrimerNombre, '' as SegundoNombre,'' as TercerNombre, '' as PrimerApellido, '' as SegundoApellido, '' as TercerApellido, null as FechaNacimiento, \n"
    		+ "0 as Celular, '' as AbonoCuenta,'1970-01-01' as FechaBancarizacion, '' as DepartamentoBancarizacion, ' ' as TipoCuenta,' ' as Email, ' ' as CuentaBancariaUsuario \n"
    		+ "from  BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on  at.CodigoUnico=ab.CodigoUnico\n"
    		+ "where  at.DocumentoIdentidad=:carnet and at.activar='no' and at.CodigoUnico = :codigoUnico \n"
    		+ "and at.IdActivacion = (select max(at.idActivacion) \n"
    		+ "from  BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on  at.CodigoUnico=ab.CodigoUnico\n"
    		+ "where  at.DocumentoIdentidad=:carnet and at.activar='si' and at.CodigoUnico = :codigoUnico and at.observacion='000') ", nativeQuery = true)
     List<Persona> observacionPersona(String carnet, Long codigoUnico);
    
    @Modifying
    @Transactional
    @Query(value = "update BJACENTRAL.dbo.Madres set CuentaBancaria = :cuentabancaria,CuentaBancariaUsuario = :cuentabancaria,Email = :email, Celular =:celular, TipoCuenta = :tipoCuenta, "
    		+ "FechaBancarizacion =:fechaBancarizacion, IdBanco = 0020 where Id = :id  and CodigoUnico  = :codigoUnico ;\n"
    		+ "update BJACENTRAL.dbo.Tutores set CuentaBancaria = :cuentabancaria,CuentaBancariaUsuario = :cuentabancaria,Email = :email, Celular =:celular, TipoCuenta = :tipoCuenta, "
    		+ "FechaBancarizacion =:fechaBancarizacion, IdBanco = 0020 where Id = :id  and CodigoUnico  = :codigoUnico ; ", nativeQuery = true)
    void updatePersonaDatosCuenta(Long id, Long codigoUnico, String cuentabancaria, String email, String celular, String tipoCuenta, LocalDate fechaBancarizacion);
    
    
    @Query(value = "select cast(coalesce(Id,null,0) as bigint) as Id, cast(coalesce(NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(TercerApellido,null,'') as text) as TercerApellido, cast(FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion, \n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email,\n"
    		+" CASE WHEN rtrim(ltrim(CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Madres \n"
    		+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and EstadoRegistro !=2 and not CodigoUnico is null and CodigoUnico > 0	\n"
    		+ "union all \n"
    		+ "select cast(coalesce(t.Id,null,0) as bigint) as Id, cast(coalesce(t.NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(t.DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(t.CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(t.CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(t.PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(t.SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(t.TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(t.PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(t.SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(t.TercerApellido,null,'') as text) as TercerApellido, cast(t.FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(t.celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(t.AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion,\n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email,\n"
    		+" CASE WHEN rtrim(ltrim(t.CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Tutores t \n"
    		+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    		+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and t.EstadoRegistro !=2 and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F'",
    		nativeQuery = true)
    Persona findByPersonaBja(String busqueda);
    
    
    @Query(value = "select cast(coalesce(Id,null,0) as bigint) as Id, cast(coalesce(NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(TercerApellido,null,'') as text) as TercerApellido, cast(FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion, \n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email,\n"
    		+" CASE WHEN rtrim(ltrim(CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Madres \n"
    		+ "where concat(replace(NombreCompleto, ' ', '%'),'*', DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and EstadoRegistro !=2 and not CodigoUnico is null and CodigoUnico > 0	\n"
    		+ "union all \n"
    		+ "select cast(coalesce(t.Id,null,0) as bigint) as Id, cast(coalesce(t.NombreCompleto,null,'') as text) as NombreCompleto, cast(coalesce(t.DocumentoIdentidad,null,'') as text) as DocumentoIdentidad, \n"
    		+ "coalesce(cast(REPLACE(t.CuentaBancaria,'-','') as bigint),null,0) as CuentaBancaria, cast(coalesce(t.CodigoUnico,null,0) as bigint) CodigoUnico, cast(coalesce(t.PrimerNombre,null,'') as text) as PrimerNombre, \n"
    		+ "cast(coalesce(t.SegundoNombre,null,'') as text) as SegundoNombre, cast(coalesce(t.TercerNombre,null,'') as text) as TercerNombre,\n"
    		+ "cast(coalesce(t.PrimerApellido,null,'') as text) as PrimerApellido, cast(coalesce(t.SegundoApellido,null,'') as text) as SegundoApellido, \n"
    		+ "cast(coalesce(t.TercerApellido,null,'') as text) as TercerApellido, cast(t.FechaNacimiento as date) as FechaNacimiento,  CASE WHEN rtrim(ltrim(t.celular))='' \n"
    		+ "   then 0 when celular is null then 0 	when (celular='N-R') THEN 0	when len(rtrim(ltrim(celular)))>8\n"
    		+ "	then cast(substring(REPLACE(Celular,'-',''),1,8) as integer)\n"
    		+ "	ELSE cast(REPLACE(Celular,'-','') as integer)  \n"
    		+ "    END AS Celular,\n"
    		+ "cast(t.AbonoCuenta as text) as AbonoCuenta, \n"
    		+ "cast(coalesce(FechaBancarizacion,null,'1970-01-01') as date) as FechaBancarizacion,\n"
    		+ "cast(coalesce(DepartamentoBancarizacion,null,'') as text) as DepartamentoBancarizacion,\n"
    		+ "cast(coalesce(TipoCuenta,null,'') as text) TipoCuenta,cast(coalesce(Email,null,'') as text) Email,\n"
    		+" CASE WHEN rtrim(ltrim(t.CuentaBancariaUsuario))='' then '0' when CuentaBancariaUsuario is null then '0' else CuentaBancariaUsuario END AS CuentaBancariaUsuario \n"
    		+ "from BJACENTRAL.dbo.Tutores t \n"
    		+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    		+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    		+ "and t.EstadoRegistro !=2 and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F'",
    		countQuery = "select count(mt.id)\n"
    				+ "from (\n"
    				+ "select cast(m.Id as bigint) as Id\n"
    				+ "from BJACENTRAL.dbo.Madres m\n"
    				+ "where concat(replace(m.NombreCompleto, ' ', '%'),'*', m.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and m.EstadoRegistro !=2 and not m.CodigoUnico is null and m.CodigoUnico > 0	\n"
    				+ "union all \n"
    				+ "select cast(t.Id as bigint) as Id\n"
    				+ "from BJACENTRAL.dbo.Tutores t \n"
    				+ "inner join BJACENTRAL.dbo.GruposFamiliares gf on gf.IdTutor = t.id and gf.IdTipoParentesco = 1 and gf.TitularPagoVigente = 1 \n"
    				+ "where concat(replace(t.NombreCompleto, ' ', '%'),'*', t.DocumentoIdentidad)  like concat('%',replace(:busqueda, ' ', '%'),'%')\n"
    				+ "and t.EstadoRegistro !=2 and not t.CodigoUnico is null and t.CodigoUnico > 0 and t.Sexo = 'F'\n"
    				+ ") mt",
    		nativeQuery = true)
    Page<Persona> findAllPersonasBja(Pageable pageable, String busqueda);
    
}
