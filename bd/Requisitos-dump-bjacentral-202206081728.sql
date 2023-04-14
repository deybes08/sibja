--
-- PostgreSQL database dump
--

-- Dumped from database version 14.1
-- Dumped by pg_dump version 14.1

-- Started on 2022-06-08 17:28:37

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

--
-- TOC entry 5 (class 2615 OID 99522)
-- Name: bancarizacion; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA bancarizacion;


ALTER SCHEMA bancarizacion OWNER TO desarrollo;

--
-- TOC entry 6 (class 2615 OID 99523)
-- Name: estructura_organizacional; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA estructura_organizacional;


ALTER SCHEMA estructura_organizacional OWNER TO desarrollo;

--
-- TOC entry 4 (class 2615 OID 99524)
-- Name: nucleo; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA nucleo;


ALTER SCHEMA nucleo OWNER TO desarrollo;

--
-- TOC entry 8 (class 2615 OID 99525)
-- Name: nucleo_bono; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA nucleo_bono;


ALTER SCHEMA nucleo_bono OWNER TO desarrollo;

--
-- TOC entry 3 (class 2615 OID 2200)
-- Name: public; Type: SCHEMA; Schema: -; Owner: postgres
--

CREATE SCHEMA public;


ALTER SCHEMA public OWNER TO postgres;

--
-- TOC entry 4560 (class 0 OID 0)
-- Dependencies: 3
-- Name: SCHEMA public; Type: COMMENT; Schema: -; Owner: postgres
--

COMMENT ON SCHEMA public IS 'standard public schema';


--
-- TOC entry 10 (class 2615 OID 99526)
-- Name: reloj; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA reloj;


ALTER SCHEMA reloj OWNER TO desarrollo;

--
-- TOC entry 13 (class 2615 OID 99527)
-- Name: rrhh; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA rrhh;


ALTER SCHEMA rrhh OWNER TO desarrollo;

--
-- TOC entry 12 (class 2615 OID 99528)
-- Name: seguridad; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA seguridad;


ALTER SCHEMA seguridad OWNER TO desarrollo;

--
-- TOC entry 7 (class 2615 OID 99529)
-- Name: subsidio; Type: SCHEMA; Schema: -; Owner: desarrollo
--

CREATE SCHEMA subsidio;


ALTER SCHEMA subsidio OWNER TO desarrollo;

--
-- TOC entry 435 (class 1255 OID 99530)
-- Name: actualizar_biometria(integer, integer, integer, boolean, integer, character varying); Type: FUNCTION; Schema: reloj; Owner: desarrollo
--

CREATE FUNCTION reloj.actualizar_biometria(_codigo integer, _clave integer, _flag integer, _habilitado boolean, _privilegio integer, _nombre character varying) RETURNS SETOF integer
    LANGUAGE plpgsql
    AS $$
declare
 _empleado record ;
 _actualizo integer;
   
Begin
-- seleccionar la ultima hora registrada en el dia
  _actualizo:=0;
 -- buscar si existe empleado
 	select be.id_biometrica_empleado  into _empleado
	from nucleo.persona p 
	inner join  rrhh.empleado e on e.idpersona = p.idpersona 
	inner join reloj.biometrica_empleado be on be.idpersona = e.idpersona 
	where be.codigo = _codigo;
    if found then
      -- se encontro al empleado por tanto eliminar las huellas y el face 
      delete from reloj.registro_huella_biometrica where id_biometrica_empleado=_empleado.id_biometrica_empleado ;
	  delete from reloj.registro_facial_biometrica  where id_biometrica_empleado=_empleado.id_biometrica_empleado;
	  update reloj.biometrica_empleado 
	  set clave =_clave, flag = _flag, habilitado = _habilitado, privilegio = _privilegio, usuario = _nombre
	  where id_biometrica_empleado = _empleado.id_biometrica_empleado;
	  _actualizo:=_empleado.id_biometrica_empleado; 
      
    end if;
return next _actualizo;
     
End;
    $$;


ALTER FUNCTION reloj.actualizar_biometria(_codigo integer, _clave integer, _flag integer, _habilitado boolean, _privilegio integer, _nombre character varying) OWNER TO desarrollo;

--
-- TOC entry 444 (class 1255 OID 99531)
-- Name: adicion_kardex_funcionario(integer, date, time without time zone, character varying, bigint, bigint); Type: FUNCTION; Schema: reloj; Owner: desarrollo
--

CREATE FUNCTION reloj.adicion_kardex_funcionario(_codigo integer, _fecha date, __hora time without time zone, _ip_marcador_biometrico character varying, _id_marcador bigint, _limite bigint) RETURNS SETOF integer
    LANGUAGE plpgsql
    AS $$
declare
 _horaMaxima record;
 _diferencia_marcado record;
   
Begin
-- seleccionar la ultima hora registrada en el dia
  select max( hora ) as hora into _horaMaxima
	from reloj.marcados m 
   where m.fecha = _fecha
		and  m.codigo =_codigo 
		group by m.fecha
		order by m.fecha;
  if found then
    select (extract(epoch from  __hora ) - extract(epoch from  _horaMaxima.hora))*1000 as diferencia into _diferencia_marcado;  
    if (found) and (_diferencia_marcado.diferencia>_limite)  then 
	         --- obtener el id del empleado por numero de codigo
	           insert into rrhh.kardex_asistencia (idpersona,fecha, hora,estado_registro) 
				(select distinct p.idpersona,_fecha,__hora,true 
				from nucleo.persona p 
				inner join rrhh.empleado e on p.idpersona = e.idpersona 
				inner join reloj.biometrica_empleado be on e.idpersona =be.idpersona 
				where be.codigo = _codigo);
	   end if;			
    else
         insert into rrhh.kardex_asistencia (idpersona,fecha, hora,estado_registro) 
			(select distinct p.idpersona,_fecha,__hora,true 
			from nucleo.persona p 
			inner join rrhh.empleado e on p.idpersona = e.idpersona 
			inner join reloj.biometrica_empleado be on e.idpersona =be.idpersona 
			where be.codigo = _codigo);
  end if;
   --- de caulquier manera insertar en marcadores 
   insert into reloj.marcados (codigo, estado_registro, fecha, hora, ip_marcador_biometrico, idmarcador) values(
    _codigo,true, _fecha,__hora,_ip_marcador_biometrico,_id_marcador);
		
return next 1;
     
End;
    $$;


ALTER FUNCTION reloj.adicion_kardex_funcionario(_codigo integer, _fecha date, __hora time without time zone, _ip_marcador_biometrico character varying, _id_marcador bigint, _limite bigint) OWNER TO desarrollo;

--
-- TOC entry 445 (class 1255 OID 99532)
-- Name: insertar_datos_biometrico_empleado(); Type: FUNCTION; Schema: rrhh; Owner: desarrollo
--

CREATE FUNCTION rrhh.insertar_datos_biometrico_empleado() RETURNS trigger
    LANGUAGE plpgsql
    AS $$
begin 
	insert into reloj.biometrica_empleado(idpersona,codigo) 
	values (new.idpersona, new.codigo);
	return null;
end
$$;


ALTER FUNCTION rrhh.insertar_datos_biometrico_empleado() OWNER TO desarrollo;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- TOC entry 217 (class 1259 OID 99533)
-- Name: beneficiario; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.beneficiario (
    idbeneficiario bigint NOT NULL,
    cartasolicitud character varying(40),
    celular integer,
    codigounico bigint,
    correoelectronico character varying(50),
    cuentabanco bigint,
    cuentabancoestadistico bigint,
    cuentabancoinformatico bigint,
    departamento character varying(15),
    documentoidentidad character varying(15),
    extractobancario character varying(40),
    fechanacimiento date,
    id bigint,
    nombrecompleto character varying(80),
    observado boolean,
    primerapellido character varying(30),
    primernombre character varying(30),
    segundoapellido character varying(30),
    segundonombre character varying(30),
    tercerapellido character varying(30),
    tercernombre character varying(30),
    tipocuenta integer,
    usuarioestadistico character varying(30),
    usuarioinformatico character varying(30),
    usuarioupdate character varying(30),
    verificado boolean
);


ALTER TABLE bancarizacion.beneficiario OWNER TO desarrollo;

--
-- TOC entry 218 (class 1259 OID 99538)
-- Name: beneficiario_idbeneficiario_seq; Type: SEQUENCE; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE bancarizacion.beneficiario ALTER COLUMN idbeneficiario ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME bancarizacion.beneficiario_idbeneficiario_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 219 (class 1259 OID 99539)
-- Name: beneficiario_seguimiento; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.beneficiario_seguimiento (
    beneficiariobancarizacion_idbeneficiario bigint NOT NULL,
    seguimientos_idobservacion integer NOT NULL,
    beneficiario_idbeneficiario bigint NOT NULL
);


ALTER TABLE bancarizacion.beneficiario_seguimiento OWNER TO desarrollo;

--
-- TOC entry 220 (class 1259 OID 99542)
-- Name: cuentabancaria; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.cuentabancaria (
    idcuentabancaria bigint NOT NULL,
    estado boolean,
    numerocuenta bigint,
    id_cuenta_bancaria bigint NOT NULL,
    numero_cuenta bigint,
    id_titular bigint
);


ALTER TABLE bancarizacion.cuentabancaria OWNER TO desarrollo;

--
-- TOC entry 221 (class 1259 OID 99545)
-- Name: cuentabancaria_idcuentabancaria_seq; Type: SEQUENCE; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE bancarizacion.cuentabancaria ALTER COLUMN idcuentabancaria ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME bancarizacion.cuentabancaria_idcuentabancaria_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 222 (class 1259 OID 99546)
-- Name: entidadbancaria; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.entidadbancaria (
    identidadbancaria integer NOT NULL,
    descripcion character varying(150),
    estado boolean,
    tipoentidadbancaria character varying(25),
    id_entidad_bancaria integer NOT NULL,
    tipo_entidad_bancaria character varying(25)
);


ALTER TABLE bancarizacion.entidadbancaria OWNER TO desarrollo;

--
-- TOC entry 223 (class 1259 OID 99549)
-- Name: entidadbancaria_identidadbancaria_seq; Type: SEQUENCE; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE bancarizacion.entidadbancaria ALTER COLUMN identidadbancaria ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME bancarizacion.entidadbancaria_identidadbancaria_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 224 (class 1259 OID 99550)
-- Name: seguimiento; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.seguimiento (
    idseguimiento integer NOT NULL,
    descripcion character varying(150),
    fecharegistro timestamp without time zone,
    usuario character varying(25),
    idobservacion integer NOT NULL,
    observacion character varying(255),
    idverificacion bigint,
    id_verificacion bigint
);


ALTER TABLE bancarizacion.seguimiento OWNER TO desarrollo;

--
-- TOC entry 225 (class 1259 OID 99553)
-- Name: seguimiento_idobservacion_seq; Type: SEQUENCE; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE bancarizacion.seguimiento ALTER COLUMN idobservacion ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME bancarizacion.seguimiento_idobservacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 226 (class 1259 OID 99554)
-- Name: tipocuenta; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.tipocuenta (
    idtipocuenta integer NOT NULL,
    descripciontipocuenta character varying(150),
    estado boolean,
    identidadbancaria integer,
    id_tipo_cuenta integer NOT NULL,
    codigo_beneficiario character varying(150),
    id_entidad_bancaria integer
);


ALTER TABLE bancarizacion.tipocuenta OWNER TO desarrollo;

--
-- TOC entry 227 (class 1259 OID 99557)
-- Name: tipocuenta_idtipocuenta_seq; Type: SEQUENCE; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE bancarizacion.tipocuenta ALTER COLUMN idtipocuenta ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME bancarizacion.tipocuenta_idtipocuenta_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 228 (class 1259 OID 99558)
-- Name: verificacion; Type: TABLE; Schema: bancarizacion; Owner: desarrollo
--

CREATE TABLE bancarizacion.verificacion (
    idverificacion bigint NOT NULL,
    cartasolicitud character varying(40),
    departamento character varying(15),
    extractobancario character varying(40),
    nrocuentaestadistico bigint,
    nrocuentainformatico bigint,
    observado boolean,
    usuarioestadistico character varying(25),
    usuarioinformatico character varying(25),
    usuarioupate character varying(25),
    verificado boolean,
    idcuentabancaria bigint,
    idtipocuenta integer,
    id_verificacion bigint NOT NULL,
    carta_solicitud character varying(40),
    extracto_bancario character varying(40),
    nro_cuenta_estadistico bigint,
    nro_cuenta_informatico bigint,
    usuario_estadistico character varying(25),
    usuario_informatico character varying(25),
    usuario_update character varying(25),
    id_cuenta_bancaria bigint,
    id_tipo_cuenta integer
);


ALTER TABLE bancarizacion.verificacion OWNER TO desarrollo;

--
-- TOC entry 229 (class 1259 OID 99561)
-- Name: verificacion_idverificacion_seq; Type: SEQUENCE; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE bancarizacion.verificacion ALTER COLUMN idverificacion ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME bancarizacion.verificacion_idverificacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 230 (class 1259 OID 99562)
-- Name: cargos; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.cargos (
    idcargo bigint NOT NULL,
    codigo character varying(5),
    descripcion character varying(150),
    estado character varying(25) NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_fin date,
    fecha_inicio date,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25)
);


ALTER TABLE estructura_organizacional.cargos OWNER TO desarrollo;

--
-- TOC entry 231 (class 1259 OID 99566)
-- Name: cargos_idcargo_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.cargos_idcargo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.cargos_idcargo_seq OWNER TO desarrollo;

--
-- TOC entry 4561 (class 0 OID 0)
-- Dependencies: 231
-- Name: cargos_idcargo_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.cargos_idcargo_seq OWNED BY estructura_organizacional.cargos.idcargo;


--
-- TOC entry 232 (class 1259 OID 99567)
-- Name: categorias; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.categorias (
    idcategoria bigint NOT NULL,
    descripcion character varying(100),
    estado character varying(50) NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25)
);


ALTER TABLE estructura_organizacional.categorias OWNER TO desarrollo;

--
-- TOC entry 233 (class 1259 OID 99571)
-- Name: categorias_idcategoria_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.categorias_idcategoria_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.categorias_idcategoria_seq OWNER TO desarrollo;

--
-- TOC entry 4562 (class 0 OID 0)
-- Dependencies: 233
-- Name: categorias_idcategoria_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.categorias_idcategoria_seq OWNED BY estructura_organizacional.categorias.idcategoria;


--
-- TOC entry 234 (class 1259 OID 99572)
-- Name: detalle_escala_salarial; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.detalle_escala_salarial (
    id_detalle_escala_salarial bigint NOT NULL,
    cantidad_item integer,
    estado character varying(10),
    haber_basico numeric(19,2),
    nivel_escala_salarial integer,
    idcategoria bigint,
    id_escala_salarial bigint,
    idpuesto bigint
);


ALTER TABLE estructura_organizacional.detalle_escala_salarial OWNER TO desarrollo;

--
-- TOC entry 235 (class 1259 OID 99575)
-- Name: detalle_escala_salarial_id_detalle_escala_salarial_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq OWNER TO desarrollo;

--
-- TOC entry 4563 (class 0 OID 0)
-- Dependencies: 235
-- Name: detalle_escala_salarial_id_detalle_escala_salarial_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq OWNED BY estructura_organizacional.detalle_escala_salarial.id_detalle_escala_salarial;


--
-- TOC entry 236 (class 1259 OID 99576)
-- Name: direccion_administrativa; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.direccion_administrativa (
    idda bigint NOT NULL,
    codigo character varying(5),
    descripcion character varying(150),
    estado integer NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_fin date,
    fecha_inicio date,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25),
    identidad bigint NOT NULL,
    sigla character varying(10) NOT NULL
);


ALTER TABLE estructura_organizacional.direccion_administrativa OWNER TO desarrollo;

--
-- TOC entry 237 (class 1259 OID 99580)
-- Name: direccion_administrativa_idda_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.direccion_administrativa_idda_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.direccion_administrativa_idda_seq OWNER TO desarrollo;

--
-- TOC entry 4564 (class 0 OID 0)
-- Dependencies: 237
-- Name: direccion_administrativa_idda_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.direccion_administrativa_idda_seq OWNED BY estructura_organizacional.direccion_administrativa.idda;


--
-- TOC entry 238 (class 1259 OID 99581)
-- Name: entidad; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.entidad (
    identidad bigint NOT NULL,
    codigo character varying(5),
    descripcion character varying(150),
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25),
    sigla character varying(10) NOT NULL
);


ALTER TABLE estructura_organizacional.entidad OWNER TO desarrollo;

--
-- TOC entry 239 (class 1259 OID 99585)
-- Name: entidad_identidad_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.entidad_identidad_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.entidad_identidad_seq OWNER TO desarrollo;

--
-- TOC entry 4565 (class 0 OID 0)
-- Dependencies: 239
-- Name: entidad_identidad_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.entidad_identidad_seq OWNED BY estructura_organizacional.entidad.identidad;


--
-- TOC entry 240 (class 1259 OID 99586)
-- Name: escala_salarial; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.escala_salarial (
    id_escala_salarial bigint NOT NULL,
    denominacion character varying(150),
    estado character varying(10),
    fecha_fin date,
    fecha_inicio date,
    id_gestion bigint,
    id_organo_financiador bigint,
    eventual boolean
);


ALTER TABLE estructura_organizacional.escala_salarial OWNER TO desarrollo;

--
-- TOC entry 241 (class 1259 OID 99589)
-- Name: escala_salarial_id_escala_salarial_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.escala_salarial_id_escala_salarial_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.escala_salarial_id_escala_salarial_seq OWNER TO desarrollo;

--
-- TOC entry 4566 (class 0 OID 0)
-- Dependencies: 241
-- Name: escala_salarial_id_escala_salarial_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.escala_salarial_id_escala_salarial_seq OWNED BY estructura_organizacional.escala_salarial.id_escala_salarial;


--
-- TOC entry 242 (class 1259 OID 99590)
-- Name: fuente_financiamiento; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.fuente_financiamiento (
    id_fuente_financiamiento bigint NOT NULL,
    codigo character varying(150),
    estado character varying(25) NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_modificacion timestamp without time zone,
    fuente_financiamiento character varying(50) NOT NULL,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25)
);


ALTER TABLE estructura_organizacional.fuente_financiamiento OWNER TO desarrollo;

--
-- TOC entry 243 (class 1259 OID 99594)
-- Name: fuente_financiamiento_id_fuente_financiamiento_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq OWNER TO desarrollo;

--
-- TOC entry 4567 (class 0 OID 0)
-- Dependencies: 243
-- Name: fuente_financiamiento_id_fuente_financiamiento_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq OWNED BY estructura_organizacional.fuente_financiamiento.id_fuente_financiamiento;


--
-- TOC entry 244 (class 1259 OID 99595)
-- Name: organigrama; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.organigrama (
    idorganigrama bigint NOT NULL,
    descripcion character varying(150),
    estado character varying(25) NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_fin date,
    fecha_inicio date,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25),
    version character varying(20),
    identidad bigint NOT NULL
);


ALTER TABLE estructura_organizacional.organigrama OWNER TO desarrollo;

--
-- TOC entry 245 (class 1259 OID 99599)
-- Name: organigrama_detalle; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.organigrama_detalle (
    idorganigramadetalle bigint NOT NULL,
    descripcion character varying(150),
    estado character varying(25) NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_fin date,
    fecha_inicio date,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    item character varying(10),
    permitir_consultoria boolean,
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25),
    idcargo bigint NOT NULL,
    id_detalle_escala_salarial bigint,
    idorganigrama bigint NOT NULL,
    iduo bigint NOT NULL
);


ALTER TABLE estructura_organizacional.organigrama_detalle OWNER TO desarrollo;

--
-- TOC entry 246 (class 1259 OID 99603)
-- Name: organigrama_detalle_idorganigramadetalle_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq OWNER TO desarrollo;

--
-- TOC entry 4568 (class 0 OID 0)
-- Dependencies: 246
-- Name: organigrama_detalle_idorganigramadetalle_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq OWNED BY estructura_organizacional.organigrama_detalle.idorganigramadetalle;


--
-- TOC entry 247 (class 1259 OID 99604)
-- Name: organigrama_idorganigrama_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.organigrama_idorganigrama_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.organigrama_idorganigrama_seq OWNER TO desarrollo;

--
-- TOC entry 4569 (class 0 OID 0)
-- Dependencies: 247
-- Name: organigrama_idorganigrama_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.organigrama_idorganigrama_seq OWNED BY estructura_organizacional.organigrama.idorganigrama;


--
-- TOC entry 248 (class 1259 OID 99605)
-- Name: organo_financiador; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.organo_financiador (
    id_organo_financiador bigint NOT NULL,
    codigo character varying(255),
    descripcion character varying(255),
    id_fuente_financiamiento bigint
);


ALTER TABLE estructura_organizacional.organo_financiador OWNER TO desarrollo;

--
-- TOC entry 249 (class 1259 OID 99610)
-- Name: organo_financiador_id_organo_financiador_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.organo_financiador_id_organo_financiador_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.organo_financiador_id_organo_financiador_seq OWNER TO desarrollo;

--
-- TOC entry 4570 (class 0 OID 0)
-- Dependencies: 249
-- Name: organo_financiador_id_organo_financiador_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.organo_financiador_id_organo_financiador_seq OWNED BY estructura_organizacional.organo_financiador.id_organo_financiador;


--
-- TOC entry 250 (class 1259 OID 99611)
-- Name: puestos; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.puestos (
    idpuesto bigint NOT NULL,
    codigo character varying(5),
    descripcion character varying(150),
    estado character varying(25) NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_fin date,
    fecha_inicio date,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25)
);


ALTER TABLE estructura_organizacional.puestos OWNER TO desarrollo;

--
-- TOC entry 251 (class 1259 OID 99615)
-- Name: puestos_idpuesto_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.puestos_idpuesto_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.puestos_idpuesto_seq OWNER TO desarrollo;

--
-- TOC entry 4571 (class 0 OID 0)
-- Dependencies: 251
-- Name: puestos_idpuesto_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.puestos_idpuesto_seq OWNED BY estructura_organizacional.puestos.idpuesto;


--
-- TOC entry 252 (class 1259 OID 99616)
-- Name: unidad_organizacional; Type: TABLE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE TABLE estructura_organizacional.unidad_organizacional (
    iduo bigint NOT NULL,
    descripcion character varying(150),
    estado integer NOT NULL,
    estado_registro boolean DEFAULT true NOT NULL,
    fecha_creacion timestamp without time zone NOT NULL,
    fecha_fin date,
    fecha_inicio date,
    fecha_modificacion timestamp without time zone,
    funcion character varying(250),
    host_creacion character varying(40) NOT NULL,
    host_modificacion character varying(40),
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25),
    idda bigint NOT NULL,
    sigla character varying(10) NOT NULL
);


ALTER TABLE estructura_organizacional.unidad_organizacional OWNER TO desarrollo;

--
-- TOC entry 253 (class 1259 OID 99622)
-- Name: unidad_organizacional_iduo_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: desarrollo
--

CREATE SEQUENCE estructura_organizacional.unidad_organizacional_iduo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE estructura_organizacional.unidad_organizacional_iduo_seq OWNER TO desarrollo;

--
-- TOC entry 4572 (class 0 OID 0)
-- Dependencies: 253
-- Name: unidad_organizacional_iduo_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER SEQUENCE estructura_organizacional.unidad_organizacional_iduo_seq OWNED BY estructura_organizacional.unidad_organizacional.iduo;


--
-- TOC entry 254 (class 1259 OID 99623)
-- Name: asignacion_redsalud_centrosalud; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.asignacion_redsalud_centrosalud (
    id_asignacion_redsalud_centrosalud bigint NOT NULL,
    estado boolean,
    fecha_registro date,
    id_centro_salud bigint,
    id_red_salud bigint
);


ALTER TABLE nucleo.asignacion_redsalud_centrosalud OWNER TO desarrollo;

--
-- TOC entry 255 (class 1259 OID 99626)
-- Name: asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

CREATE SEQUENCE nucleo.asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE nucleo.asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq OWNER TO desarrollo;

--
-- TOC entry 4573 (class 0 OID 0)
-- Dependencies: 255
-- Name: asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq; Type: SEQUENCE OWNED BY; Schema: nucleo; Owner: desarrollo
--

ALTER SEQUENCE nucleo.asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq OWNED BY nucleo.asignacion_redsalud_centrosalud.id_asignacion_redsalud_centrosalud;


--
-- TOC entry 256 (class 1259 OID 99627)
-- Name: centro_atencion; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.centro_atencion (
    id_centro_salud integer NOT NULL,
    codigo character varying(15),
    direccion character varying(50),
    estado boolean,
    nombre_centro_salud character varying(50),
    telefono integer,
    id_municipio bigint
);


ALTER TABLE nucleo.centro_atencion OWNER TO desarrollo;

--
-- TOC entry 257 (class 1259 OID 99630)
-- Name: centro_atencion_id_centro_salud_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE nucleo.centro_atencion ALTER COLUMN id_centro_salud ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo.centro_atencion_id_centro_salud_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 258 (class 1259 OID 99631)
-- Name: centro_salud; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.centro_salud (
    id_centro_salud bigint NOT NULL,
    estado boolean,
    nombre_centro_salud character varying(255),
    telefono character varying(255),
    id_municipio bigint,
    codigo character varying(255),
    direccion character varying(255),
    latitud character varying(20),
    longitud character varying(20)
);


ALTER TABLE nucleo.centro_salud OWNER TO desarrollo;

--
-- TOC entry 259 (class 1259 OID 99636)
-- Name: centro_salud_id_centro_salud_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

CREATE SEQUENCE nucleo.centro_salud_id_centro_salud_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE nucleo.centro_salud_id_centro_salud_seq OWNER TO desarrollo;

--
-- TOC entry 4574 (class 0 OID 0)
-- Dependencies: 259
-- Name: centro_salud_id_centro_salud_seq; Type: SEQUENCE OWNED BY; Schema: nucleo; Owner: desarrollo
--

ALTER SEQUENCE nucleo.centro_salud_id_centro_salud_seq OWNED BY nucleo.centro_salud.id_centro_salud;


--
-- TOC entry 260 (class 1259 OID 99637)
-- Name: departamento; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.departamento (
    id_departamento bigint NOT NULL,
    codigo character varying(255),
    descripcion character varying(255),
    estado boolean,
    latitud character varying(20),
    longitud character varying(20),
    zoom integer
);


ALTER TABLE nucleo.departamento OWNER TO desarrollo;

--
-- TOC entry 261 (class 1259 OID 99642)
-- Name: departamento_id_departamento_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE nucleo.departamento ALTER COLUMN id_departamento ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo.departamento_id_departamento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 262 (class 1259 OID 99643)
-- Name: gestion; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.gestion (
    id_gestion bigint NOT NULL,
    estado character varying(255),
    gestion character varying(255)
);


ALTER TABLE nucleo.gestion OWNER TO desarrollo;

--
-- TOC entry 263 (class 1259 OID 99648)
-- Name: gestion_id_gestion_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

CREATE SEQUENCE nucleo.gestion_id_gestion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE nucleo.gestion_id_gestion_seq OWNER TO desarrollo;

--
-- TOC entry 4575 (class 0 OID 0)
-- Dependencies: 263
-- Name: gestion_id_gestion_seq; Type: SEQUENCE OWNED BY; Schema: nucleo; Owner: desarrollo
--

ALTER SEQUENCE nucleo.gestion_id_gestion_seq OWNED BY nucleo.gestion.id_gestion;


--
-- TOC entry 264 (class 1259 OID 99649)
-- Name: localidad; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.localidad (
    id_localidad bigint NOT NULL,
    codigo character varying(255),
    descripcion character varying(255),
    estado boolean,
    idmunicipio bigint
);


ALTER TABLE nucleo.localidad OWNER TO desarrollo;

--
-- TOC entry 265 (class 1259 OID 99654)
-- Name: localidad_id_localidad_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE nucleo.localidad ALTER COLUMN id_localidad ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo.localidad_id_localidad_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 266 (class 1259 OID 99655)
-- Name: municipio; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.municipio (
    id_municipio bigint NOT NULL,
    codigo character varying(255),
    descripcion character varying(255),
    estado boolean,
    idprovincia bigint,
    id_provincia bigint
);


ALTER TABLE nucleo.municipio OWNER TO desarrollo;

--
-- TOC entry 267 (class 1259 OID 99660)
-- Name: municipio_id_municipio_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE nucleo.municipio ALTER COLUMN id_municipio ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo.municipio_id_municipio_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 268 (class 1259 OID 99661)
-- Name: persona; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.persona (
    type_class character varying(31) NOT NULL,
    idpersona bigint NOT NULL,
    complemento character varying(5),
    correo_electronico character varying(100) NOT NULL,
    foto character varying(200),
    nombres character varying(100) NOT NULL,
    nro_documento character varying(100) NOT NULL,
    primer_apellido character varying(100) NOT NULL,
    segundo_apellido character varying(100) NOT NULL,
    id_tipo_documento bigint,
    id_genero bigint
);


ALTER TABLE nucleo.persona OWNER TO desarrollo;

--
-- TOC entry 269 (class 1259 OID 99666)
-- Name: persona_idpersona_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE nucleo.persona ALTER COLUMN idpersona ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo.persona_idpersona_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 270 (class 1259 OID 99667)
-- Name: provincia; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.provincia (
    id_provincia bigint NOT NULL,
    codigo character varying(255),
    descripcion character varying(255),
    estado boolean,
    iddepartamento bigint,
    id_departamento bigint
);


ALTER TABLE nucleo.provincia OWNER TO desarrollo;

--
-- TOC entry 271 (class 1259 OID 99672)
-- Name: provincia_id_provincia_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE nucleo.provincia ALTER COLUMN id_provincia ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo.provincia_id_provincia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 272 (class 1259 OID 99673)
-- Name: red_salud; Type: TABLE; Schema: nucleo; Owner: desarrollo
--

CREATE TABLE nucleo.red_salud (
    id_red_salud bigint NOT NULL,
    codigo character varying(255),
    estado boolean,
    nombre_red_salud character varying(255),
    id_municipio bigint,
    id_departamento bigint
);


ALTER TABLE nucleo.red_salud OWNER TO desarrollo;

--
-- TOC entry 273 (class 1259 OID 99678)
-- Name: red_salud_id_red_salud_seq; Type: SEQUENCE; Schema: nucleo; Owner: desarrollo
--

CREATE SEQUENCE nucleo.red_salud_id_red_salud_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE nucleo.red_salud_id_red_salud_seq OWNER TO desarrollo;

--
-- TOC entry 4576 (class 0 OID 0)
-- Dependencies: 273
-- Name: red_salud_id_red_salud_seq; Type: SEQUENCE OWNED BY; Schema: nucleo; Owner: desarrollo
--

ALTER SEQUENCE nucleo.red_salud_id_red_salud_seq OWNED BY nucleo.red_salud.id_red_salud;


--
-- TOC entry 274 (class 1259 OID 99679)
-- Name: asignacion_titular; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.asignacion_titular (
    id_asignacion_titular bigint NOT NULL,
    id_familia bigint,
    id_titular bigint
);


ALTER TABLE nucleo_bono.asignacion_titular OWNER TO desarrollo;

--
-- TOC entry 275 (class 1259 OID 99682)
-- Name: asignacion_titular_id_asignacion_titular_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.asignacion_titular ALTER COLUMN id_asignacion_titular ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.asignacion_titular_id_asignacion_titular_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 276 (class 1259 OID 99683)
-- Name: asignaciontitular; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.asignaciontitular (
    idasignaciontitular bigint NOT NULL,
    idfamilia bigint,
    idtitular bigint
);


ALTER TABLE nucleo_bono.asignaciontitular OWNER TO desarrollo;

--
-- TOC entry 277 (class 1259 OID 99686)
-- Name: asignaciontitular_idasignaciontitular_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.asignaciontitular ALTER COLUMN idasignaciontitular ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.asignaciontitular_idasignaciontitular_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 278 (class 1259 OID 99687)
-- Name: beneficiario; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.beneficiario (
    codigo_beneficioario character varying(255),
    defuncion boolean,
    idpersona bigint NOT NULL,
    codigo_beneficiario character varying(15),
    departamento character varying(15),
    mucicpio character varying(25),
    pais character varying(15),
    provincia character varying(25)
);


ALTER TABLE nucleo_bono.beneficiario OWNER TO desarrollo;

--
-- TOC entry 279 (class 1259 OID 99690)
-- Name: centro_atencion; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.centro_atencion (
    id_centro_atencion integer NOT NULL,
    centro_inscripcion boolean,
    estado boolean,
    idpersona bigint,
    id_centro_salud integer
);


ALTER TABLE nucleo_bono.centro_atencion OWNER TO desarrollo;

--
-- TOC entry 280 (class 1259 OID 99693)
-- Name: centro_atencion_id_centro_atencion_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.centro_atencion ALTER COLUMN id_centro_atencion ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.centro_atencion_id_centro_atencion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 281 (class 1259 OID 99694)
-- Name: control; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.control (
    id_control bigint NOT NULL,
    fecha_control date,
    fecha_registro date,
    numero_control integer,
    peso real NOT NULL,
    estado_pago integer,
    fecha_programada date,
    observaciones character varying(255),
    talla real NOT NULL,
    id_trabajo_centro_salud integer
);


ALTER TABLE nucleo_bono.control OWNER TO desarrollo;

--
-- TOC entry 282 (class 1259 OID 99697)
-- Name: control_id_control_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.control ALTER COLUMN id_control ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.control_id_control_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 283 (class 1259 OID 99698)
-- Name: control_madre; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.control_madre (
    id_control bigint NOT NULL
);


ALTER TABLE nucleo_bono.control_madre OWNER TO desarrollo;

--
-- TOC entry 284 (class 1259 OID 99701)
-- Name: control_menor; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.control_menor (
    desnutricion_aguda character varying(10),
    desnutricion_cronica character varying(10),
    id_control bigint NOT NULL
);


ALTER TABLE nucleo_bono.control_menor OWNER TO desarrollo;

--
-- TOC entry 285 (class 1259 OID 99704)
-- Name: corresponsabilidad; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.corresponsabilidad (
    id_corresponsabilidad bigint NOT NULL,
    discapacidad boolean,
    fecha_registro date,
    id_trabajo_centro_salud integer
);


ALTER TABLE nucleo_bono.corresponsabilidad OWNER TO desarrollo;

--
-- TOC entry 286 (class 1259 OID 99707)
-- Name: corresponsabilidad_id_corresponsabilidad_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.corresponsabilidad ALTER COLUMN id_corresponsabilidad ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.corresponsabilidad_id_corresponsabilidad_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 287 (class 1259 OID 99708)
-- Name: corresponsabilidad_madre; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.corresponsabilidad_madre (
    aro boolean,
    diagnostico_cie_10 character varying(255),
    fecha_ultima_menstruacion date,
    fecha_ultimo_parto date,
    numero_embarazon integer,
    talla real NOT NULL,
    id_corresponsabilidad bigint NOT NULL,
    numero_embarazo integer
);


ALTER TABLE nucleo_bono.corresponsabilidad_madre OWNER TO desarrollo;

--
-- TOC entry 288 (class 1259 OID 99711)
-- Name: corresponsabilidad_menor; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.corresponsabilidad_menor (
    id_corresponsabilidad bigint NOT NULL
);


ALTER TABLE nucleo_bono.corresponsabilidad_menor OWNER TO desarrollo;

--
-- TOC entry 289 (class 1259 OID 99714)
-- Name: familia; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.familia (
    id_familia bigint NOT NULL,
    direccion character varying(255),
    estado boolean,
    nombre_familia character varying(255),
    observacion character varying(255),
    idtipofamilia bigint
);


ALTER TABLE nucleo_bono.familia OWNER TO desarrollo;

--
-- TOC entry 290 (class 1259 OID 99719)
-- Name: familia_id_familia_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.familia ALTER COLUMN id_familia ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.familia_id_familia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 291 (class 1259 OID 99720)
-- Name: grupo_familia; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.grupo_familia (
    id_grupo_familia bigint NOT NULL,
    estado boolean,
    idpersona bigint,
    idfamilia bigint,
    idparentesco bigint
);


ALTER TABLE nucleo_bono.grupo_familia OWNER TO desarrollo;

--
-- TOC entry 292 (class 1259 OID 99723)
-- Name: grupo_familia_id_grupo_familia_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.grupo_familia ALTER COLUMN id_grupo_familia ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.grupo_familia_id_grupo_familia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 293 (class 1259 OID 99724)
-- Name: grupofamiliar; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.grupofamiliar (
    idgrupofamiliar bigint NOT NULL,
    estado boolean,
    idpersona bigint,
    idfamilia bigint
);


ALTER TABLE nucleo_bono.grupofamiliar OWNER TO desarrollo;

--
-- TOC entry 294 (class 1259 OID 99727)
-- Name: grupofamiliar_idgrupofamiliar_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.grupofamiliar ALTER COLUMN idgrupofamiliar ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.grupofamiliar_idgrupofamiliar_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 295 (class 1259 OID 99728)
-- Name: madre; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.madre (
    idpersona bigint NOT NULL
);


ALTER TABLE nucleo_bono.madre OWNER TO desarrollo;

--
-- TOC entry 296 (class 1259 OID 99731)
-- Name: menor; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.menor (
    folio character varying(255),
    partida character varying(255),
    idpersona bigint NOT NULL,
    idlocalidad bigint
);


ALTER TABLE nucleo_bono.menor OWNER TO desarrollo;

--
-- TOC entry 297 (class 1259 OID 99736)
-- Name: parentesco; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.parentesco (
    id_parentesco bigint NOT NULL,
    descripcion_parentesco character varying(255),
    estado boolean
);


ALTER TABLE nucleo_bono.parentesco OWNER TO desarrollo;

--
-- TOC entry 298 (class 1259 OID 99739)
-- Name: parentesco_id_parentesco_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.parentesco ALTER COLUMN id_parentesco ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.parentesco_id_parentesco_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 299 (class 1259 OID 99740)
-- Name: tipo_familia; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.tipo_familia (
    id_tipo_familia bigint NOT NULL,
    descripcion_tipo_familia character varying(255),
    estado boolean
);


ALTER TABLE nucleo_bono.tipo_familia OWNER TO desarrollo;

--
-- TOC entry 300 (class 1259 OID 99743)
-- Name: tipo_familia_id_tipo_familia_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.tipo_familia ALTER COLUMN id_tipo_familia ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.tipo_familia_id_tipo_familia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 301 (class 1259 OID 99744)
-- Name: titular; Type: TABLE; Schema: nucleo_bono; Owner: desarrollo
--

CREATE TABLE nucleo_bono.titular (
    idtitular bigint NOT NULL,
    idpersona bigint,
    id_titular bigint NOT NULL
);


ALTER TABLE nucleo_bono.titular OWNER TO desarrollo;

--
-- TOC entry 302 (class 1259 OID 99747)
-- Name: titular_idtitular_seq; Type: SEQUENCE; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE nucleo_bono.titular ALTER COLUMN idtitular ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME nucleo_bono.titular_idtitular_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 303 (class 1259 OID 99748)
-- Name: beneficiario_seguimiento; Type: TABLE; Schema: public; Owner: desarrollo
--

CREATE TABLE public.beneficiario_seguimiento (
    beneficiario_idbeneficiario bigint NOT NULL,
    seguimientos_idobservacion integer NOT NULL
);


ALTER TABLE public.beneficiario_seguimiento OWNER TO desarrollo;

--
-- TOC entry 304 (class 1259 OID 99751)
-- Name: biometrica_empleado; Type: TABLE; Schema: reloj; Owner: desarrollo
--

CREATE TABLE reloj.biometrica_empleado (
    id_biometrica_empleado bigint NOT NULL,
    clave integer,
    codigo integer NOT NULL,
    flag integer,
    habilitado boolean,
    privilegio integer,
    usuario character varying(150),
    idpersona bigint
);


ALTER TABLE reloj.biometrica_empleado OWNER TO desarrollo;

--
-- TOC entry 305 (class 1259 OID 99754)
-- Name: biometrica_empleado_id_biometrica_empleado_seq; Type: SEQUENCE; Schema: reloj; Owner: desarrollo
--

CREATE SEQUENCE reloj.biometrica_empleado_id_biometrica_empleado_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE reloj.biometrica_empleado_id_biometrica_empleado_seq OWNER TO desarrollo;

--
-- TOC entry 4577 (class 0 OID 0)
-- Dependencies: 305
-- Name: biometrica_empleado_id_biometrica_empleado_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: desarrollo
--

ALTER SEQUENCE reloj.biometrica_empleado_id_biometrica_empleado_seq OWNED BY reloj.biometrica_empleado.id_biometrica_empleado;


--
-- TOC entry 306 (class 1259 OID 99755)
-- Name: marcador_biometrico; Type: TABLE; Schema: reloj; Owner: desarrollo
--

CREATE TABLE reloj.marcador_biometrico (
    idmarcador bigint NOT NULL,
    estado_registro boolean DEFAULT true,
    fecha_creacion timestamp without time zone,
    fecha_modificacion timestamp without time zone,
    host_creacion character varying(40),
    host_modificacion character varying(40),
    ip character varying(50),
    marca character varying(100),
    modelo character varying(100),
    nfc boolean,
    nombre_marcador character varying(100),
    pin boolean,
    puerto integer,
    reconocimientodactilar boolean,
    reconocimientofacial boolean,
    ubicacion character varying(250),
    usuario_creacion character varying(25),
    usuario_modificacion character varying(25),
    id_piso bigint
);


ALTER TABLE reloj.marcador_biometrico OWNER TO desarrollo;

--
-- TOC entry 307 (class 1259 OID 99761)
-- Name: marcador_biometrico_idmarcador_seq; Type: SEQUENCE; Schema: reloj; Owner: desarrollo
--

CREATE SEQUENCE reloj.marcador_biometrico_idmarcador_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE reloj.marcador_biometrico_idmarcador_seq OWNER TO desarrollo;

--
-- TOC entry 4578 (class 0 OID 0)
-- Dependencies: 307
-- Name: marcador_biometrico_idmarcador_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: desarrollo
--

ALTER SEQUENCE reloj.marcador_biometrico_idmarcador_seq OWNED BY reloj.marcador_biometrico.idmarcador;


--
-- TOC entry 308 (class 1259 OID 99762)
-- Name: marcados; Type: TABLE; Schema: reloj; Owner: desarrollo
--

CREATE TABLE reloj.marcados (
    id_marcados bigint NOT NULL,
    codigo integer,
    estado_registro boolean DEFAULT true,
    fecha date NOT NULL,
    hora time without time zone NOT NULL,
    ip_marcador_biometrico character varying(50),
    idmarcador bigint
);


ALTER TABLE reloj.marcados OWNER TO desarrollo;

--
-- TOC entry 309 (class 1259 OID 99766)
-- Name: marcados_id_marcados_seq; Type: SEQUENCE; Schema: reloj; Owner: desarrollo
--

CREATE SEQUENCE reloj.marcados_id_marcados_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE reloj.marcados_id_marcados_seq OWNER TO desarrollo;

--
-- TOC entry 4579 (class 0 OID 0)
-- Dependencies: 309
-- Name: marcados_id_marcados_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: desarrollo
--

ALTER SEQUENCE reloj.marcados_id_marcados_seq OWNED BY reloj.marcados.id_marcados;


--
-- TOC entry 310 (class 1259 OID 99767)
-- Name: registro_facial_biometrica; Type: TABLE; Schema: reloj; Owner: desarrollo
--

CREATE TABLE reloj.registro_facial_biometrica (
    id_registro_facial_bio_long bigint NOT NULL,
    face text NOT NULL,
    longitud_face integer NOT NULL,
    id_biometrica_empleado bigint
);


ALTER TABLE reloj.registro_facial_biometrica OWNER TO desarrollo;

--
-- TOC entry 311 (class 1259 OID 99772)
-- Name: registro_facial_biometrica_id_registro_facial_bio_long_seq; Type: SEQUENCE; Schema: reloj; Owner: desarrollo
--

CREATE SEQUENCE reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq OWNER TO desarrollo;

--
-- TOC entry 4580 (class 0 OID 0)
-- Dependencies: 311
-- Name: registro_facial_biometrica_id_registro_facial_bio_long_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: desarrollo
--

ALTER SEQUENCE reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq OWNED BY reloj.registro_facial_biometrica.id_registro_facial_bio_long;


--
-- TOC entry 312 (class 1259 OID 99773)
-- Name: registro_huella_biometrica; Type: TABLE; Schema: reloj; Owner: desarrollo
--

CREATE TABLE reloj.registro_huella_biometrica (
    id_registro_huella_biometrica bigint NOT NULL,
    huella text NOT NULL,
    indice smallint NOT NULL,
    lingitud_huella integer NOT NULL,
    id_biometrica_empleado bigint
);


ALTER TABLE reloj.registro_huella_biometrica OWNER TO desarrollo;

--
-- TOC entry 313 (class 1259 OID 99778)
-- Name: registro_huella_biometrica_id_registro_huella_biometrica_seq; Type: SEQUENCE; Schema: reloj; Owner: desarrollo
--

CREATE SEQUENCE reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq OWNER TO desarrollo;

--
-- TOC entry 4581 (class 0 OID 0)
-- Dependencies: 313
-- Name: registro_huella_biometrica_id_registro_huella_biometrica_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: desarrollo
--

ALTER SEQUENCE reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq OWNED BY reloj.registro_huella_biometrica.id_registro_huella_biometrica;


--
-- TOC entry 314 (class 1259 OID 99779)
-- Name: administrativo; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.administrativo (
    idpersona bigint NOT NULL,
    id_oficina bigint
);


ALTER TABLE rrhh.administrativo OWNER TO desarrollo;

--
-- TOC entry 315 (class 1259 OID 99782)
-- Name: cas; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.cas (
    id_cas bigint NOT NULL,
    anio integer NOT NULL,
    codigo character varying(255) NOT NULL,
    dias integer NOT NULL,
    estado boolean,
    fecha_tramite date NOT NULL,
    mes integer NOT NULL,
    nro_tramite integer NOT NULL,
    id_file_personal bigint
);


ALTER TABLE rrhh.cas OWNER TO desarrollo;

--
-- TOC entry 316 (class 1259 OID 99785)
-- Name: cas_id_cas_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.cas_id_cas_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.cas_id_cas_seq OWNER TO desarrollo;

--
-- TOC entry 4582 (class 0 OID 0)
-- Dependencies: 316
-- Name: cas_id_cas_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.cas_id_cas_seq OWNED BY rrhh.cas.id_cas;


--
-- TOC entry 317 (class 1259 OID 99786)
-- Name: centro_formacion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.centro_formacion (
    id_centro_formacion bigint NOT NULL,
    centro_formacion character varying(255),
    ciudad character varying(255),
    pais character varying(255)
);


ALTER TABLE rrhh.centro_formacion OWNER TO desarrollo;

--
-- TOC entry 318 (class 1259 OID 99791)
-- Name: centro_formacion_id_centro_formacion_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.centro_formacion_id_centro_formacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.centro_formacion_id_centro_formacion_seq OWNER TO desarrollo;

--
-- TOC entry 4583 (class 0 OID 0)
-- Dependencies: 318
-- Name: centro_formacion_id_centro_formacion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.centro_formacion_id_centro_formacion_seq OWNED BY rrhh.centro_formacion.id_centro_formacion;


--
-- TOC entry 319 (class 1259 OID 99792)
-- Name: comision_estudio; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.comision_estudio (
    adjunto character varying(255),
    cite character varying(255),
    institucion character varying(50) NOT NULL,
    invitacion character varying(255),
    pais character varying(50) NOT NULL,
    id_justificacion bigint NOT NULL
);


ALTER TABLE rrhh.comision_estudio OWNER TO desarrollo;

--
-- TOC entry 320 (class 1259 OID 99797)
-- Name: condicion_laboral; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.condicion_laboral (
    id_condicion_laboral bigint NOT NULL,
    estado boolean,
    tipo character varying(20) NOT NULL,
    id_file_personal bigint,
    idorganigramadetalle bigint
);


ALTER TABLE rrhh.condicion_laboral OWNER TO desarrollo;

--
-- TOC entry 321 (class 1259 OID 99800)
-- Name: condicion_laboral_id_condicion_laboral_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.condicion_laboral_id_condicion_laboral_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.condicion_laboral_id_condicion_laboral_seq OWNER TO desarrollo;

--
-- TOC entry 4584 (class 0 OID 0)
-- Dependencies: 321
-- Name: condicion_laboral_id_condicion_laboral_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.condicion_laboral_id_condicion_laboral_seq OWNED BY rrhh.condicion_laboral.id_condicion_laboral;


--
-- TOC entry 322 (class 1259 OID 99801)
-- Name: contrato; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.contrato (
    fecha_creacion date NOT NULL,
    fecha_fin date NOT NULL,
    fecha_inicio date NOT NULL,
    nro_contrato character varying(255) NOT NULL,
    id_condicion_laboral bigint NOT NULL,
    id_tipo_contrato bigint
);


ALTER TABLE rrhh.contrato OWNER TO desarrollo;

--
-- TOC entry 323 (class 1259 OID 99804)
-- Name: curso; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.curso (
    id_curso bigint NOT NULL,
    estado character varying(255),
    fecha_realizada date,
    tematica character varying(100) NOT NULL,
    tipo_curso character varying(100) NOT NULL,
    tipo_participacion character varying(100) NOT NULL,
    id_file_personal bigint,
    id_institucion bigint
);


ALTER TABLE rrhh.curso OWNER TO desarrollo;

--
-- TOC entry 324 (class 1259 OID 99809)
-- Name: curso_id_curso_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.curso_id_curso_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.curso_id_curso_seq OWNER TO desarrollo;

--
-- TOC entry 4585 (class 0 OID 0)
-- Dependencies: 324
-- Name: curso_id_curso_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.curso_id_curso_seq OWNED BY rrhh.curso.id_curso;


--
-- TOC entry 325 (class 1259 OID 99810)
-- Name: dependiente; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.dependiente (
    id_dependiente bigint NOT NULL,
    apellidos character varying(200) NOT NULL,
    fecha_nacimiento date NOT NULL,
    nombres character varying(200) NOT NULL,
    parentesco character varying(30) NOT NULL
);


ALTER TABLE rrhh.dependiente OWNER TO desarrollo;

--
-- TOC entry 326 (class 1259 OID 99813)
-- Name: dependiente_id_dependiente_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.dependiente_id_dependiente_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.dependiente_id_dependiente_seq OWNER TO desarrollo;

--
-- TOC entry 4586 (class 0 OID 0)
-- Dependencies: 326
-- Name: dependiente_id_dependiente_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.dependiente_id_dependiente_seq OWNED BY rrhh.dependiente.id_dependiente;


--
-- TOC entry 327 (class 1259 OID 99814)
-- Name: detalle_hora; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.detalle_hora (
    id_detalle_hora bigint NOT NULL,
    hora_entrada time without time zone,
    hora_salida time without time zone,
    id_tipo_horario bigint
);


ALTER TABLE rrhh.detalle_hora OWNER TO desarrollo;

--
-- TOC entry 328 (class 1259 OID 99817)
-- Name: detalle_hora_id_detalle_hora_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.detalle_hora_id_detalle_hora_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.detalle_hora_id_detalle_hora_seq OWNER TO desarrollo;

--
-- TOC entry 4587 (class 0 OID 0)
-- Dependencies: 328
-- Name: detalle_hora_id_detalle_hora_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.detalle_hora_id_detalle_hora_seq OWNED BY rrhh.detalle_hora.id_detalle_hora;


--
-- TOC entry 429 (class 1259 OID 101059)
-- Name: detalle_requisito; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.detalle_requisito (
    id_detalle_requito bigint NOT NULL,
    id_parametrica bigint,
    estado boolean,
    id_gestion bigint
);


ALTER TABLE rrhh.detalle_requisito OWNER TO desarrollo;

--
-- TOC entry 428 (class 1259 OID 101058)
-- Name: detalle_requisito_id_detalle_requito_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.detalle_requisito_id_detalle_requito_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.detalle_requisito_id_detalle_requito_seq OWNER TO desarrollo;

--
-- TOC entry 4588 (class 0 OID 0)
-- Dependencies: 428
-- Name: detalle_requisito_id_detalle_requito_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.detalle_requisito_id_detalle_requito_seq OWNED BY rrhh.detalle_requisito.id_detalle_requito;


--
-- TOC entry 329 (class 1259 OID 99818)
-- Name: documento; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.documento (
    id_documento bigint NOT NULL,
    estado character varying(255),
    fecha_registro date,
    observacion character varying(255),
    id_file_personal bigint,
    id_parametrica bigint
);


ALTER TABLE rrhh.documento OWNER TO desarrollo;

--
-- TOC entry 330 (class 1259 OID 99823)
-- Name: documento_id_documento_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.documento_id_documento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.documento_id_documento_seq OWNER TO desarrollo;

--
-- TOC entry 4589 (class 0 OID 0)
-- Dependencies: 330
-- Name: documento_id_documento_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.documento_id_documento_seq OWNED BY rrhh.documento.id_documento;


--
-- TOC entry 331 (class 1259 OID 99824)
-- Name: empleado; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.empleado (
    celular integer,
    codigo integer NOT NULL,
    direccion character varying(150),
    extension character varying(4) NOT NULL,
    fecha_nacimiento date NOT NULL,
    telefono integer,
    tipo_sangre character varying(10) NOT NULL,
    idpersona bigint NOT NULL
);


ALTER TABLE rrhh.empleado OWNER TO desarrollo;

--
-- TOC entry 332 (class 1259 OID 99827)
-- Name: feriado; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.feriado (
    id_feriado bigint NOT NULL,
    descripcion character varying(100) NOT NULL,
    fecha date NOT NULL,
    id_gestion bigint
);


ALTER TABLE rrhh.feriado OWNER TO desarrollo;

--
-- TOC entry 333 (class 1259 OID 99830)
-- Name: feriado_id_feriado_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.feriado_id_feriado_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.feriado_id_feriado_seq OWNER TO desarrollo;

--
-- TOC entry 4590 (class 0 OID 0)
-- Dependencies: 333
-- Name: feriado_id_feriado_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.feriado_id_feriado_seq OWNED BY rrhh.feriado.id_feriado;


--
-- TOC entry 334 (class 1259 OID 99831)
-- Name: file_personal; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.file_personal (
    id_file_personal bigint NOT NULL,
    fecha_creacion date,
    idpersona bigint
);


ALTER TABLE rrhh.file_personal OWNER TO desarrollo;

--
-- TOC entry 335 (class 1259 OID 99834)
-- Name: file_personal_id_file_personal_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.file_personal_id_file_personal_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.file_personal_id_file_personal_seq OWNER TO desarrollo;

--
-- TOC entry 4591 (class 0 OID 0)
-- Dependencies: 335
-- Name: file_personal_id_file_personal_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.file_personal_id_file_personal_seq OWNED BY rrhh.file_personal.id_file_personal;


--
-- TOC entry 336 (class 1259 OID 99835)
-- Name: genero; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.genero (
    id_parametrica bigint NOT NULL
);


ALTER TABLE rrhh.genero OWNER TO desarrollo;

--
-- TOC entry 337 (class 1259 OID 99842)
-- Name: infraccion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.infraccion (
    id_infraccion bigint NOT NULL,
    duracion integer NOT NULL,
    fecha date NOT NULL,
    unidad character varying(100) NOT NULL,
    id_kardex_asistencia bigint,
    id_tipo_infraccion bigint
);


ALTER TABLE rrhh.infraccion OWNER TO desarrollo;

--
-- TOC entry 338 (class 1259 OID 99845)
-- Name: infraccion_id_infraccion_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.infraccion_id_infraccion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.infraccion_id_infraccion_seq OWNER TO desarrollo;

--
-- TOC entry 4592 (class 0 OID 0)
-- Dependencies: 338
-- Name: infraccion_id_infraccion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.infraccion_id_infraccion_seq OWNED BY rrhh.infraccion.id_infraccion;


--
-- TOC entry 339 (class 1259 OID 99846)
-- Name: infraestructura; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.infraestructura (
    id_infraestructura bigint NOT NULL,
    descripcion character varying(100) NOT NULL,
    latitud character varying(20),
    longitud character varying(20)
);


ALTER TABLE rrhh.infraestructura OWNER TO desarrollo;

--
-- TOC entry 340 (class 1259 OID 99849)
-- Name: infraestructura_id_infraestructura_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.infraestructura_id_infraestructura_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.infraestructura_id_infraestructura_seq OWNER TO desarrollo;

--
-- TOC entry 4593 (class 0 OID 0)
-- Dependencies: 340
-- Name: infraestructura_id_infraestructura_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.infraestructura_id_infraestructura_seq OWNED BY rrhh.infraestructura.id_infraestructura;


--
-- TOC entry 341 (class 1259 OID 99850)
-- Name: institucion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.institucion (
    id_institucion bigint NOT NULL,
    ciudad character varying(50) NOT NULL,
    institucion character varying(50) NOT NULL,
    pais character varying(255)
);


ALTER TABLE rrhh.institucion OWNER TO desarrollo;

--
-- TOC entry 342 (class 1259 OID 99853)
-- Name: institucion_id_institucion_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.institucion_id_institucion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.institucion_id_institucion_seq OWNER TO desarrollo;

--
-- TOC entry 4594 (class 0 OID 0)
-- Dependencies: 342
-- Name: institucion_id_institucion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.institucion_id_institucion_seq OWNED BY rrhh.institucion.id_institucion;


--
-- TOC entry 343 (class 1259 OID 99854)
-- Name: justificacion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.justificacion (
    id_justificacion bigint NOT NULL,
    estado_justificacion character varying(20) NOT NULL,
    fecha_inicio date NOT NULL,
    fecha_solicitud date NOT NULL,
    fecha_termino date NOT NULL,
    id_file_personal bigint
);


ALTER TABLE rrhh.justificacion OWNER TO desarrollo;

--
-- TOC entry 344 (class 1259 OID 99857)
-- Name: justificacion_id_justificacion_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.justificacion_id_justificacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.justificacion_id_justificacion_seq OWNER TO desarrollo;

--
-- TOC entry 4595 (class 0 OID 0)
-- Dependencies: 344
-- Name: justificacion_id_justificacion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.justificacion_id_justificacion_seq OWNED BY rrhh.justificacion.id_justificacion;


--
-- TOC entry 345 (class 1259 OID 99858)
-- Name: kardex_asistencia; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.kardex_asistencia (
    id_kardex_asistencia bigint NOT NULL,
    estado_registro boolean NOT NULL,
    fecha date NOT NULL,
    hora time without time zone NOT NULL,
    idpersona bigint
);


ALTER TABLE rrhh.kardex_asistencia OWNER TO desarrollo;

--
-- TOC entry 346 (class 1259 OID 99861)
-- Name: kardex_asistencia_id_kardex_asistencia_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.kardex_asistencia_id_kardex_asistencia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.kardex_asistencia_id_kardex_asistencia_seq OWNER TO desarrollo;

--
-- TOC entry 4596 (class 0 OID 0)
-- Dependencies: 346
-- Name: kardex_asistencia_id_kardex_asistencia_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.kardex_asistencia_id_kardex_asistencia_seq OWNED BY rrhh.kardex_asistencia.id_kardex_asistencia;


--
-- TOC entry 347 (class 1259 OID 99862)
-- Name: licencia; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.licencia (
    adjunto character varying(255),
    concepto character varying(50) NOT NULL,
    hora_inicio time without time zone NOT NULL,
    hora_termino time without time zone NOT NULL,
    mimetype_adjunto character varying(100),
    id_justificacion bigint NOT NULL
);


ALTER TABLE rrhh.licencia OWNER TO desarrollo;

--
-- TOC entry 348 (class 1259 OID 99865)
-- Name: limite_permitido; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.limite_permitido (
    id_limite_permitido bigint NOT NULL,
    cantidad_maxima integer,
    descripcion character varying(50) NOT NULL,
    dias_para_solicitud integer,
    estado boolean,
    periodo character varying(50) NOT NULL
);


ALTER TABLE rrhh.limite_permitido OWNER TO desarrollo;

--
-- TOC entry 349 (class 1259 OID 99868)
-- Name: limite_permitido_id_limite_permitido_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.limite_permitido_id_limite_permitido_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.limite_permitido_id_limite_permitido_seq OWNER TO desarrollo;

--
-- TOC entry 4597 (class 0 OID 0)
-- Dependencies: 349
-- Name: limite_permitido_id_limite_permitido_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.limite_permitido_id_limite_permitido_seq OWNED BY rrhh.limite_permitido.id_limite_permitido;


--
-- TOC entry 350 (class 1259 OID 99869)
-- Name: medico; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.medico (
    matricula_colegio_medico character varying(25),
    idpersona bigint NOT NULL,
    id_municipio bigint
);


ALTER TABLE rrhh.medico OWNER TO desarrollo;

--
-- TOC entry 351 (class 1259 OID 99872)
-- Name: memorandum; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.memorandum (
    id_memorandu bigint NOT NULL,
    fecha_recepcion date,
    fecha_registro date,
    nombre_archivo character varying(255),
    nro_memorandum character varying(100) NOT NULL,
    id_condicion_laboral bigint,
    idpersona bigint,
    id_tipo_memorandum bigint,
    resumen character varying(255)
);


ALTER TABLE rrhh.memorandum OWNER TO desarrollo;

--
-- TOC entry 352 (class 1259 OID 99875)
-- Name: memorandum_id_memorandu_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.memorandum_id_memorandu_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.memorandum_id_memorandu_seq OWNER TO desarrollo;

--
-- TOC entry 4598 (class 0 OID 0)
-- Dependencies: 352
-- Name: memorandum_id_memorandu_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.memorandum_id_memorandu_seq OWNED BY rrhh.memorandum.id_memorandu;


--
-- TOC entry 353 (class 1259 OID 99876)
-- Name: oficina; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.oficina (
    id_oficina bigint NOT NULL,
    descripcion character varying(150) NOT NULL,
    estado boolean,
    id_piso bigint
);


ALTER TABLE rrhh.oficina OWNER TO desarrollo;

--
-- TOC entry 354 (class 1259 OID 99879)
-- Name: oficina_id_oficina_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.oficina_id_oficina_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.oficina_id_oficina_seq OWNER TO desarrollo;

--
-- TOC entry 4599 (class 0 OID 0)
-- Dependencies: 354
-- Name: oficina_id_oficina_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.oficina_id_oficina_seq OWNED BY rrhh.oficina.id_oficina;


--
-- TOC entry 355 (class 1259 OID 99880)
-- Name: parametricas; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.parametricas (
    id_parametrica bigint NOT NULL,
    abreviatura character varying(10) NOT NULL,
    descripcion character varying(50) NOT NULL,
    estado boolean
);


ALTER TABLE rrhh.parametricas OWNER TO desarrollo;

--
-- TOC entry 356 (class 1259 OID 99883)
-- Name: parametricas_id_parametrica_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.parametricas_id_parametrica_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.parametricas_id_parametrica_seq OWNER TO desarrollo;

--
-- TOC entry 4600 (class 0 OID 0)
-- Dependencies: 356
-- Name: parametricas_id_parametrica_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.parametricas_id_parametrica_seq OWNED BY rrhh.parametricas.id_parametrica;


--
-- TOC entry 357 (class 1259 OID 99884)
-- Name: permiso; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.permiso (
    concepto character varying(50) NOT NULL,
    hora_inicio time without time zone NOT NULL,
    hora_termino time without time zone NOT NULL,
    motivo character varying(100),
    id_justificacion bigint NOT NULL
);


ALTER TABLE rrhh.permiso OWNER TO desarrollo;

--
-- TOC entry 358 (class 1259 OID 99887)
-- Name: piso; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.piso (
    id_piso bigint NOT NULL,
    nombre character varying(50) NOT NULL,
    id_infraestructura bigint
);


ALTER TABLE rrhh.piso OWNER TO desarrollo;

--
-- TOC entry 359 (class 1259 OID 99890)
-- Name: piso_id_piso_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.piso_id_piso_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.piso_id_piso_seq OWNER TO desarrollo;

--
-- TOC entry 4601 (class 0 OID 0)
-- Dependencies: 359
-- Name: piso_id_piso_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.piso_id_piso_seq OWNED BY rrhh.piso.id_piso;


--
-- TOC entry 360 (class 1259 OID 99891)
-- Name: planta; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.planta (
    fecha_finalizacion date,
    id_condicion_laboral bigint NOT NULL
);


ALTER TABLE rrhh.planta OWNER TO desarrollo;

--
-- TOC entry 361 (class 1259 OID 99894)
-- Name: recindir_condicion_laboral; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.recindir_condicion_laboral (
    id_recindir_condicion_laboral bigint NOT NULL,
    motivo character varying(255),
    id_condicion_laboral bigint
);


ALTER TABLE rrhh.recindir_condicion_laboral OWNER TO desarrollo;

--
-- TOC entry 362 (class 1259 OID 99897)
-- Name: recindir_condicion_laboral_id_recindir_condicion_laboral_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq OWNER TO desarrollo;

--
-- TOC entry 4602 (class 0 OID 0)
-- Dependencies: 362
-- Name: recindir_condicion_laboral_id_recindir_condicion_laboral_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq OWNED BY rrhh.recindir_condicion_laboral.id_recindir_condicion_laboral;


--
-- TOC entry 363 (class 1259 OID 99898)
-- Name: requisito; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.requisito (
    id_parametrica bigint NOT NULL
);


ALTER TABLE rrhh.requisito OWNER TO desarrollo;

--
-- TOC entry 364 (class 1259 OID 99901)
-- Name: tipo_contrato; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_contrato (
    id_tipo_contrato bigint NOT NULL,
    estado boolean,
    tipo_contrato character varying(50) NOT NULL
);


ALTER TABLE rrhh.tipo_contrato OWNER TO desarrollo;

--
-- TOC entry 365 (class 1259 OID 99904)
-- Name: tipo_contrato_id_tipo_contrato_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_contrato_id_tipo_contrato_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_contrato_id_tipo_contrato_seq OWNER TO desarrollo;

--
-- TOC entry 4603 (class 0 OID 0)
-- Dependencies: 365
-- Name: tipo_contrato_id_tipo_contrato_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_contrato_id_tipo_contrato_seq OWNED BY rrhh.tipo_contrato.id_tipo_contrato;


--
-- TOC entry 366 (class 1259 OID 99905)
-- Name: tipo_documento; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_documento (
    id_tipo_documento bigint NOT NULL,
    tipo_documento character varying(100) NOT NULL,
    sigla_documento character varying(10)
);


ALTER TABLE rrhh.tipo_documento OWNER TO desarrollo;

--
-- TOC entry 367 (class 1259 OID 99908)
-- Name: tipo_documento_id_tipo_documento_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_documento_id_tipo_documento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_documento_id_tipo_documento_seq OWNER TO desarrollo;

--
-- TOC entry 4604 (class 0 OID 0)
-- Dependencies: 367
-- Name: tipo_documento_id_tipo_documento_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_documento_id_tipo_documento_seq OWNED BY rrhh.tipo_documento.id_tipo_documento;


--
-- TOC entry 368 (class 1259 OID 99909)
-- Name: tipo_horario; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_horario (
    id_tipo_horario bigint NOT NULL,
    descripcion character varying(100) NOT NULL,
    domingo boolean NOT NULL,
    duracion_minutos integer NOT NULL,
    estado_tipo_horario boolean NOT NULL,
    jueves boolean NOT NULL,
    lunes boolean NOT NULL,
    martes boolean NOT NULL,
    miercoles boolean NOT NULL,
    sabado boolean NOT NULL,
    viernes boolean NOT NULL,
    id_tipo_tolerancia bigint
);


ALTER TABLE rrhh.tipo_horario OWNER TO desarrollo;

--
-- TOC entry 369 (class 1259 OID 99912)
-- Name: tipo_horario_id_tipo_horario_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_horario_id_tipo_horario_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_horario_id_tipo_horario_seq OWNER TO desarrollo;

--
-- TOC entry 4605 (class 0 OID 0)
-- Dependencies: 369
-- Name: tipo_horario_id_tipo_horario_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_horario_id_tipo_horario_seq OWNED BY rrhh.tipo_horario.id_tipo_horario;


--
-- TOC entry 370 (class 1259 OID 99913)
-- Name: tipo_infraccion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_infraccion (
    id_tipo_infraccion bigint NOT NULL,
    continuidad character varying(100) NOT NULL,
    descripcion character varying(100) NOT NULL,
    desde_min integer NOT NULL,
    dias integer NOT NULL,
    hasta_min integer NOT NULL,
    nro_repeticiones integer NOT NULL,
    id_tipo_sancion bigint
);


ALTER TABLE rrhh.tipo_infraccion OWNER TO desarrollo;

--
-- TOC entry 371 (class 1259 OID 99916)
-- Name: tipo_infraccion_id_tipo_infraccion_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_infraccion_id_tipo_infraccion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_infraccion_id_tipo_infraccion_seq OWNER TO desarrollo;

--
-- TOC entry 4606 (class 0 OID 0)
-- Dependencies: 371
-- Name: tipo_infraccion_id_tipo_infraccion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_infraccion_id_tipo_infraccion_seq OWNED BY rrhh.tipo_infraccion.id_tipo_infraccion;


--
-- TOC entry 372 (class 1259 OID 99917)
-- Name: tipo_memorandum; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_memorandum (
    id_tipo_memorandum bigint NOT NULL,
    descripcion character varying(255)
);


ALTER TABLE rrhh.tipo_memorandum OWNER TO desarrollo;

--
-- TOC entry 373 (class 1259 OID 99920)
-- Name: tipo_memorandum_id_tipo_memorandum_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_memorandum_id_tipo_memorandum_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_memorandum_id_tipo_memorandum_seq OWNER TO desarrollo;

--
-- TOC entry 4607 (class 0 OID 0)
-- Dependencies: 373
-- Name: tipo_memorandum_id_tipo_memorandum_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_memorandum_id_tipo_memorandum_seq OWNED BY rrhh.tipo_memorandum.id_tipo_memorandum;


--
-- TOC entry 374 (class 1259 OID 99921)
-- Name: tipo_sancion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_sancion (
    id_tipo_sancion bigint NOT NULL,
    descripcion character varying(50) NOT NULL,
    dias_haber double precision NOT NULL,
    estado boolean
);


ALTER TABLE rrhh.tipo_sancion OWNER TO desarrollo;

--
-- TOC entry 375 (class 1259 OID 99924)
-- Name: tipo_sancion_id_tipo_sancion_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_sancion_id_tipo_sancion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_sancion_id_tipo_sancion_seq OWNER TO desarrollo;

--
-- TOC entry 4608 (class 0 OID 0)
-- Dependencies: 375
-- Name: tipo_sancion_id_tipo_sancion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_sancion_id_tipo_sancion_seq OWNED BY rrhh.tipo_sancion.id_tipo_sancion;


--
-- TOC entry 376 (class 1259 OID 99925)
-- Name: tipo_tolerancia; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.tipo_tolerancia (
    id_tipo_tolerancia bigint NOT NULL,
    descripcion character varying(50) NOT NULL,
    duracion_minutos integer NOT NULL,
    estado boolean
);


ALTER TABLE rrhh.tipo_tolerancia OWNER TO desarrollo;

--
-- TOC entry 377 (class 1259 OID 99928)
-- Name: tipo_tolerancia_id_tipo_tolerancia_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.tipo_tolerancia_id_tipo_tolerancia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.tipo_tolerancia_id_tipo_tolerancia_seq OWNER TO desarrollo;

--
-- TOC entry 4609 (class 0 OID 0)
-- Dependencies: 377
-- Name: tipo_tolerancia_id_tipo_tolerancia_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.tipo_tolerancia_id_tipo_tolerancia_seq OWNED BY rrhh.tipo_tolerancia.id_tipo_tolerancia;


--
-- TOC entry 378 (class 1259 OID 99929)
-- Name: titulo; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.titulo (
    id_titulo bigint NOT NULL,
    estado character varying(255),
    fechaobtenida date,
    gradoestudio character varying(255),
    numerotitulo character varying(255),
    pdf character varying(255),
    titulo character varying(255),
    id_centro_formacion bigint,
    id_file_personal bigint
);


ALTER TABLE rrhh.titulo OWNER TO desarrollo;

--
-- TOC entry 379 (class 1259 OID 99934)
-- Name: titulo_id_titulo_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.titulo_id_titulo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.titulo_id_titulo_seq OWNER TO desarrollo;

--
-- TOC entry 4610 (class 0 OID 0)
-- Dependencies: 379
-- Name: titulo_id_titulo_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.titulo_id_titulo_seq OWNED BY rrhh.titulo.id_titulo;


--
-- TOC entry 380 (class 1259 OID 99935)
-- Name: trabajocentrosalud; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.trabajocentrosalud (
    id_trabajo_centro_salud integer NOT NULL,
    base boolean,
    estado boolean,
    fecha_culminacion date,
    fecha_inicio date
);


ALTER TABLE rrhh.trabajocentrosalud OWNER TO desarrollo;

--
-- TOC entry 381 (class 1259 OID 99938)
-- Name: trabajocentrosalud_id_trabajo_centro_salud_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE rrhh.trabajocentrosalud ALTER COLUMN id_trabajo_centro_salud ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME rrhh.trabajocentrosalud_id_trabajo_centro_salud_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 382 (class 1259 OID 99939)
-- Name: vacacion; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.vacacion (
    saldo_actual integer NOT NULL,
    saldo_anterior integer NOT NULL,
    id_justificacion bigint NOT NULL
);


ALTER TABLE rrhh.vacacion OWNER TO desarrollo;

--
-- TOC entry 431 (class 1259 OID 101073)
-- Name: verificacion_requisito; Type: TABLE; Schema: rrhh; Owner: desarrollo
--

CREATE TABLE rrhh.verificacion_requisito (
    id_verificacion_requisito bigint NOT NULL,
    id_detalle_requisito bigint,
    id_file_personal bigint,
    id_gestion bigint,
    estado boolean
);


ALTER TABLE rrhh.verificacion_requisito OWNER TO desarrollo;

--
-- TOC entry 430 (class 1259 OID 101072)
-- Name: verificacion_requisito_id_verificacion_requisito_seq; Type: SEQUENCE; Schema: rrhh; Owner: desarrollo
--

CREATE SEQUENCE rrhh.verificacion_requisito_id_verificacion_requisito_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE rrhh.verificacion_requisito_id_verificacion_requisito_seq OWNER TO desarrollo;

--
-- TOC entry 4611 (class 0 OID 0)
-- Dependencies: 430
-- Name: verificacion_requisito_id_verificacion_requisito_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: desarrollo
--

ALTER SEQUENCE rrhh.verificacion_requisito_id_verificacion_requisito_seq OWNED BY rrhh.verificacion_requisito.id_verificacion_requisito;


--
-- TOC entry 383 (class 1259 OID 99942)
-- Name: menu; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.menu (
    idmenu bigint NOT NULL,
    caret boolean,
    descripcion character varying(255),
    estado boolean,
    fecharegistro timestamp without time zone,
    icon character varying(30) NOT NULL,
    title character varying(30) NOT NULL,
    idsistema bigint
);


ALTER TABLE seguridad.menu OWNER TO desarrollo;

--
-- TOC entry 384 (class 1259 OID 99945)
-- Name: menu_idmenu_seq; Type: SEQUENCE; Schema: seguridad; Owner: desarrollo
--

CREATE SEQUENCE seguridad.menu_idmenu_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE seguridad.menu_idmenu_seq OWNER TO desarrollo;

--
-- TOC entry 4612 (class 0 OID 0)
-- Dependencies: 384
-- Name: menu_idmenu_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: desarrollo
--

ALTER SEQUENCE seguridad.menu_idmenu_seq OWNED BY seguridad.menu.idmenu;


--
-- TOC entry 385 (class 1259 OID 99946)
-- Name: permiso; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.permiso (
    idpermiso bigint NOT NULL,
    descripcion character varying(255),
    nombre character varying(255),
    observacion character varying(255)
);


ALTER TABLE seguridad.permiso OWNER TO desarrollo;

--
-- TOC entry 386 (class 1259 OID 99951)
-- Name: permiso_idpermiso_seq; Type: SEQUENCE; Schema: seguridad; Owner: desarrollo
--

CREATE SEQUENCE seguridad.permiso_idpermiso_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE seguridad.permiso_idpermiso_seq OWNER TO desarrollo;

--
-- TOC entry 4613 (class 0 OID 0)
-- Dependencies: 386
-- Name: permiso_idpermiso_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: desarrollo
--

ALTER SEQUENCE seguridad.permiso_idpermiso_seq OWNED BY seguridad.permiso.idpermiso;


--
-- TOC entry 387 (class 1259 OID 99952)
-- Name: permisorol; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.permisorol (
    idpermiso bigint NOT NULL,
    idrol bigint NOT NULL
);


ALTER TABLE seguridad.permisorol OWNER TO desarrollo;

--
-- TOC entry 388 (class 1259 OID 99955)
-- Name: rol; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.rol (
    idrol bigint NOT NULL,
    descripcion character varying(225),
    estado boolean,
    fecharegistro date,
    rol character varying(100),
    idsistema bigint
);


ALTER TABLE seguridad.rol OWNER TO desarrollo;

--
-- TOC entry 389 (class 1259 OID 99958)
-- Name: rol_idrol_seq; Type: SEQUENCE; Schema: seguridad; Owner: desarrollo
--

CREATE SEQUENCE seguridad.rol_idrol_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE seguridad.rol_idrol_seq OWNER TO desarrollo;

--
-- TOC entry 4614 (class 0 OID 0)
-- Dependencies: 389
-- Name: rol_idrol_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: desarrollo
--

ALTER SEQUENCE seguridad.rol_idrol_seq OWNED BY seguridad.rol.idrol;


--
-- TOC entry 390 (class 1259 OID 99959)
-- Name: rolsubmenu; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.rolsubmenu (
    idrol bigint NOT NULL,
    idsubmenu bigint NOT NULL
);


ALTER TABLE seguridad.rolsubmenu OWNER TO desarrollo;

--
-- TOC entry 391 (class 1259 OID 99962)
-- Name: sistema; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.sistema (
    idsistema bigint NOT NULL,
    access_token_validity_seconds integer,
    activo boolean,
    authorities character varying(255),
    authorized_grant_types character varying(255),
    auto_approve boolean,
    client_id character varying(255),
    client_secret character varying(255),
    creado_por character varying(255),
    descripcion character varying(255),
    fecharegistro date,
    icono character varying(255),
    ip_creacion character varying(255),
    nombre character varying(255),
    refresh_token_validity_seconds integer,
    registered_redirect_uri character varying(255),
    resource_ids character varying(255),
    scope character varying(255),
    scoped boolean NOT NULL,
    secret_required boolean,
    sigla character varying(255)
);


ALTER TABLE seguridad.sistema OWNER TO desarrollo;

--
-- TOC entry 392 (class 1259 OID 99967)
-- Name: sistema_idsistema_seq; Type: SEQUENCE; Schema: seguridad; Owner: desarrollo
--

CREATE SEQUENCE seguridad.sistema_idsistema_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE seguridad.sistema_idsistema_seq OWNER TO desarrollo;

--
-- TOC entry 4615 (class 0 OID 0)
-- Dependencies: 392
-- Name: sistema_idsistema_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: desarrollo
--

ALTER SEQUENCE seguridad.sistema_idsistema_seq OWNED BY seguridad.sistema.idsistema;


--
-- TOC entry 393 (class 1259 OID 99968)
-- Name: submenu; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.submenu (
    idsubmenu bigint NOT NULL,
    estado boolean,
    fecharegistro timestamp without time zone,
    title character varying(255),
    url character varying(255),
    idmenu bigint
);


ALTER TABLE seguridad.submenu OWNER TO desarrollo;

--
-- TOC entry 394 (class 1259 OID 99973)
-- Name: submenu_idsubmenu_seq; Type: SEQUENCE; Schema: seguridad; Owner: desarrollo
--

CREATE SEQUENCE seguridad.submenu_idsubmenu_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE seguridad.submenu_idsubmenu_seq OWNER TO desarrollo;

--
-- TOC entry 4616 (class 0 OID 0)
-- Dependencies: 394
-- Name: submenu_idsubmenu_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: desarrollo
--

ALTER SEQUENCE seguridad.submenu_idsubmenu_seq OWNED BY seguridad.submenu.idsubmenu;


--
-- TOC entry 395 (class 1259 OID 99974)
-- Name: usuario; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.usuario (
    idusuario bigint NOT NULL,
    activo boolean,
    clave character varying(70),
    fecharegistro date,
    usuario character varying(40),
    idpersona bigint
);


ALTER TABLE seguridad.usuario OWNER TO desarrollo;

--
-- TOC entry 396 (class 1259 OID 99977)
-- Name: usuario_idusuario_seq; Type: SEQUENCE; Schema: seguridad; Owner: desarrollo
--

CREATE SEQUENCE seguridad.usuario_idusuario_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


ALTER TABLE seguridad.usuario_idusuario_seq OWNER TO desarrollo;

--
-- TOC entry 4617 (class 0 OID 0)
-- Dependencies: 396
-- Name: usuario_idusuario_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: desarrollo
--

ALTER SEQUENCE seguridad.usuario_idusuario_seq OWNED BY seguridad.usuario.idusuario;


--
-- TOC entry 397 (class 1259 OID 99978)
-- Name: usuariopermiso; Type: TABLE; Schema: seguridad; Owner: desarrollo
--

CREATE TABLE seguridad.usuariopermiso (
    idusuario bigint NOT NULL,
    idpermiso bigint NOT NULL
);


ALTER TABLE seguridad.usuariopermiso OWNER TO desarrollo;

--
-- TOC entry 398 (class 1259 OID 99981)
-- Name: causa; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.causa (
    id_causa bigint NOT NULL,
    descripcion_causa character varying(255),
    estado boolean
);


ALTER TABLE subsidio.causa OWNER TO desarrollo;

--
-- TOC entry 399 (class 1259 OID 99984)
-- Name: causa_id_causa_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.causa ALTER COLUMN id_causa ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.causa_id_causa_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 400 (class 1259 OID 99985)
-- Name: control_subsidio; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.control_subsidio (
    id_control_subsidio bigint NOT NULL,
    fecha_control date,
    idcontrol bigint,
    idsubsidio bigint
);


ALTER TABLE subsidio.control_subsidio OWNER TO desarrollo;

--
-- TOC entry 401 (class 1259 OID 99988)
-- Name: control_subsidio_id_control_subsidio_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.control_subsidio ALTER COLUMN id_control_subsidio ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.control_subsidio_id_control_subsidio_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 402 (class 1259 OID 99989)
-- Name: convenio_sedem; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.convenio_sedem (
    id_conveni_sedem bigint NOT NULL,
    descripcion_convenio character varying(255),
    estado boolean
);


ALTER TABLE subsidio.convenio_sedem OWNER TO desarrollo;

--
-- TOC entry 403 (class 1259 OID 99992)
-- Name: convenio_sedem_id_conveni_sedem_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.convenio_sedem ALTER COLUMN id_conveni_sedem ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.convenio_sedem_id_conveni_sedem_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 404 (class 1259 OID 99993)
-- Name: detalle_causa; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.detalle_causa (
    id_detalle_causa bigint NOT NULL,
    idcausa bigint,
    idprovincia bigint,
    idsuspencionsubsidio bigint
);


ALTER TABLE subsidio.detalle_causa OWNER TO desarrollo;

--
-- TOC entry 405 (class 1259 OID 99996)
-- Name: detalle_causa_id_detalle_causa_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.detalle_causa ALTER COLUMN id_detalle_causa ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.detalle_causa_id_detalle_causa_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 406 (class 1259 OID 99997)
-- Name: detalle_paquete; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.detalle_paquete (
    id_detalle_paquete bigint NOT NULL,
    cantidad integer,
    estado boolean,
    idpaquete bigint,
    idproducto bigint
);


ALTER TABLE subsidio.detalle_paquete OWNER TO desarrollo;

--
-- TOC entry 407 (class 1259 OID 100000)
-- Name: detalle_paquete_id_detalle_paquete_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.detalle_paquete ALTER COLUMN id_detalle_paquete ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.detalle_paquete_id_detalle_paquete_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 408 (class 1259 OID 100001)
-- Name: entrega_paquete; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.entrega_paquete (
    id_entrega_paquete bigint NOT NULL,
    fecha_entrega date,
    hora_entrega time without time zone,
    idpaquetehabilitado bigint,
    idpuntodistribucionsedem bigint
);


ALTER TABLE subsidio.entrega_paquete OWNER TO desarrollo;

--
-- TOC entry 409 (class 1259 OID 100004)
-- Name: entrega_paquete_id_entrega_paquete_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.entrega_paquete ALTER COLUMN id_entrega_paquete ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.entrega_paquete_id_entrega_paquete_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 410 (class 1259 OID 100005)
-- Name: paquete; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.paquete (
    id_paquete bigint NOT NULL,
    descripcion_paquete character varying(255),
    estado boolean,
    idconveniosedem bigint,
    idtipopaquete bigint
);


ALTER TABLE subsidio.paquete OWNER TO desarrollo;

--
-- TOC entry 411 (class 1259 OID 100008)
-- Name: paquete_departamento; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.paquete_departamento (
    id_paquete_departamento bigint NOT NULL,
    estado boolean,
    iddepartamento bigint,
    idpaquete bigint
);


ALTER TABLE subsidio.paquete_departamento OWNER TO desarrollo;

--
-- TOC entry 412 (class 1259 OID 100011)
-- Name: paquete_departamento_id_paquete_departamento_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.paquete_departamento ALTER COLUMN id_paquete_departamento ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.paquete_departamento_id_paquete_departamento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 413 (class 1259 OID 100012)
-- Name: paquete_habilitado; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.paquete_habilitado (
    id_paquete_habilitado bigint NOT NULL,
    idcontrolsubsidio bigint,
    idpaquete bigint
);


ALTER TABLE subsidio.paquete_habilitado OWNER TO desarrollo;

--
-- TOC entry 414 (class 1259 OID 100015)
-- Name: paquete_habilitado_id_paquete_habilitado_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.paquete_habilitado ALTER COLUMN id_paquete_habilitado ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.paquete_habilitado_id_paquete_habilitado_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 415 (class 1259 OID 100016)
-- Name: paquete_id_paquete_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.paquete ALTER COLUMN id_paquete ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.paquete_id_paquete_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 416 (class 1259 OID 100017)
-- Name: producto; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.producto (
    id_producto bigint NOT NULL,
    descripcion_producto character varying(255),
    estado boolean,
    unidad character varying(255)
);


ALTER TABLE subsidio.producto OWNER TO desarrollo;

--
-- TOC entry 417 (class 1259 OID 100022)
-- Name: producto_id_producto_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.producto ALTER COLUMN id_producto ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.producto_id_producto_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 418 (class 1259 OID 100023)
-- Name: punto_distribucion_sedem; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.punto_distribucion_sedem (
    id_punto_distribucion_sedem bigint NOT NULL,
    direccion character varying(255),
    idlocalidad bigint,
    idtipopuntodistribucion bigint
);


ALTER TABLE subsidio.punto_distribucion_sedem OWNER TO desarrollo;

--
-- TOC entry 419 (class 1259 OID 100026)
-- Name: punto_distribucion_sedem_id_punto_distribucion_sedem_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.punto_distribucion_sedem ALTER COLUMN id_punto_distribucion_sedem ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.punto_distribucion_sedem_id_punto_distribucion_sedem_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 420 (class 1259 OID 100027)
-- Name: subsidio; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.subsidio (
    id_subsidio bigint NOT NULL,
    estado boolean,
    fecha_conclusion date,
    fecha_habilitacion date,
    idcorresponsabilidad bigint
);


ALTER TABLE subsidio.subsidio OWNER TO desarrollo;

--
-- TOC entry 421 (class 1259 OID 100030)
-- Name: subsidio_id_subsidio_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.subsidio ALTER COLUMN id_subsidio ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.subsidio_id_subsidio_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 422 (class 1259 OID 100031)
-- Name: suspencion_subsidio; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.suspencion_subsidio (
    id_suspencion_subsidio bigint NOT NULL,
    comprobante_causal character varying(255),
    fecha_suspencion date,
    idsubsidio bigint
);


ALTER TABLE subsidio.suspencion_subsidio OWNER TO desarrollo;

--
-- TOC entry 423 (class 1259 OID 100034)
-- Name: suspencion_subsidio_id_suspencion_subsidio_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.suspencion_subsidio ALTER COLUMN id_suspencion_subsidio ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.suspencion_subsidio_id_suspencion_subsidio_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 424 (class 1259 OID 100035)
-- Name: tipo_paquete; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.tipo_paquete (
    id_tipo_paquete bigint NOT NULL,
    descripcion_tipo_paquete character varying(255),
    estado boolean
);


ALTER TABLE subsidio.tipo_paquete OWNER TO desarrollo;

--
-- TOC entry 425 (class 1259 OID 100038)
-- Name: tipo_paquete_id_tipo_paquete_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.tipo_paquete ALTER COLUMN id_tipo_paquete ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.tipo_paquete_id_tipo_paquete_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 426 (class 1259 OID 100039)
-- Name: tipo_punto_distribucion; Type: TABLE; Schema: subsidio; Owner: desarrollo
--

CREATE TABLE subsidio.tipo_punto_distribucion (
    id_tipo_punto_distribucion bigint NOT NULL,
    descripcion_tipo_punto_distribucion character varying(255),
    estado boolean
);


ALTER TABLE subsidio.tipo_punto_distribucion OWNER TO desarrollo;

--
-- TOC entry 427 (class 1259 OID 100042)
-- Name: tipo_punto_distribucion_id_tipo_punto_distribucion_seq; Type: SEQUENCE; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE subsidio.tipo_punto_distribucion ALTER COLUMN id_tipo_punto_distribucion ADD GENERATED BY DEFAULT AS IDENTITY (
    SEQUENCE NAME subsidio.tipo_punto_distribucion_id_tipo_punto_distribucion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1
);


--
-- TOC entry 3743 (class 2604 OID 100043)
-- Name: cargos idcargo; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.cargos ALTER COLUMN idcargo SET DEFAULT nextval('estructura_organizacional.cargos_idcargo_seq'::regclass);


--
-- TOC entry 3745 (class 2604 OID 100044)
-- Name: categorias idcategoria; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.categorias ALTER COLUMN idcategoria SET DEFAULT nextval('estructura_organizacional.categorias_idcategoria_seq'::regclass);


--
-- TOC entry 3746 (class 2604 OID 100045)
-- Name: detalle_escala_salarial id_detalle_escala_salarial; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial ALTER COLUMN id_detalle_escala_salarial SET DEFAULT nextval('estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq'::regclass);


--
-- TOC entry 3748 (class 2604 OID 100046)
-- Name: direccion_administrativa idda; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.direccion_administrativa ALTER COLUMN idda SET DEFAULT nextval('estructura_organizacional.direccion_administrativa_idda_seq'::regclass);


--
-- TOC entry 3750 (class 2604 OID 100047)
-- Name: entidad identidad; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.entidad ALTER COLUMN identidad SET DEFAULT nextval('estructura_organizacional.entidad_identidad_seq'::regclass);


--
-- TOC entry 3751 (class 2604 OID 100048)
-- Name: escala_salarial id_escala_salarial; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial ALTER COLUMN id_escala_salarial SET DEFAULT nextval('estructura_organizacional.escala_salarial_id_escala_salarial_seq'::regclass);


--
-- TOC entry 3753 (class 2604 OID 100049)
-- Name: fuente_financiamiento id_fuente_financiamiento; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.fuente_financiamiento ALTER COLUMN id_fuente_financiamiento SET DEFAULT nextval('estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq'::regclass);


--
-- TOC entry 3755 (class 2604 OID 100050)
-- Name: organigrama idorganigrama; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama ALTER COLUMN idorganigrama SET DEFAULT nextval('estructura_organizacional.organigrama_idorganigrama_seq'::regclass);


--
-- TOC entry 3757 (class 2604 OID 100051)
-- Name: organigrama_detalle idorganigramadetalle; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle ALTER COLUMN idorganigramadetalle SET DEFAULT nextval('estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq'::regclass);


--
-- TOC entry 3758 (class 2604 OID 100052)
-- Name: organo_financiador id_organo_financiador; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organo_financiador ALTER COLUMN id_organo_financiador SET DEFAULT nextval('estructura_organizacional.organo_financiador_id_organo_financiador_seq'::regclass);


--
-- TOC entry 3760 (class 2604 OID 100053)
-- Name: puestos idpuesto; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.puestos ALTER COLUMN idpuesto SET DEFAULT nextval('estructura_organizacional.puestos_idpuesto_seq'::regclass);


--
-- TOC entry 3762 (class 2604 OID 100054)
-- Name: unidad_organizacional iduo; Type: DEFAULT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.unidad_organizacional ALTER COLUMN iduo SET DEFAULT nextval('estructura_organizacional.unidad_organizacional_iduo_seq'::regclass);


--
-- TOC entry 3763 (class 2604 OID 100055)
-- Name: asignacion_redsalud_centrosalud id_asignacion_redsalud_centrosalud; Type: DEFAULT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.asignacion_redsalud_centrosalud ALTER COLUMN id_asignacion_redsalud_centrosalud SET DEFAULT nextval('nucleo.asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq'::regclass);


--
-- TOC entry 3764 (class 2604 OID 100056)
-- Name: centro_salud id_centro_salud; Type: DEFAULT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.centro_salud ALTER COLUMN id_centro_salud SET DEFAULT nextval('nucleo.centro_salud_id_centro_salud_seq'::regclass);


--
-- TOC entry 3765 (class 2604 OID 100057)
-- Name: gestion id_gestion; Type: DEFAULT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.gestion ALTER COLUMN id_gestion SET DEFAULT nextval('nucleo.gestion_id_gestion_seq'::regclass);


--
-- TOC entry 3766 (class 2604 OID 100058)
-- Name: red_salud id_red_salud; Type: DEFAULT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.red_salud ALTER COLUMN id_red_salud SET DEFAULT nextval('nucleo.red_salud_id_red_salud_seq'::regclass);


--
-- TOC entry 3767 (class 2604 OID 100059)
-- Name: biometrica_empleado id_biometrica_empleado; Type: DEFAULT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.biometrica_empleado ALTER COLUMN id_biometrica_empleado SET DEFAULT nextval('reloj.biometrica_empleado_id_biometrica_empleado_seq'::regclass);


--
-- TOC entry 3769 (class 2604 OID 100060)
-- Name: marcador_biometrico idmarcador; Type: DEFAULT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.marcador_biometrico ALTER COLUMN idmarcador SET DEFAULT nextval('reloj.marcador_biometrico_idmarcador_seq'::regclass);


--
-- TOC entry 3771 (class 2604 OID 100061)
-- Name: marcados id_marcados; Type: DEFAULT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.marcados ALTER COLUMN id_marcados SET DEFAULT nextval('reloj.marcados_id_marcados_seq'::regclass);


--
-- TOC entry 3772 (class 2604 OID 100062)
-- Name: registro_facial_biometrica id_registro_facial_bio_long; Type: DEFAULT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.registro_facial_biometrica ALTER COLUMN id_registro_facial_bio_long SET DEFAULT nextval('reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq'::regclass);


--
-- TOC entry 3773 (class 2604 OID 100063)
-- Name: registro_huella_biometrica id_registro_huella_biometrica; Type: DEFAULT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.registro_huella_biometrica ALTER COLUMN id_registro_huella_biometrica SET DEFAULT nextval('reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq'::regclass);


--
-- TOC entry 3774 (class 2604 OID 100064)
-- Name: cas id_cas; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.cas ALTER COLUMN id_cas SET DEFAULT nextval('rrhh.cas_id_cas_seq'::regclass);


--
-- TOC entry 3775 (class 2604 OID 100065)
-- Name: centro_formacion id_centro_formacion; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.centro_formacion ALTER COLUMN id_centro_formacion SET DEFAULT nextval('rrhh.centro_formacion_id_centro_formacion_seq'::regclass);


--
-- TOC entry 3776 (class 2604 OID 100066)
-- Name: condicion_laboral id_condicion_laboral; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.condicion_laboral ALTER COLUMN id_condicion_laboral SET DEFAULT nextval('rrhh.condicion_laboral_id_condicion_laboral_seq'::regclass);


--
-- TOC entry 3777 (class 2604 OID 100067)
-- Name: curso id_curso; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.curso ALTER COLUMN id_curso SET DEFAULT nextval('rrhh.curso_id_curso_seq'::regclass);


--
-- TOC entry 3778 (class 2604 OID 100068)
-- Name: dependiente id_dependiente; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.dependiente ALTER COLUMN id_dependiente SET DEFAULT nextval('rrhh.dependiente_id_dependiente_seq'::regclass);


--
-- TOC entry 3779 (class 2604 OID 100069)
-- Name: detalle_hora id_detalle_hora; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_hora ALTER COLUMN id_detalle_hora SET DEFAULT nextval('rrhh.detalle_hora_id_detalle_hora_seq'::regclass);


--
-- TOC entry 3808 (class 2604 OID 101062)
-- Name: detalle_requisito id_detalle_requito; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_requisito ALTER COLUMN id_detalle_requito SET DEFAULT nextval('rrhh.detalle_requisito_id_detalle_requito_seq'::regclass);


--
-- TOC entry 3780 (class 2604 OID 100070)
-- Name: documento id_documento; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.documento ALTER COLUMN id_documento SET DEFAULT nextval('rrhh.documento_id_documento_seq'::regclass);


--
-- TOC entry 3781 (class 2604 OID 100071)
-- Name: feriado id_feriado; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.feriado ALTER COLUMN id_feriado SET DEFAULT nextval('rrhh.feriado_id_feriado_seq'::regclass);


--
-- TOC entry 3782 (class 2604 OID 100072)
-- Name: file_personal id_file_personal; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.file_personal ALTER COLUMN id_file_personal SET DEFAULT nextval('rrhh.file_personal_id_file_personal_seq'::regclass);


--
-- TOC entry 3783 (class 2604 OID 100074)
-- Name: infraccion id_infraccion; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.infraccion ALTER COLUMN id_infraccion SET DEFAULT nextval('rrhh.infraccion_id_infraccion_seq'::regclass);


--
-- TOC entry 3784 (class 2604 OID 100075)
-- Name: infraestructura id_infraestructura; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.infraestructura ALTER COLUMN id_infraestructura SET DEFAULT nextval('rrhh.infraestructura_id_infraestructura_seq'::regclass);


--
-- TOC entry 3785 (class 2604 OID 100076)
-- Name: institucion id_institucion; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.institucion ALTER COLUMN id_institucion SET DEFAULT nextval('rrhh.institucion_id_institucion_seq'::regclass);


--
-- TOC entry 3786 (class 2604 OID 100077)
-- Name: justificacion id_justificacion; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.justificacion ALTER COLUMN id_justificacion SET DEFAULT nextval('rrhh.justificacion_id_justificacion_seq'::regclass);


--
-- TOC entry 3787 (class 2604 OID 100078)
-- Name: kardex_asistencia id_kardex_asistencia; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.kardex_asistencia ALTER COLUMN id_kardex_asistencia SET DEFAULT nextval('rrhh.kardex_asistencia_id_kardex_asistencia_seq'::regclass);


--
-- TOC entry 3788 (class 2604 OID 100079)
-- Name: limite_permitido id_limite_permitido; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.limite_permitido ALTER COLUMN id_limite_permitido SET DEFAULT nextval('rrhh.limite_permitido_id_limite_permitido_seq'::regclass);


--
-- TOC entry 3789 (class 2604 OID 100080)
-- Name: memorandum id_memorandu; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.memorandum ALTER COLUMN id_memorandu SET DEFAULT nextval('rrhh.memorandum_id_memorandu_seq'::regclass);


--
-- TOC entry 3790 (class 2604 OID 100081)
-- Name: oficina id_oficina; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.oficina ALTER COLUMN id_oficina SET DEFAULT nextval('rrhh.oficina_id_oficina_seq'::regclass);


--
-- TOC entry 3791 (class 2604 OID 100082)
-- Name: parametricas id_parametrica; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.parametricas ALTER COLUMN id_parametrica SET DEFAULT nextval('rrhh.parametricas_id_parametrica_seq'::regclass);


--
-- TOC entry 3792 (class 2604 OID 100083)
-- Name: piso id_piso; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.piso ALTER COLUMN id_piso SET DEFAULT nextval('rrhh.piso_id_piso_seq'::regclass);


--
-- TOC entry 3793 (class 2604 OID 100084)
-- Name: recindir_condicion_laboral id_recindir_condicion_laboral; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.recindir_condicion_laboral ALTER COLUMN id_recindir_condicion_laboral SET DEFAULT nextval('rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq'::regclass);


--
-- TOC entry 3794 (class 2604 OID 100085)
-- Name: tipo_contrato id_tipo_contrato; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_contrato ALTER COLUMN id_tipo_contrato SET DEFAULT nextval('rrhh.tipo_contrato_id_tipo_contrato_seq'::regclass);


--
-- TOC entry 3795 (class 2604 OID 100086)
-- Name: tipo_documento id_tipo_documento; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_documento ALTER COLUMN id_tipo_documento SET DEFAULT nextval('rrhh.tipo_documento_id_tipo_documento_seq'::regclass);


--
-- TOC entry 3796 (class 2604 OID 100087)
-- Name: tipo_horario id_tipo_horario; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_horario ALTER COLUMN id_tipo_horario SET DEFAULT nextval('rrhh.tipo_horario_id_tipo_horario_seq'::regclass);


--
-- TOC entry 3797 (class 2604 OID 100088)
-- Name: tipo_infraccion id_tipo_infraccion; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_infraccion ALTER COLUMN id_tipo_infraccion SET DEFAULT nextval('rrhh.tipo_infraccion_id_tipo_infraccion_seq'::regclass);


--
-- TOC entry 3798 (class 2604 OID 100089)
-- Name: tipo_memorandum id_tipo_memorandum; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_memorandum ALTER COLUMN id_tipo_memorandum SET DEFAULT nextval('rrhh.tipo_memorandum_id_tipo_memorandum_seq'::regclass);


--
-- TOC entry 3799 (class 2604 OID 100090)
-- Name: tipo_sancion id_tipo_sancion; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_sancion ALTER COLUMN id_tipo_sancion SET DEFAULT nextval('rrhh.tipo_sancion_id_tipo_sancion_seq'::regclass);


--
-- TOC entry 3800 (class 2604 OID 100091)
-- Name: tipo_tolerancia id_tipo_tolerancia; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_tolerancia ALTER COLUMN id_tipo_tolerancia SET DEFAULT nextval('rrhh.tipo_tolerancia_id_tipo_tolerancia_seq'::regclass);


--
-- TOC entry 3801 (class 2604 OID 100092)
-- Name: titulo id_titulo; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.titulo ALTER COLUMN id_titulo SET DEFAULT nextval('rrhh.titulo_id_titulo_seq'::regclass);


--
-- TOC entry 3809 (class 2604 OID 101076)
-- Name: verificacion_requisito id_verificacion_requisito; Type: DEFAULT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.verificacion_requisito ALTER COLUMN id_verificacion_requisito SET DEFAULT nextval('rrhh.verificacion_requisito_id_verificacion_requisito_seq'::regclass);


--
-- TOC entry 3802 (class 2604 OID 100093)
-- Name: menu idmenu; Type: DEFAULT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.menu ALTER COLUMN idmenu SET DEFAULT nextval('seguridad.menu_idmenu_seq'::regclass);


--
-- TOC entry 3803 (class 2604 OID 100094)
-- Name: permiso idpermiso; Type: DEFAULT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.permiso ALTER COLUMN idpermiso SET DEFAULT nextval('seguridad.permiso_idpermiso_seq'::regclass);


--
-- TOC entry 3804 (class 2604 OID 100095)
-- Name: rol idrol; Type: DEFAULT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.rol ALTER COLUMN idrol SET DEFAULT nextval('seguridad.rol_idrol_seq'::regclass);


--
-- TOC entry 3805 (class 2604 OID 100096)
-- Name: sistema idsistema; Type: DEFAULT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.sistema ALTER COLUMN idsistema SET DEFAULT nextval('seguridad.sistema_idsistema_seq'::regclass);


--
-- TOC entry 3806 (class 2604 OID 100097)
-- Name: submenu idsubmenu; Type: DEFAULT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.submenu ALTER COLUMN idsubmenu SET DEFAULT nextval('seguridad.submenu_idsubmenu_seq'::regclass);


--
-- TOC entry 3807 (class 2604 OID 100098)
-- Name: usuario idusuario; Type: DEFAULT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuario ALTER COLUMN idusuario SET DEFAULT nextval('seguridad.usuario_idusuario_seq'::regclass);


--
-- TOC entry 4340 (class 0 OID 99533)
-- Dependencies: 217
-- Data for Name: beneficiario; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.beneficiario (idbeneficiario, cartasolicitud, celular, codigounico, correoelectronico, cuentabanco, cuentabancoestadistico, cuentabancoinformatico, departamento, documentoidentidad, extractobancario, fechanacimiento, id, nombrecompleto, observado, primerapellido, primernombre, segundoapellido, segundonombre, tercerapellido, tercernombre, tipocuenta, usuarioestadistico, usuarioinformatico, usuarioupdate, verificado) FROM stdin;
\.


--
-- TOC entry 4342 (class 0 OID 99539)
-- Dependencies: 219
-- Data for Name: beneficiario_seguimiento; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.beneficiario_seguimiento (beneficiariobancarizacion_idbeneficiario, seguimientos_idobservacion, beneficiario_idbeneficiario) FROM stdin;
\.


--
-- TOC entry 4343 (class 0 OID 99542)
-- Dependencies: 220
-- Data for Name: cuentabancaria; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.cuentabancaria (idcuentabancaria, estado, numerocuenta, id_cuenta_bancaria, numero_cuenta, id_titular) FROM stdin;
\.


--
-- TOC entry 4345 (class 0 OID 99546)
-- Dependencies: 222
-- Data for Name: entidadbancaria; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.entidadbancaria (identidadbancaria, descripcion, estado, tipoentidadbancaria, id_entidad_bancaria, tipo_entidad_bancaria) FROM stdin;
\.


--
-- TOC entry 4347 (class 0 OID 99550)
-- Dependencies: 224
-- Data for Name: seguimiento; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.seguimiento (idseguimiento, descripcion, fecharegistro, usuario, idobservacion, observacion, idverificacion, id_verificacion) FROM stdin;
\.


--
-- TOC entry 4349 (class 0 OID 99554)
-- Dependencies: 226
-- Data for Name: tipocuenta; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.tipocuenta (idtipocuenta, descripciontipocuenta, estado, identidadbancaria, id_tipo_cuenta, codigo_beneficiario, id_entidad_bancaria) FROM stdin;
\.


--
-- TOC entry 4351 (class 0 OID 99558)
-- Dependencies: 228
-- Data for Name: verificacion; Type: TABLE DATA; Schema: bancarizacion; Owner: desarrollo
--

COPY bancarizacion.verificacion (idverificacion, cartasolicitud, departamento, extractobancario, nrocuentaestadistico, nrocuentainformatico, observado, usuarioestadistico, usuarioinformatico, usuarioupate, verificado, idcuentabancaria, idtipocuenta, id_verificacion, carta_solicitud, extracto_bancario, nro_cuenta_estadistico, nro_cuenta_informatico, usuario_estadistico, usuario_informatico, usuario_update, id_cuenta_bancaria, id_tipo_cuenta) FROM stdin;
\.


--
-- TOC entry 4353 (class 0 OID 99562)
-- Dependencies: 230
-- Data for Name: cargos; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.cargos (idcargo, codigo, descripcion, estado, estado_registro, fecha_creacion, fecha_fin, fecha_inicio, fecha_modificacion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion) FROM stdin;
46	044	PROFESIONAL EN PRESUPUESTO	BORRADOR	t	2022-05-16 17:19:14.344189	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
47	045	TECNICO EN CONTABILIDAD	BORRADOR	t	2022-05-16 17:19:57.972811	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
2	12	PROFESIONAL EN GESTION INSTITUCIONAL	BORRADOR	f	2022-05-12 13:33:51.887076	\N	2022-05-12	2022-05-16 12:31:43.289945	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
1	01	COORDINADORA NACIONAL	BORRADOR	f	2022-05-12 13:33:03.25413	\N	2022-05-12	2022-05-16 12:31:53.576622	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
4	002	PROFESIONAL EN GESTION INSTITUCIONAL	BORRADOR	t	2022-05-16 12:33:18.266192	2022-12-31	2022-05-12	2022-05-16 12:33:37.710042	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
3	001	COORDINADOR(A) NACIONAL	BORRADOR	t	2022-05-16 12:32:41.937409	2022-12-31	2022-05-12	2022-05-16 12:33:56.001096	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
5	003	SECRETARIA DE COORDINACION NACIONAL	BORRADOR	t	2022-05-16 12:34:58.096033	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
6	004	CHOFER DE COORDINACION NACIONAL	BORRADOR	t	2022-05-16 12:35:38.950126	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
7	005	MENSAJERO	BORRADOR	t	2022-05-16 12:36:08.975424	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
8	006	RECEPCIONISTA	BORRADOR	t	2022-05-16 12:36:51.264232	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
9	007	PROFESIONAL EN GESTION JURIDICA	BORRADOR	t	2022-05-16 12:38:30.33019	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
10	008	TECNICO JURIDICO	BORRADOR	t	2022-05-16 12:39:19.677889	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
11	009	PROFESIONAL EN COMUNICACION	BORRADOR	t	2022-05-16 12:39:47.258162	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
12	010	TECNICO EN COMUNICACION	BORRADOR	t	2022-05-16 12:40:20.348761	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
13	011	RESPONSABLE DE PLANIFICACION ESTRATEGICA E INFORMACION	BORRADOR	t	2022-05-16 12:41:18.469949	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
14	012	TECNICO EN PLANIFICACION	BORRADOR	t	2022-05-16 12:41:53.319449	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
15	013	PROFESIONAL EN DESARROLLO ORGANIZACIONAL	BORRADOR	t	2022-05-16 12:42:33.23285	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
16	014	PROFESIONAL EN INFORMACION Y MONITOREO	BORRADOR	t	2022-05-16 12:43:31.791157	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
17	015	TECNICO EN INFORMACION Y ARCHIVO	BORRADOR	t	2022-05-16 12:44:08.531234	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
18	016	JEFE DE OPERACIONES Y SISTEMAS	BORRADOR	t	2022-05-16 12:45:14.285763	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
19	017	SECRETARIA DE OPERACIONES Y PLANIFICACION	BORRADOR	t	2022-05-16 12:45:57.262375	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
20	018	RESPONSABLE DE SISTEMAS E INFORMATICA	BORRADOR	t	2022-05-16 12:47:04.633761	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
21	019	PROFESIONAL ADMINISTRADOR DE BASE DE DATOS	BORRADOR	t	2022-05-16 16:50:23.2588	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
22	020	PROFESIONAL EN INFRAESTRUCTURA Y SEGURIDAD	BORRADOR	t	2022-05-16 16:51:05.84609	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
23	021	PROFESIONAL DESARROLLADOR	BORRADOR	t	2022-05-16 16:51:36.181151	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
24	022	TECNICO INFORMATICO	BORRADOR	t	2022-05-16 16:52:05.147773	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
25	023	TECNICO EN BASE DE DATOS	BORRADOR	t	2022-05-16 16:52:35.779771	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
26	024	TECNICO ESTADISTICO I	BORRADOR	t	2022-05-16 16:53:25.103534	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
27	025	AUXILIAR SISTEMAS	BORRADOR	t	2022-05-16 16:53:56.029168	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
28	026	TECNICO EN SOPORTE TECNICO	BORRADOR	t	2022-05-16 16:54:23.939424	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
29	027	RESPONSABLE DE OPERACIONES	BORRADOR	t	2022-05-16 16:55:23.139416	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
30	028	PROFESIONAL OPERATIVO EN GESTION DE SALUD OFICINA NACIONAL	BORRADOR	t	2022-05-16 16:57:05.568479	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
31	029	TECNICO OPERATIVO EN GESTION DE SUBSIDIO OFICINA NACIONAL	BORRADOR	t	2022-05-16 16:58:06.179893	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
32	030	TECNICO OPERATIVO	BORRADOR	t	2022-05-16 16:58:48.115834	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
33	031	TECNICO EN INFORMACION OPERATIVA	BORRADOR	t	2022-05-16 16:59:16.954972	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
34	032	JEFE ADMINISTRATIVO FINANCIERO	BORRADOR	t	2022-05-16 17:00:11.002695	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
35	033	SECRETARIA DE ADMINISTRACION Y FINANZAS	BORRADOR	t	2022-05-16 17:00:51.567743	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
36	034	RESPONSABLE ADMINISTRATIVO	BORRADOR	t	2022-05-16 17:01:59.849814	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
37	035	PROFESIONAL EN CONTRATACIONES Y ADQUISICIONES	BORRADOR	t	2022-05-16 17:02:58.952905	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
38	036	TECNICO EN CONTRATACIONES	BORRADOR	t	2022-05-16 17:03:35.89311	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
39	037	TECNICO EN SERVICIOS GENERALES	BORRADOR	t	2022-05-16 17:04:12.657961	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
40	038	TECNICO EN ACTIVOS FIJOS	BORRADOR	t	2022-05-16 17:04:38.915995	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
41	039	TECNICO EN ALMACENES	BORRADOR	t	2022-05-16 17:05:09.469037	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
42	040	TECNICO EN ARCHIVO	BORRADOR	t	2022-05-16 17:05:50.47589	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
43	041	TECNICO DE APOYO EN ARCHIVO	BORRADOR	t	2022-05-16 17:15:39.294632	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
44	042	AUXILIAR ADMINISTRATIVO Y LIMPIEZA	BORRADOR	t	2022-05-16 17:16:19.551165	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
45	043	RESPONSABLE FINANCIERO	BORRADOR	t	2022-05-16 17:18:17.796039	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
48	046	TECNICO EN DESCARGO	BORRADOR	t	2022-05-16 17:21:43.168409	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
49	047	AUXILIAR EN CONTABILIDAD	BORRADOR	t	2022-05-16 17:22:13.906548	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
50	048	RESPONSABLE DE RECURSOS HUMANOS	BORRADOR	t	2022-05-16 17:23:09.166085	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
51	049	PROFESIONAL EN RECURSOS HUMANOS	BORRADOR	t	2022-05-16 17:23:43.086621	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
52	050	TECNICO EN RECURSOS HUMANOS HABILITADO	BORRADOR	t	2022-05-16 17:24:15.902368	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
53	051	TECNICO EN RECURSOS HUMANOS	BORRADOR	t	2022-05-16 17:24:52.201234	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
54	052	TECNICO DE APOYO EN RECURSOS HUMANOS	BORRADOR	t	2022-05-16 17:25:23.381146	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
55	053	AUXILIAR EN ARCHIVO DE RECURSOS HUMANOS	BORRADOR	t	2022-05-16 17:26:14.267714	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
56	054	COORDINADOR (A) DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:27:38.618162	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
57	055	TECNICO INFORMATICO DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:48:57.727487	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
58	056	TECNICO OPERATIVO DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:49:47.014315	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
59	057	TECNICO SUBSIDIO DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:50:24.024253	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
60	058	TECNICO ADMINISTRATIVO DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:51:00.475189	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
61	059	AUXILIAR ADMINISTRATIVO DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:51:31.708054	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
62	060	CHOFER MENSAJERO DEPARTAMENTAL	BORRADOR	t	2022-05-16 17:52:26.31822	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
63	061	MEDICO BONO JUANA AZURDUY	BORRADOR	t	2022-05-16 17:53:12.617288	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
64	062	MEDICO BONO JUANA AZURDUY MSYD	BORRADOR	t	2022-05-21 18:41:43.345614	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
\.


--
-- TOC entry 4355 (class 0 OID 99567)
-- Dependencies: 232
-- Data for Name: categorias; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.categorias (idcategoria, descripcion, estado, estado_registro, fecha_creacion, fecha_modificacion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion) FROM stdin;
1	EJECUTIVO	VIGENTE	t	2022-05-12 13:44:57.203982	2022-05-12 13:45:11.466991	192.168.200.198	192.168.200.198	alejandro.lima1	alejandro.lima1
2	OPERATIVO	VIGENTE	t	2022-05-12 13:45:04.289892	2022-05-12 13:45:18.016037	192.168.200.198	192.168.200.198	alejandro.lima1	alejandro.lima1
\.


--
-- TOC entry 4357 (class 0 OID 99572)
-- Dependencies: 234
-- Data for Name: detalle_escala_salarial; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.detalle_escala_salarial (id_detalle_escala_salarial, cantidad_item, estado, haber_basico, nivel_escala_salarial, idcategoria, id_escala_salarial, idpuesto) FROM stdin;
9	15	VIGENTE	8689.00	18	2	16	18
11	7	VIGENTE	6906.00	20	2	16	14
16	501	VIGENTE	8152.00	1	2	17	67
17	67	VIGENTE	8259.00	1	2	19	68
3	1	VIGENTE	17579.00	6	1	16	1
4	2	VIGENTE	16958.00	7	1	16	22
5	6	VIGENTE	14933.00	9	2	16	24
6	11	VIGENTE	12995.00	12	2	16	13
7	5	VIGENTE	10173.00	16	2	16	19
12	1	VIGENTE	5971.00	21	2	16	10
13	1	VIGENTE	5494.00	22	2	16	47
14	4	VIGENTE	4827.00	23	2	16	31
15	14	VIGENTE	4529.00	24	2	16	53
10	39	VIGENTE	7722.00	19	2	16	21
8	8	VIGENTE	9282.00	17	2	16	20
\.


--
-- TOC entry 4359 (class 0 OID 99576)
-- Dependencies: 236
-- Data for Name: direccion_administrativa; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.direccion_administrativa (idda, codigo, descripcion, estado, estado_registro, fecha_creacion, fecha_fin, fecha_inicio, fecha_modificacion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion, identidad, sigla) FROM stdin;
2	02	PLANIFICACIÓN ESTRATEGICA E INFORMACIÓN	1	t	2022-05-12 13:26:28.653571	\N	2022-05-12	\N	192.168.200.198	\N	alejandro.lima1	\N	1	PL
3	03	OPERACIONES Y SISTEMAS	1	t	2022-05-12 13:26:51.426688	\N	2022-05-12	\N	192.168.200.198	\N	alejandro.lima1	\N	1	OP-SIS
4	04	ADMINISTRATIVO FINANCIERO	1	t	2022-05-12 13:27:12.996514	\N	2022-05-12	\N	192.168.200.198	\N	alejandro.lima1	\N	1	ADM-FIN
1	01	COORDINACION NACIONAL	1	t	2022-05-12 13:25:42.076151	\N	2022-05-12	2022-05-16 09:27:59.658664	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1	1	CN
\.


--
-- TOC entry 4361 (class 0 OID 99581)
-- Dependencies: 238
-- Data for Name: entidad; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.entidad (identidad, codigo, descripcion, estado_registro, fecha_creacion, fecha_modificacion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion, sigla) FROM stdin;
1	0064	PROGRAMA BONO JUANA AZURDUY	t	2022-05-12 13:24:17.475404	2022-05-12 13:46:03.912826	192.168.200.198	192.168.200.198	alejandro.lima1	alejandro.lima1	BJA
\.


--
-- TOC entry 4363 (class 0 OID 99586)
-- Dependencies: 240
-- Data for Name: escala_salarial; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.escala_salarial (id_escala_salarial, denominacion, estado, fecha_fin, fecha_inicio, id_gestion, id_organo_financiador, eventual) FROM stdin;
17	PROGRAMA PROTECCION SOCIAL MADRE NIÑO-NIÑA BONO JUANA AZURDUY	VIGENTE	\N	2022-05-12	1	2	f
19	MINISTERIO DE SALUD Y DEPORTES	VIGENTE	\N	2022-05-12	1	2	f
16	PROGRAMA PROTECCION SOCIAL MADRE NIÑO-NIÑA BONO JUANA AZURDUY	VIGENTE	\N	2022-05-12	1	1	t
\.


--
-- TOC entry 4365 (class 0 OID 99590)
-- Dependencies: 242
-- Data for Name: fuente_financiamiento; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.fuente_financiamiento (id_fuente_financiamiento, codigo, estado, estado_registro, fecha_creacion, fecha_modificacion, fuente_financiamiento, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion) FROM stdin;
1	42	VIGENTE	t	2022-05-12 13:46:38.683536	2022-05-12 13:46:45.623523	TRANSFERECNCIA DE RECURSOS ESPECIFICOS	192.168.200.198	192.168.200.198	alejandro.lima1	alejandro.lima1
2	10	VIGENTE	t	2022-05-12 15:17:24.827912	2022-05-12 15:17:39.394806	TESORO GENERAL DE LA NACION	192.168.201.45	192.168.201.45	alejandro.lima1	alejandro.lima1
\.


--
-- TOC entry 4367 (class 0 OID 99595)
-- Dependencies: 244
-- Data for Name: organigrama; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.organigrama (idorganigrama, descripcion, estado, estado_registro, fecha_creacion, fecha_fin, fecha_inicio, fecha_modificacion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion, version, identidad) FROM stdin;
2	COORDINACION NACIONAL	VIGENTE	t	2022-05-17 14:54:16.533909	2022-12-31	2022-05-12	2022-05-24 18:50:29.391665	192.168.201.214	0:0:0:0:0:0:0:1	alejandro.lima1	alejandro.lima1	0.1	1
\.


--
-- TOC entry 4368 (class 0 OID 99599)
-- Dependencies: 245
-- Data for Name: organigrama_detalle; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.organigrama_detalle (idorganigramadetalle, descripcion, estado, estado_registro, fecha_creacion, fecha_fin, fecha_inicio, fecha_modificacion, host_creacion, host_modificacion, item, permitir_consultoria, usuario_creacion, usuario_modificacion, idcargo, id_detalle_escala_salarial, idorganigrama, iduo) FROM stdin;
9	\N	VIGENTE	t	2022-05-18 11:16:56.952286	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	13	5	2	3
10	\N	VIGENTE	t	2022-05-18 13:22:37.536017	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	14	9	2	3
11	\N	VIGENTE	t	2022-05-18 13:23:10.671752	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	15	7	2	3
12	\N	VIGENTE	t	2022-05-18 13:23:46.977673	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	16	8	2	3
13	\N	VIGENTE	t	2022-05-18 13:24:33.633484	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	17	10	2	3
14	\N	VIGENTE	f	2022-05-18 13:26:38.456491	2022-12-31	2022-05-12	2022-05-18 13:32:16.000332	192.168.201.214	192.168.201.214	N/C	\N	alejandro.lima1	alejandro.lima1	29	5	2	5
15	\N	VIGENTE	t	2022-05-18 17:47:30.922081	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	18	4	2	21
16	\N	VIGENTE	t	2022-05-18 17:50:20.69396	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	19	11	2	21
17	\N	VIGENTE	t	2022-05-18 17:51:16.101226	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	29	5	2	5
18	\N	VIGENTE	t	2022-05-18 17:52:25.917642	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	30	8	2	5
19	\N	VIGENTE	t	2022-05-18 17:57:37.853138	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	30	8	2	5
20	\N	VIGENTE	t	2022-05-18 17:58:12.736763	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	30	8	2	5
21	\N	VIGENTE	t	2022-05-18 17:58:57.290748	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	30	8	2	5
22	\N	VIGENTE	t	2022-05-18 18:00:35.986204	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	31	9	2	5
23	\N	VIGENTE	t	2022-05-18 18:01:21.353729	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	32	9	2	5
24	\N	VIGENTE	t	2022-05-18 18:02:06.863283	\N	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	33	9	2	5
25	\N	VIGENTE	t	2022-05-18 18:03:16.941154	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	20	5	2	4
26	\N	VIGENTE	t	2022-05-18 18:04:15.691799	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	21	7	2	4
27	\N	VIGENTE	t	2022-05-18 18:04:56.987358	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	22	8	2	4
28	\N	VIGENTE	t	2022-05-18 18:05:48.270836	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	23	8	2	4
29	\N	VIGENTE	t	2022-05-18 18:06:29.121946	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	24	9	2	4
30	\N	VIGENTE	t	2022-05-18 18:07:06.478604	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	25	10	2	4
31	\N	VIGENTE	t	2022-05-18 18:08:34.96539	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	26	10	2	4
32	\N	VIGENTE	t	2022-05-18 18:09:04.812099	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	26	10	2	4
33	\N	VIGENTE	t	2022-05-18 18:09:37.577734	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	27	14	2	4
42	\N	VIGENTE	t	2022-05-18 18:21:14.306976	\N	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	41	10	2	8
34	\N	VIGENTE	t	2022-05-18 18:10:57.241901	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	28	10	2	4
35	\N	VIGENTE	t	2022-05-18 18:16:01.178016	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	34	4	2	22
36	\N	VIGENTE	t	2022-05-18 18:16:41.02932	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	35	11	2	22
37	\N	VIGENTE	t	2022-05-18 18:18:02.154302	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	36	5	2	8
38	\N	VIGENTE	t	2022-05-18 18:18:33.461363	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	37	7	2	8
39	\N	VIGENTE	t	2022-05-18 18:19:18.616836	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	38	11	2	8
40	\N	VIGENTE	t	2022-05-18 18:20:06.595421	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	39	10	2	8
41	\N	VIGENTE	t	2022-05-18 18:20:35.537209	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	40	10	2	8
43	\N	VIGENTE	t	2022-05-18 18:21:51.426441	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	42	10	2	8
44	\N	VIGENTE	t	2022-05-18 18:22:46.813002	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	43	13	2	8
45	\N	VIGENTE	t	2022-05-18 18:23:55.11405	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	44	15	2	8
46	\N	VIGENTE	t	2022-05-18 18:24:48.185179	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	45	5	2	7
47	\N	VIGENTE	t	2022-05-18 18:25:21.009758	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	46	7	2	7
48	\N	VIGENTE	t	2022-05-18 18:29:05.732346	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	47	9	2	7
49	\N	VIGENTE	t	2022-05-18 18:31:29.922527	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	48	11	2	7
50	\N	VIGENTE	t	2022-05-18 18:32:32.171848	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	49	15	2	7
51	\N	VIGENTE	t	2022-05-18 18:33:08.927648	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	50	5	2	6
52	\N	VIGENTE	t	2022-05-18 18:33:46.339184	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	51	7	2	6
53	\N	VIGENTE	t	2022-05-18 18:34:20.90584	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	52	9	2	6
54	\N	VIGENTE	t	2022-05-18 18:35:10.143852	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	53	10	2	6
55	\N	VIGENTE	t	2022-05-18 18:36:15.063852	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	54	10	2	6
56	\N	VIGENTE	t	2022-05-18 18:36:52.427649	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	55	15	2	6
57	\N	VIGENTE	t	2022-05-18 18:38:22.071506	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	12
58	\N	VIGENTE	t	2022-05-18 18:38:56.531777	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	12
59	\N	VIGENTE	t	2022-05-18 18:39:34.312356	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	12
60	\N	VIGENTE	t	2022-05-18 18:40:05.781311	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	12
61	\N	VIGENTE	t	2022-05-18 18:40:47.54691	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	12
62	\N	VIGENTE	t	2022-05-18 18:41:23.489566	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	61	14	2	12
63	\N	VIGENTE	t	2022-05-18 18:42:07.847333	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	12
64	\N	VIGENTE	t	2022-05-18 18:43:44.890936	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66004	\N	alejandro.lima1	\N	63	16	2	12
65	\N	VIGENTE	t	2022-05-18 18:44:31.855067	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66350	\N	alejandro.lima1	\N	63	16	2	12
66	\N	VIGENTE	t	2022-05-18 18:45:01.918303	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66012	\N	alejandro.lima1	\N	63	16	2	12
67	\N	VIGENTE	t	2022-05-18 18:45:33.333544	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66042	\N	alejandro.lima1	\N	63	16	2	12
68	\N	VIGENTE	t	2022-05-18 18:45:57.062847	2022-12-31	2022-05-12	2022-05-18 18:46:31.397273	192.168.201.214	192.168.201.214	66037	\N	alejandro.lima1	alejandro.lima1	63	16	2	12
69	\N	VIGENTE	t	2022-05-18 18:46:59.540071	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66044	\N	alejandro.lima1	\N	63	16	2	12
70	\N	VIGENTE	t	2022-05-18 18:47:26.322967	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66030	\N	alejandro.lima1	\N	63	16	2	12
71	\N	VIGENTE	t	2022-05-18 18:47:58.40233	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66291	\N	alejandro.lima1	\N	63	16	2	12
72	\N	VIGENTE	t	2022-05-18 18:48:28.427643	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66425	\N	alejandro.lima1	\N	63	16	2	12
73	\N	VIGENTE	t	2022-05-18 18:48:56.798795	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66001	\N	alejandro.lima1	\N	63	16	2	12
74	\N	VIGENTE	t	2022-05-18 18:49:29.663937	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66356	\N	alejandro.lima1	\N	63	16	2	12
75	\N	VIGENTE	t	2022-05-18 18:50:15.161399	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66432	\N	alejandro.lima1	\N	63	16	2	12
76	\N	VIGENTE	t	2022-05-18 18:50:41.700502	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66144	\N	alejandro.lima1	\N	63	16	2	12
77	\N	VIGENTE	t	2022-05-18 18:51:13.574113	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66023	\N	alejandro.lima1	\N	63	16	2	12
78	\N	VIGENTE	t	2022-05-18 18:53:58.18376	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66299	\N	alejandro.lima1	\N	63	16	2	12
79	\N	VIGENTE	t	2022-05-18 18:54:43.216581	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66360	\N	alejandro.lima1	\N	63	16	2	12
80	\N	VIGENTE	t	2022-05-18 18:55:18.943365	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66288	\N	alejandro.lima1	\N	63	16	2	12
81	\N	VIGENTE	t	2022-05-18 18:55:51.240452	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66339	\N	alejandro.lima1	\N	63	16	2	12
82	\N	VIGENTE	t	2022-05-18 18:56:26.11921	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66006	\N	alejandro.lima1	\N	63	16	2	12
83	\N	VIGENTE	t	2022-05-18 18:56:55.720156	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66099	\N	alejandro.lima1	\N	63	16	2	12
84	\N	VIGENTE	t	2022-05-18 18:58:51.757577	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66163	\N	alejandro.lima1	\N	63	16	2	12
85	\N	VIGENTE	t	2022-05-18 18:59:18.0088	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66036	\N	alejandro.lima1	\N	63	16	2	12
86	\N	VIGENTE	t	2022-05-18 19:00:26.768462	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66423	\N	alejandro.lima1	\N	63	16	2	12
87	\N	VIGENTE	t	2022-05-18 19:00:56.702979	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66026	\N	alejandro.lima1	\N	63	16	2	12
88	\N	VIGENTE	t	2022-05-18 19:01:23.478878	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66393	\N	alejandro.lima1	\N	63	16	2	12
89	\N	VIGENTE	t	2022-05-18 19:02:06.663139	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66501	\N	alejandro.lima1	\N	63	16	2	12
90	\N	VIGENTE	t	2022-05-18 19:02:39.369493	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66492	\N	alejandro.lima1	\N	63	16	2	12
91	\N	VIGENTE	t	2022-05-18 19:04:33.965046	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66437	\N	alejandro.lima1	\N	63	16	2	12
92	\N	VIGENTE	t	2022-05-18 19:04:59.525439	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66354	\N	alejandro.lima1	\N	63	16	2	12
93	\N	VIGENTE	t	2022-05-18 19:05:31.167295	\N	2022-05-12	\N	192.168.201.214	\N	66174	\N	alejandro.lima1	\N	63	16	2	12
94	\N	VIGENTE	t	2022-05-18 19:06:10.615472	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66005	\N	alejandro.lima1	\N	63	16	2	12
95	\N	VIGENTE	t	2022-05-18 19:06:34.636372	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66392	\N	alejandro.lima1	\N	63	16	2	12
96	\N	VIGENTE	t	2022-05-18 19:07:08.004783	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66034	\N	alejandro.lima1	\N	63	16	2	12
97	\N	VIGENTE	t	2022-05-18 19:07:34.946739	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66282	\N	alejandro.lima1	\N	63	16	2	12
98	\N	VIGENTE	t	2022-05-18 19:08:02.493714	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66134	\N	alejandro.lima1	\N	63	16	2	12
99	\N	VIGENTE	t	2022-05-18 19:08:36.992188	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66338	\N	alejandro.lima1	\N	63	16	2	12
100	\N	VIGENTE	t	2022-05-18 19:09:08.454047	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66289	\N	alejandro.lima1	\N	63	16	2	12
101	\N	VIGENTE	t	2022-05-18 19:09:35.535153	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66002	\N	alejandro.lima1	\N	63	16	2	12
102	\N	VIGENTE	t	2022-05-18 19:10:10.884033	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66003	\N	alejandro.lima1	\N	63	16	2	12
103	\N	VIGENTE	t	2022-05-18 19:10:46.005763	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66436	\N	alejandro.lima1	\N	63	16	2	12
104	\N	VIGENTE	t	2022-05-18 19:11:19.703975	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66043	\N	alejandro.lima1	\N	63	16	2	12
105	\N	VIGENTE	t	2022-05-18 19:12:21.127181	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66292	\N	alejandro.lima1	\N	63	16	2	12
106	\N	VIGENTE	t	2022-05-18 19:12:47.363391	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66297	\N	alejandro.lima1	\N	63	16	2	12
107	\N	VIGENTE	t	2022-05-18 19:13:15.240751	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66029	\N	alejandro.lima1	\N	63	16	2	12
108	\N	VIGENTE	t	2022-05-18 19:13:49.028085	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66396	\N	alejandro.lima1	\N	63	16	2	12
109	\N	VIGENTE	t	2022-05-18 19:14:21.485201	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66426	\N	alejandro.lima1	\N	63	16	2	12
110	\N	VIGENTE	t	2022-05-18 19:14:47.019514	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66387	\N	alejandro.lima1	\N	63	16	2	12
111	\N	VIGENTE	t	2022-05-18 19:15:15.838468	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66125	\N	alejandro.lima1	\N	63	16	2	12
112	\N	VIGENTE	t	2022-05-18 19:15:49.963286	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66008	\N	alejandro.lima1	\N	63	16	2	12
113	\N	VIGENTE	t	2022-05-18 19:16:19.521472	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66013	\N	alejandro.lima1	\N	63	16	2	12
114	\N	VIGENTE	t	2022-05-18 19:16:50.154089	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66015	\N	alejandro.lima1	\N	63	16	2	12
115	\N	VIGENTE	t	2022-05-18 19:17:17.991099	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66019	\N	alejandro.lima1	\N	63	16	2	12
116	\N	VIGENTE	t	2022-05-18 19:17:48.613655	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66028	\N	alejandro.lima1	\N	63	16	2	12
117	\N	VIGENTE	t	2022-05-18 19:18:19.29564	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66430	\N	alejandro.lima1	\N	63	16	2	12
118	\N	VIGENTE	t	2022-05-18 19:18:44.19074	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66293	\N	alejandro.lima1	\N	63	16	2	12
119	\N	VIGENTE	t	2022-05-18 19:19:39.550703	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66033	\N	alejandro.lima1	\N	63	16	2	12
120	\N	VIGENTE	t	2022-05-18 19:20:07.403634	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66032	\N	alejandro.lima1	\N	63	16	2	12
121	\N	VIGENTE	t	2022-05-18 19:20:36.972322	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66308	\N	alejandro.lima1	\N	63	16	2	12
122	\N	VIGENTE	t	2022-05-18 19:21:09.889519	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66300	\N	alejandro.lima1	\N	63	16	2	12
123	\N	VIGENTE	t	2022-05-18 19:21:44.488459	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66294	\N	alejandro.lima1	\N	63	16	2	12
124	\N	VIGENTE	t	2022-05-18 19:22:11.686583	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66443	\N	alejandro.lima1	\N	63	16	2	12
125	\N	VIGENTE	t	2022-05-18 19:22:45.021853	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66255	\N	alejandro.lima1	\N	63	16	2	12
126	\N	VIGENTE	t	2022-05-18 19:23:03.060855	2022-12-31	2022-05-12	2022-05-18 19:23:46.153686	192.168.201.214	192.168.201.214	66177	\N	alejandro.lima1	alejandro.lima1	63	16	2	12
127	\N	VIGENTE	t	2022-05-18 19:24:15.269127	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66388	\N	alejandro.lima1	\N	63	16	2	12
128	\N	VIGENTE	t	2022-05-18 19:24:46.093088	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66018	\N	alejandro.lima1	\N	63	16	2	12
129	\N	VIGENTE	t	2022-05-18 19:25:15.915749	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66428	\N	alejandro.lima1	\N	63	16	2	12
130	\N	VIGENTE	t	2022-05-18 19:25:43.983987	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66007	\N	alejandro.lima1	\N	63	16	2	12
131	\N	VIGENTE	t	2022-05-18 19:26:10.281241	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66039	\N	alejandro.lima1	\N	63	16	2	12
132	\N	VIGENTE	t	2022-05-18 19:26:38.942265	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66041	\N	alejandro.lima1	\N	63	16	2	12
133	\N	VIGENTE	t	2022-05-18 19:27:16.622196	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66438	\N	alejandro.lima1	\N	63	16	2	12
134	\N	VIGENTE	t	2022-05-18 19:27:40.902353	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66306	\N	alejandro.lima1	\N	63	16	2	12
135	\N	VIGENTE	t	2022-05-18 19:28:13.516685	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66220	\N	alejandro.lima1	\N	63	16	2	12
136	\N	VIGENTE	t	2022-05-18 19:28:39.56608	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66444	\N	alejandro.lima1	\N	63	16	2	12
137	\N	VIGENTE	t	2022-05-18 19:29:09.668208	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66357	\N	alejandro.lima1	\N	63	16	2	12
138	\N	VIGENTE	t	2022-05-18 19:29:40.053044	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66307	\N	alejandro.lima1	\N	63	16	2	12
139	\N	VIGENTE	t	2022-05-18 19:30:12.794036	\N	2022-05-12	\N	192.168.201.214	\N	66022	\N	alejandro.lima1	\N	63	16	2	12
140	\N	VIGENTE	t	2022-05-18 19:30:53.904758	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66434	\N	alejandro.lima1	\N	63	16	2	12
141	\N	VIGENTE	t	2022-05-18 19:31:22.143297	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66376	\N	alejandro.lima1	\N	63	16	2	12
142	\N	VIGENTE	t	2022-05-18 19:32:02.5574	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66312	\N	alejandro.lima1	\N	63	16	2	12
143	\N	VIGENTE	t	2022-05-18 19:32:29.514173	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66296	\N	alejandro.lima1	\N	63	16	2	12
144	\N	VIGENTE	t	2022-05-18 19:32:53.610412	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66031	\N	alejandro.lima1	\N	63	16	2	12
145	\N	VIGENTE	t	2022-05-18 19:33:16.674764	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66016	\N	alejandro.lima1	\N	63	16	2	12
146	\N	VIGENTE	t	2022-05-18 19:33:49.336761	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66024	\N	alejandro.lima1	\N	63	16	2	12
147	\N	VIGENTE	t	2022-05-18 19:34:15.87246	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66009	\N	alejandro.lima1	\N	63	16	2	12
148	\N	VIGENTE	t	2022-05-18 19:34:44.438253	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66435	\N	alejandro.lima1	\N	63	16	2	12
149	\N	VIGENTE	t	2022-05-18 19:35:09.048502	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66038	\N	alejandro.lima1	\N	63	16	2	12
150	\N	VIGENTE	t	2022-05-18 19:35:36.310993	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66080	\N	alejandro.lima1	\N	63	16	2	12
151	\N	VIGENTE	t	2022-05-18 19:36:04.967516	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66302	\N	alejandro.lima1	\N	63	16	2	12
152	\N	VIGENTE	t	2022-05-18 19:36:37.421342	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66439	\N	alejandro.lima1	\N	63	16	2	12
153	\N	VIGENTE	t	2022-05-18 19:37:05.725284	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66301	\N	alejandro.lima1	\N	63	16	2	12
154	\N	VIGENTE	t	2022-05-18 19:37:32.443802	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66051	\N	alejandro.lima1	\N	63	16	2	12
155	\N	VIGENTE	t	2022-05-18 19:38:13.79605	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66440	\N	alejandro.lima1	\N	63	16	2	12
156	\N	VIGENTE	t	2022-05-18 19:38:46.75499	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66368	\N	alejandro.lima1	\N	63	16	2	12
157	\N	VIGENTE	t	2022-05-18 19:39:11.425923	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66384	\N	alejandro.lima1	\N	63	16	2	12
158	\N	VIGENTE	t	2022-05-18 19:39:42.466416	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66025	\N	alejandro.lima1	\N	63	16	2	12
159	\N	VIGENTE	t	2022-05-18 19:40:15.839208	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66224	\N	alejandro.lima1	\N	63	16	2	12
160	\N	VIGENTE	t	2022-05-18 19:40:44.302161	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66021	\N	alejandro.lima1	\N	63	16	2	12
161	\N	VIGENTE	t	2022-05-18 19:41:10.671013	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66213	\N	alejandro.lima1	\N	63	16	2	12
162	\N	VIGENTE	t	2022-05-18 19:41:38.427133	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66313	\N	alejandro.lima1	\N	63	16	2	12
163	\N	VIGENTE	t	2022-05-18 19:42:07.653685	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66468	\N	alejandro.lima1	\N	63	16	2	12
164	\N	VIGENTE	t	2022-05-18 19:42:34.229893	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66027	\N	alejandro.lima1	\N	63	16	2	12
165	\N	VIGENTE	t	2022-05-18 19:43:06.646487	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66429	\N	alejandro.lima1	\N	63	16	2	12
166	\N	VIGENTE	t	2022-05-18 19:43:38.554495	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66287	\N	alejandro.lima1	\N	63	16	2	12
167	\N	VIGENTE	t	2022-05-18 19:44:56.758769	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66048	\N	alejandro.lima1	\N	63	16	2	12
168	\N	VIGENTE	t	2022-05-18 19:45:30.71011	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66298	\N	alejandro.lima1	\N	63	16	2	12
169	\N	VIGENTE	t	2022-05-18 19:46:03.789972	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66441	\N	alejandro.lima1	\N	63	16	2	12
170	\N	VIGENTE	t	2022-05-18 19:46:32.292054	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66442	\N	alejandro.lima1	\N	63	16	2	12
171	\N	VIGENTE	t	2022-05-18 19:48:11.621734	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	13
173	\N	VIGENTE	t	2022-05-18 20:11:00.021854	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	14
172	\N	VIGENTE	f	2022-05-18 19:48:58.79185	2022-12-31	2022-05-12	2022-05-19 08:34:45.089998	192.168.201.214	192.168.201.214	N/C	\N	alejandro.lima1	alejandro.lima1	56	6	2	13
174	\N	VIGENTE	t	2022-05-19 13:17:54.111189	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	13
175	\N	VIGENTE	t	2022-05-19 13:18:31.933908	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	13
176	\N	VIGENTE	t	2022-05-19 13:19:06.198947	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	13
177	\N	VIGENTE	t	2022-05-19 13:19:41.097629	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	13
178	\N	VIGENTE	t	2022-05-19 13:20:22.055583	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	61	14	2	13
179	\N	VIGENTE	t	2022-05-19 13:21:10.340788	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	13
180	\N	VIGENTE	t	2022-05-19 13:22:33.234842	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66011	\N	alejandro.lima1	\N	63	16	2	13
181	\N	VIGENTE	t	2022-05-19 13:23:14.572125	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66143	\N	alejandro.lima1	\N	63	16	2	13
182	\N	VIGENTE	t	2022-05-19 13:23:52.712562	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66316	\N	alejandro.lima1	\N	63	16	2	13
183	\N	VIGENTE	t	2022-05-19 13:24:32.415685	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66097	\N	alejandro.lima1	\N	63	16	2	13
184	\N	VIGENTE	t	2022-05-19 13:24:59.842061	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66327	\N	alejandro.lima1	\N	63	16	2	13
185	\N	VIGENTE	t	2022-05-19 13:25:37.132933	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66158	\N	alejandro.lima1	\N	63	16	2	13
186	\N	VIGENTE	t	2022-05-19 13:26:08.616699	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66309	\N	alejandro.lima1	\N	63	16	2	13
187	\N	VIGENTE	t	2022-05-19 13:26:42.18181	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66359	\N	alejandro.lima1	\N	63	16	2	13
188	\N	VIGENTE	t	2022-05-19 14:00:30.261441	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66355	\N	alejandro.lima1	\N	63	16	2	13
189	\N	VIGENTE	t	2022-05-19 14:01:00.894378	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66310	\N	alejandro.lima1	\N	63	16	2	13
190	\N	VIGENTE	t	2022-05-20 18:16:46.736619	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66148	\N	alejandro.lima1	\N	63	16	2	13
191	\N	VIGENTE	t	2022-05-20 18:17:23.408456	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66383	\N	alejandro.lima1	\N	63	16	2	13
192	\N	VIGENTE	t	2022-05-20 18:18:17.337886	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66285	\N	alejandro.lima1	\N	63	16	2	13
193	\N	VIGENTE	t	2022-05-20 18:18:52.536272	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66331	\N	alejandro.lima1	\N	63	16	2	13
194	\N	VIGENTE	t	2022-05-20 18:20:26.110728	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66136	\N	alejandro.lima1	\N	63	16	2	13
195	\N	VIGENTE	t	2022-05-20 18:20:55.774345	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66142	\N	alejandro.lima1	\N	63	16	2	13
196	\N	VIGENTE	t	2022-05-20 18:21:29.558981	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66341	\N	alejandro.lima1	\N	63	16	2	13
197	\N	VIGENTE	t	2022-05-20 18:22:08.394891	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66328	\N	alejandro.lima1	\N	63	16	2	13
198	\N	VIGENTE	t	2022-05-20 18:22:41.144932	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66121	\N	alejandro.lima1	\N	63	16	2	13
199	\N	VIGENTE	t	2022-05-20 18:23:16.238524	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66347	\N	alejandro.lima1	\N	63	16	2	13
200	\N	VIGENTE	t	2022-05-20 18:23:46.357987	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66333	\N	alejandro.lima1	\N	63	16	2	13
201	\N	VIGENTE	t	2022-05-20 18:24:28.75777	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66326	\N	alejandro.lima1	\N	63	16	2	13
202	\N	VIGENTE	t	2022-05-20 18:25:01.28057	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66319	\N	alejandro.lima1	\N	63	16	2	13
203	\N	VIGENTE	t	2022-05-20 18:26:00.343086	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66137	\N	alejandro.lima1	\N	63	16	2	13
204	\N	VIGENTE	t	2022-05-20 18:26:47.014306	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66324	\N	alejandro.lima1	\N	63	16	2	13
205	\N	VIGENTE	t	2022-05-20 18:27:13.619934	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66095	\N	alejandro.lima1	\N	63	16	2	13
206	\N	VIGENTE	t	2022-05-20 18:27:42.74791	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66234	\N	alejandro.lima1	\N	63	16	2	13
207	\N	VIGENTE	t	2022-05-20 18:28:10.527783	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66133	\N	alejandro.lima1	\N	63	16	2	13
208	\N	VIGENTE	t	2022-05-20 18:28:44.852026	\N	2022-05-12	\N	192.168.201.214	\N	66330	\N	alejandro.lima1	\N	63	16	2	13
209	\N	VIGENTE	t	2022-05-20 18:29:14.73532	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66343	\N	alejandro.lima1	\N	63	16	2	13
210	\N	VIGENTE	t	2022-05-20 18:29:51.741185	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66155	\N	alejandro.lima1	\N	63	16	2	13
211	\N	VIGENTE	t	2022-05-20 18:30:50.246373	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66365	\N	alejandro.lima1	\N	63	16	2	13
212	\N	VIGENTE	t	2022-05-20 18:31:34.582056	\N	2022-05-12	\N	192.168.201.214	\N	66318	\N	alejandro.lima1	\N	63	16	2	13
213	\N	VIGENTE	t	2022-05-20 18:32:01.149189	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66141	\N	alejandro.lima1	\N	63	16	2	13
214	\N	VIGENTE	t	2022-05-20 18:32:31.646904	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66138	\N	alejandro.lima1	\N	63	16	2	13
215	\N	VIGENTE	t	2022-05-20 18:33:03.063143	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66448	\N	alejandro.lima1	\N	63	16	2	13
216	\N	VIGENTE	t	2022-05-20 18:33:34.666755	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66373	\N	alejandro.lima1	\N	63	16	2	13
217	\N	VIGENTE	t	2022-05-20 18:34:06.687429	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66352	\N	alejandro.lima1	\N	63	16	2	13
218	\N	VIGENTE	t	2022-05-20 18:34:39.606874	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66317	\N	alejandro.lima1	\N	63	16	2	13
219	\N	VIGENTE	t	2022-05-20 18:35:17.200114	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66460	\N	alejandro.lima1	\N	63	16	2	13
220	\N	VIGENTE	t	2022-05-20 18:35:58.944576	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66382	\N	alejandro.lima1	\N	63	16	2	13
221	\N	VIGENTE	t	2022-05-20 18:36:28.287511	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66375	\N	alejandro.lima1	\N	63	16	2	13
222	\N	VIGENTE	t	2022-05-20 18:37:02.770593	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66362	\N	alejandro.lima1	\N	63	16	2	13
223	\N	VIGENTE	t	2022-05-20 18:38:38.487212	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66446	\N	alejandro.lima1	\N	63	16	2	13
224	\N	VIGENTE	t	2022-05-20 18:39:14.421022	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66366	\N	alejandro.lima1	\N	63	16	2	13
225	\N	VIGENTE	t	2022-05-20 18:39:53.90821	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66358	\N	alejandro.lima1	\N	63	16	2	13
226	\N	VIGENTE	t	2022-05-20 18:40:20.625184	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66085	\N	alejandro.lima1	\N	63	16	2	13
227	\N	VIGENTE	t	2022-05-20 18:40:51.769144	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66334	\N	alejandro.lima1	\N	63	16	2	13
228	\N	VIGENTE	t	2022-05-20 18:41:21.047518	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66145	\N	alejandro.lima1	\N	63	16	2	13
229	\N	VIGENTE	t	2022-05-20 18:41:48.922046	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66348	\N	alejandro.lima1	\N	63	16	2	13
230	\N	VIGENTE	t	2022-05-20 18:42:20.175078	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66140	\N	alejandro.lima1	\N	63	16	2	13
231	\N	VIGENTE	t	2022-05-20 18:44:27.03578	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66372	\N	alejandro.lima1	\N	63	16	2	13
232	\N	VIGENTE	t	2022-05-20 18:44:54.054776	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66344	\N	alejandro.lima1	\N	63	16	2	13
233	\N	VIGENTE	t	2022-05-20 18:45:24.837589	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66261	\N	alejandro.lima1	\N	63	16	2	13
234	\N	VIGENTE	t	2022-05-20 18:45:50.840869	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66152	\N	alejandro.lima1	\N	63	16	2	13
235	\N	VIGENTE	t	2022-05-20 18:46:21.896559	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66363	\N	alejandro.lima1	\N	63	16	2	13
236	\N	VIGENTE	t	2022-05-20 18:46:51.821475	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66329	\N	alejandro.lima1	\N	63	16	2	13
237	\N	VIGENTE	t	2022-05-20 18:47:26.135743	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66067	\N	alejandro.lima1	\N	63	16	2	13
238	\N	VIGENTE	t	2022-05-20 18:47:54.671305	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66389	\N	alejandro.lima1	\N	63	16	2	13
239	\N	VIGENTE	t	2022-05-20 18:48:23.684618	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66378	\N	alejandro.lima1	\N	63	16	2	13
240	\N	VIGENTE	t	2022-05-20 18:48:52.321816	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66150	\N	alejandro.lima1	\N	63	16	2	13
241	\N	VIGENTE	t	2022-05-20 18:49:24.03554	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66135	\N	alejandro.lima1	\N	63	\N	2	13
242	\N	VIGENTE	t	2022-05-20 18:49:48.089351	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66157	\N	alejandro.lima1	\N	63	16	2	13
243	\N	VIGENTE	t	2022-05-20 18:50:19.706898	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66160	\N	alejandro.lima1	\N	63	16	2	13
244	\N	VIGENTE	t	2022-05-20 18:50:54.240503	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66159	\N	alejandro.lima1	\N	63	16	2	13
245	\N	VIGENTE	t	2022-05-20 18:51:22.038775	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66445	\N	alejandro.lima1	\N	63	16	2	13
246	\N	VIGENTE	t	2022-05-20 18:51:48.600012	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66151	\N	alejandro.lima1	\N	63	16	2	13
247	\N	VIGENTE	t	2022-05-20 18:54:51.106431	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66323	\N	alejandro.lima1	\N	63	16	2	13
248	\N	VIGENTE	t	2022-05-20 18:55:22.832128	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66470	\N	alejandro.lima1	\N	63	16	2	13
249	\N	VIGENTE	t	2022-05-20 18:55:45.914847	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66335	\N	alejandro.lima1	\N	63	16	2	13
250	\N	VIGENTE	t	2022-05-20 18:56:16.145593	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66353	\N	alejandro.lima1	\N	63	16	2	13
251	\N	VIGENTE	t	2022-05-20 18:56:42.977892	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66147	\N	alejandro.lima1	\N	63	16	2	13
252	\N	VIGENTE	t	2022-05-20 19:05:21.592621	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66056	\N	alejandro.lima1	\N	63	16	2	13
253	\N	VIGENTE	t	2022-05-20 19:05:52.976781	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66098	\N	alejandro.lima1	\N	63	16	2	13
254	\N	VIGENTE	t	2022-05-20 19:06:17.023679	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66400	\N	alejandro.lima1	\N	63	16	2	13
255	\N	VIGENTE	t	2022-05-20 19:06:51.539293	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66076	\N	alejandro.lima1	\N	63	16	2	13
256	\N	VIGENTE	t	2022-05-20 19:07:16.790621	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66149	\N	alejandro.lima1	\N	63	16	2	13
257	\N	VIGENTE	t	2022-05-20 19:07:48.12863	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66342	\N	alejandro.lima1	\N	63	16	2	13
258	\N	VIGENTE	t	2022-05-20 19:08:14.511301	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66129	\N	alejandro.lima1	\N	63	16	2	13
259	\N	VIGENTE	t	2022-05-20 19:08:57.094305	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66411	\N	alejandro.lima1	\N	63	16	2	13
260	\N	VIGENTE	t	2022-05-20 19:09:24.993641	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66417	\N	alejandro.lima1	\N	63	16	2	13
261	\N	VIGENTE	t	2022-05-20 19:09:53.594864	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66315	\N	alejandro.lima1	\N	63	16	2	13
262	\N	VIGENTE	t	2022-05-20 19:10:19.456309	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66345	\N	alejandro.lima1	\N	63	16	2	13
263	\N	VIGENTE	t	2022-05-20 19:10:46.981279	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66471	\N	alejandro.lima1	\N	63	16	2	13
264	\N	VIGENTE	t	2022-05-20 19:11:24.003943	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66321	\N	alejandro.lima1	\N	63	16	2	13
265	\N	VIGENTE	t	2022-05-20 19:11:49.752001	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66325	\N	alejandro.lima1	\N	63	16	2	13
266	\N	VIGENTE	t	2022-05-20 19:12:14.052055	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66228	\N	alejandro.lima1	\N	63	16	2	13
267	\N	VIGENTE	t	2022-05-20 19:12:48.204779	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66371	\N	alejandro.lima1	\N	63	16	2	13
268	\N	VIGENTE	t	2022-05-20 19:13:13.920193	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66017	\N	alejandro.lima1	\N	63	16	2	13
269	\N	VIGENTE	t	2022-05-20 19:13:44.845094	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66153	\N	alejandro.lima1	\N	63	16	2	13
270	\N	VIGENTE	t	2022-05-20 19:14:11.624437	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66131	\N	alejandro.lima1	\N	63	16	2	13
271	\N	VIGENTE	t	2022-05-20 19:14:36.210814	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66139	\N	alejandro.lima1	\N	63	16	2	13
272	\N	VIGENTE	t	2022-05-20 19:15:03.808773	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66367	\N	alejandro.lima1	\N	63	16	2	13
273	\N	VIGENTE	t	2022-05-20 19:15:29.371562	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66367	\N	alejandro.lima1	\N	63	16	2	13
274	\N	VIGENTE	t	2022-05-20 19:15:53.426352	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66130	\N	alejandro.lima1	\N	63	16	2	13
275	\N	VIGENTE	t	2022-05-20 19:16:16.081283	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66146	\N	alejandro.lima1	\N	63	16	2	13
276	\N	VIGENTE	t	2022-05-20 19:16:44.574464	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66351	\N	alejandro.lima1	\N	63	16	2	13
277	\N	VIGENTE	t	2022-05-20 19:17:10.841237	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66346	\N	alejandro.lima1	\N	63	16	2	13
278	\N	VIGENTE	t	2022-05-20 19:17:43.741959	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66332	\N	alejandro.lima1	\N	63	16	2	13
279	\N	VIGENTE	t	2022-05-20 19:18:09.793408	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66117	\N	alejandro.lima1	\N	63	16	2	13
280	\N	VIGENTE	t	2022-05-20 19:18:35.104171	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66320	\N	alejandro.lima1	\N	63	16	2	13
281	\N	VIGENTE	t	2022-05-20 19:19:02.947627	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66314	\N	alejandro.lima1	\N	63	16	2	13
282	\N	VIGENTE	t	2022-05-21 11:46:50.510774	2022-12-31	2022-05-12	\N	186.121.241.71	\N	N/C	\N	alejandro.lima1	\N	57	10	2	14
283	\N	VIGENTE	t	2022-05-21 11:47:24.967321	2022-12-31	2022-05-12	\N	186.121.241.71	\N	N/C	\N	alejandro.lima1	\N	58	9	2	14
284	\N	VIGENTE	t	2022-05-21 11:47:57.176301	2022-12-31	2022-05-12	\N	186.121.241.71	\N	N/C	\N	alejandro.lima1	\N	59	10	2	14
285	\N	VIGENTE	t	2022-05-21 11:48:36.297265	2022-12-31	2022-05-12	\N	186.121.241.71	\N	N/C	\N	alejandro.lima1	\N	60	10	2	14
286	\N	VIGENTE	t	2022-05-21 11:49:08.785557	2022-12-31	2022-05-12	\N	186.121.241.71	\N	N/C	\N	alejandro.lima1	\N	61	14	2	14
287	\N	VIGENTE	t	2022-05-21 11:52:32.310835	2022-12-31	2022-05-12	\N	186.121.241.71	\N	N/C	\N	alejandro.lima1	\N	62	15	2	14
288	\N	VIGENTE	t	2022-05-21 11:54:00.075789	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66256	\N	alejandro.lima1	\N	63	16	2	14
289	\N	VIGENTE	t	2022-05-21 11:54:38.870213	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66089	\N	alejandro.lima1	\N	63	16	2	14
290	\N	VIGENTE	t	2022-05-21 11:55:05.077159	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66049	\N	alejandro.lima1	\N	63	16	2	14
291	\N	VIGENTE	t	2022-05-21 11:55:37.288356	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66057	\N	alejandro.lima1	\N	63	16	2	14
292	\N	VIGENTE	t	2022-05-21 11:57:17.940978	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66047	\N	alejandro.lima1	\N	63	16	2	14
293	\N	VIGENTE	t	2022-05-21 11:57:51.074739	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66239	\N	alejandro.lima1	\N	63	16	2	14
294	\N	VIGENTE	t	2022-05-21 11:58:16.493774	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66247	\N	alejandro.lima1	\N	63	16	2	14
295	\N	VIGENTE	t	2022-05-21 11:58:46.555912	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66244	\N	alejandro.lima1	\N	63	16	2	14
296	\N	VIGENTE	t	2022-05-21 11:59:18.711667	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66222	\N	alejandro.lima1	\N	63	16	2	14
297	\N	VIGENTE	t	2022-05-21 11:59:56.303114	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66248	\N	alejandro.lima1	\N	63	16	2	14
298	\N	VIGENTE	t	2022-05-21 12:00:22.74208	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66270	\N	alejandro.lima1	\N	63	16	2	14
299	\N	VIGENTE	t	2022-05-21 12:00:53.59256	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66064	\N	alejandro.lima1	\N	63	16	2	14
300	\N	VIGENTE	t	2022-05-21 12:01:29.507744	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66263	\N	alejandro.lima1	\N	63	16	2	14
301	\N	VIGENTE	t	2022-05-21 12:01:57.655951	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66045	\N	alejandro.lima1	\N	63	16	2	14
302	\N	VIGENTE	t	2022-05-21 12:02:22.654533	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66262	\N	alejandro.lima1	\N	63	16	2	14
303	\N	VIGENTE	t	2022-05-21 12:02:48.150274	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66280	\N	alejandro.lima1	\N	63	16	2	14
304	\N	VIGENTE	t	2022-05-21 12:03:12.727912	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66237	\N	alejandro.lima1	\N	63	16	2	14
305	\N	VIGENTE	t	2022-05-21 12:03:40.90304	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66364	\N	alejandro.lima1	\N	63	16	2	14
306	\N	VIGENTE	t	2022-05-21 12:04:09.294326	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66254	\N	alejandro.lima1	\N	63	16	2	14
307	\N	VIGENTE	t	2022-05-21 12:04:36.838006	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66060	\N	alejandro.lima1	\N	63	16	2	14
308	\N	VIGENTE	t	2022-05-21 12:05:01.806671	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66058	\N	alejandro.lima1	\N	63	16	2	14
309	\N	VIGENTE	t	2022-05-21 12:05:31.273216	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66374	\N	alejandro.lima1	\N	63	16	2	14
310	\N	VIGENTE	t	2022-05-21 12:06:01.591519	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66268	\N	alejandro.lima1	\N	63	16	2	14
311	\N	VIGENTE	t	2022-05-21 12:06:29.019774	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66242	\N	alejandro.lima1	\N	63	16	2	14
312	\N	VIGENTE	t	2022-05-21 12:07:04.374069	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66066	\N	alejandro.lima1	\N	63	16	2	14
313	\N	VIGENTE	t	2022-05-21 12:07:32.856485	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66059	\N	alejandro.lima1	\N	63	16	2	14
314	\N	VIGENTE	t	2022-05-21 12:07:58.657137	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66340	\N	alejandro.lima1	\N	63	16	2	14
315	\N	VIGENTE	t	2022-05-21 12:08:26.046149	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66172	\N	alejandro.lima1	\N	63	16	2	14
316	\N	VIGENTE	t	2022-05-21 12:08:52.922688	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66271	\N	alejandro.lima1	\N	63	16	2	14
317	\N	VIGENTE	t	2022-05-21 12:09:22.005332	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66245	\N	alejandro.lima1	\N	63	16	2	14
318	\N	VIGENTE	t	2022-05-21 12:10:13.384335	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66250	\N	alejandro.lima1	\N	63	16	2	14
319	\N	VIGENTE	t	2022-05-21 12:10:58.324187	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66046	\N	alejandro.lima1	\N	63	16	2	14
320	\N	VIGENTE	t	2022-05-21 12:11:27.611432	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66252	\N	alejandro.lima1	\N	63	16	2	14
321	\N	VIGENTE	t	2022-05-21 12:13:10.584253	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66499	\N	alejandro.lima1	\N	63	16	2	14
322	\N	VIGENTE	t	2022-05-21 12:13:39.651	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66054	\N	alejandro.lima1	\N	63	16	2	14
323	\N	VIGENTE	t	2022-05-21 12:14:09.550409	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66243	\N	alejandro.lima1	\N	63	16	2	14
324	\N	VIGENTE	t	2022-05-21 12:14:35.479363	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66203	\N	alejandro.lima1	\N	63	16	2	14
325	\N	VIGENTE	t	2022-05-21 12:15:01.15253	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66235	\N	alejandro.lima1	\N	63	16	2	14
326	\N	VIGENTE	t	2022-05-21 12:15:26.25299	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66290	\N	alejandro.lima1	\N	63	16	2	14
327	\N	VIGENTE	t	2022-05-21 12:15:50.729621	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66241	\N	alejandro.lima1	\N	63	16	2	14
328	\N	VIGENTE	t	2022-05-21 12:16:20.727247	\N	2022-05-12	\N	186.121.241.71	\N	66275	\N	alejandro.lima1	\N	63	16	2	14
329	\N	VIGENTE	t	2022-05-21 12:16:57.246367	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66264	\N	alejandro.lima1	\N	63	16	2	14
330	\N	VIGENTE	t	2022-05-21 12:17:22.354713	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66246	\N	alejandro.lima1	\N	63	16	2	14
331	\N	VIGENTE	t	2022-05-21 12:17:59.844541	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66249	\N	alejandro.lima1	\N	63	16	2	14
332	\N	VIGENTE	t	2022-05-21 12:18:25.612407	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66068	\N	alejandro.lima1	\N	63	16	2	14
333	\N	VIGENTE	t	2022-05-21 12:18:51.093323	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66050	\N	alejandro.lima1	\N	63	16	2	14
334	\N	VIGENTE	t	2022-05-21 12:19:19.304208	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66259	\N	alejandro.lima1	\N	63	16	2	14
335	\N	VIGENTE	t	2022-05-21 12:19:48.475927	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66463	\N	alejandro.lima1	\N	63	16	2	14
336	\N	VIGENTE	t	2022-05-21 12:20:21.552274	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66055	\N	alejandro.lima1	\N	63	16	2	14
337	\N	VIGENTE	t	2022-05-21 12:20:48.632009	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66010	\N	alejandro.lima1	\N	63	16	2	14
338	\N	VIGENTE	t	2022-05-21 12:21:51.769854	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66156	\N	alejandro.lima1	\N	63	16	2	14
339	\N	VIGENTE	t	2022-05-21 12:22:23.710963	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66258	\N	alejandro.lima1	\N	63	16	2	14
340	\N	VIGENTE	t	2022-05-21 12:22:55.172075	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66269	\N	alejandro.lima1	\N	63	16	2	14
341	\N	VIGENTE	t	2022-05-21 12:23:26.621556	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66062	\N	alejandro.lima1	\N	63	16	2	14
342	\N	VIGENTE	t	2022-05-21 12:23:49.823205	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66336	\N	alejandro.lima1	\N	63	16	2	14
343	\N	VIGENTE	t	2022-05-21 12:24:16.205838	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66240	\N	alejandro.lima1	\N	63	16	2	14
344	\N	VIGENTE	t	2022-05-21 12:24:52.307108	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66236	\N	alejandro.lima1	\N	63	16	2	14
345	\N	VIGENTE	t	2022-05-21 12:25:19.059594	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66273	\N	alejandro.lima1	\N	63	16	2	14
346	\N	VIGENTE	t	2022-05-21 12:25:44.462829	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66277	\N	alejandro.lima1	\N	63	16	2	14
347	\N	VIGENTE	t	2022-05-21 12:26:14.762031	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66233	\N	alejandro.lima1	\N	63	16	2	14
348	\N	VIGENTE	t	2022-05-21 12:26:45.074344	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66305	\N	alejandro.lima1	\N	63	16	2	14
349	\N	VIGENTE	t	2022-05-21 12:27:11.689283	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66253	\N	alejandro.lima1	\N	63	16	2	14
350	\N	VIGENTE	t	2022-05-21 12:27:48.30935	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66265	\N	alejandro.lima1	\N	63	16	2	14
351	\N	VIGENTE	t	2022-05-21 12:28:14.765381	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66361	\N	alejandro.lima1	\N	63	16	2	14
352	\N	VIGENTE	t	2022-05-21 12:29:47.930405	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66053	\N	alejandro.lima1	\N	63	16	2	14
353	\N	VIGENTE	t	2022-05-21 12:30:11.422836	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66260	\N	alejandro.lima1	\N	63	16	2	14
354	\N	VIGENTE	t	2022-05-21 12:30:40.668584	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66272	\N	alejandro.lima1	\N	63	16	2	14
355	\N	VIGENTE	t	2022-05-21 12:31:10.894549	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66274	\N	alejandro.lima1	\N	63	16	2	14
356	\N	VIGENTE	t	2022-05-21 12:31:37.583982	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66251	\N	alejandro.lima1	\N	63	16	2	14
357	\N	VIGENTE	t	2022-05-21 12:32:10.316641	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66257	\N	alejandro.lima1	\N	63	16	2	14
358	\N	VIGENTE	t	2022-05-21 12:32:47.961806	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66238	\N	alejandro.lima1	\N	63	16	2	14
359	\N	VIGENTE	t	2022-05-21 12:33:17.173493	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66266	\N	alejandro.lima1	\N	63	16	2	14
360	\N	VIGENTE	t	2022-05-21 12:33:44.273371	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66278	\N	alejandro.lima1	\N	63	16	2	14
361	\N	VIGENTE	t	2022-05-21 12:34:14.583917	2022-12-31	2022-05-12	\N	186.121.241.71	\N	66267	\N	alejandro.lima1	\N	63	16	2	14
362	\N	VIGENTE	t	2022-05-21 15:13:09.077365	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	15
363	\N	VIGENTE	t	2022-05-21 15:15:45.270047	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	15
364	\N	VIGENTE	t	2022-05-21 15:16:13.786242	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	11	2	15
365	\N	VIGENTE	t	2022-05-21 15:16:58.234719	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	15
366	\N	VIGENTE	t	2022-05-21 15:17:37.358726	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	15
367	\N	VIGENTE	t	2022-05-21 15:18:24.186742	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	15
368	\N	VIGENTE	t	2022-05-21 15:19:16.016311	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66449	\N	alejandro.lima1	\N	63	16	2	15
369	\N	VIGENTE	t	2022-05-21 15:19:46.834615	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66175	\N	alejandro.lima1	\N	63	16	2	15
370	\N	VIGENTE	t	2022-05-21 15:20:11.179096	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66088	\N	alejandro.lima1	\N	63	16	2	15
371	\N	VIGENTE	t	2022-05-21 15:20:39.911723	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66071	\N	alejandro.lima1	\N	63	16	2	15
372	\N	VIGENTE	t	2022-05-21 15:21:09.804524	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66100	\N	alejandro.lima1	\N	63	16	2	15
373	\N	VIGENTE	t	2022-05-21 15:21:38.82862	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66073	\N	alejandro.lima1	\N	63	16	2	15
374	\N	VIGENTE	t	2022-05-21 15:22:06.565262	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66069	\N	alejandro.lima1	\N	63	16	2	15
375	\N	VIGENTE	t	2022-05-21 15:22:53.417916	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66206	\N	alejandro.lima1	\N	63	16	2	15
376	\N	VIGENTE	t	2022-05-21 15:23:27.964727	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66082	\N	alejandro.lima1	\N	63	16	2	15
377	\N	VIGENTE	t	2022-05-21 15:24:42.76922	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66279	\N	alejandro.lima1	\N	63	16	2	15
378	\N	VIGENTE	t	2022-05-21 15:25:07.39751	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66456	\N	alejandro.lima1	\N	63	16	2	15
379	\N	VIGENTE	t	2022-05-21 15:25:32.331544	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66084	\N	alejandro.lima1	\N	63	16	2	15
380	\N	VIGENTE	t	2022-05-21 15:26:03.883036	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66217	\N	alejandro.lima1	\N	63	16	2	15
381	\N	VIGENTE	t	2022-05-21 15:26:36.160685	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66092	\N	alejandro.lima1	\N	63	16	2	15
382	\N	VIGENTE	t	2022-05-21 15:27:05.776412	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66229	\N	alejandro.lima1	\N	63	16	2	15
383	\N	VIGENTE	t	2022-05-21 15:27:34.211016	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66094	\N	alejandro.lima1	\N	63	16	2	15
384	\N	VIGENTE	t	2022-05-21 15:28:01.602263	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66283	\N	alejandro.lima1	\N	63	16	2	15
385	\N	VIGENTE	t	2022-05-21 15:28:26.589096	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66447	\N	alejandro.lima1	\N	63	16	2	15
386	\N	VIGENTE	t	2022-05-21 15:28:57.243427	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66295	\N	alejandro.lima1	\N	63	16	2	15
387	\N	VIGENTE	t	2022-05-21 15:29:23.974265	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66197	\N	alejandro.lima1	\N	63	16	2	15
388	\N	VIGENTE	t	2022-05-21 15:29:56.03577	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66196	\N	alejandro.lima1	\N	63	16	2	15
389	\N	VIGENTE	t	2022-05-21 15:30:34.182751	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66185	\N	alejandro.lima1	\N	63	16	2	15
390	\N	VIGENTE	t	2022-05-21 15:31:02.752699	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66087	\N	alejandro.lima1	\N	63	16	2	15
391	\N	VIGENTE	t	2022-05-21 15:31:27.673455	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66433	\N	alejandro.lima1	\N	63	16	2	15
392	\N	VIGENTE	t	2022-05-21 15:31:59.735598	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66081	\N	alejandro.lima1	\N	63	16	2	15
393	\N	VIGENTE	t	2022-05-21 15:32:41.017608	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66086	\N	alejandro.lima1	\N	63	16	2	15
394	\N	VIGENTE	t	2022-05-21 15:33:12.208717	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66231	\N	alejandro.lima1	\N	63	16	2	15
395	\N	VIGENTE	t	2022-05-21 15:34:00.852849	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66096	\N	alejandro.lima1	\N	63	16	2	15
396	\N	VIGENTE	t	2022-05-21 15:34:30.87529	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66079	\N	alejandro.lima1	\N	63	16	2	15
397	\N	VIGENTE	t	2022-05-21 15:34:56.931259	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66209	\N	alejandro.lima1	\N	63	16	2	15
398	\N	VIGENTE	t	2022-05-21 15:35:24.798687	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66399	\N	alejandro.lima1	\N	63	16	2	15
399	\N	VIGENTE	t	2022-05-21 15:35:59.53162	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66457	\N	alejandro.lima1	\N	63	16	2	15
400	\N	VIGENTE	t	2022-05-21 15:36:28.09841	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66216	\N	alejandro.lima1	\N	63	16	2	15
401	\N	VIGENTE	t	2022-05-21 15:36:56.697921	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66461	\N	alejandro.lima1	\N	63	16	2	15
402	\N	VIGENTE	t	2022-05-21 15:37:24.469328	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66218	\N	alejandro.lima1	\N	63	16	2	15
403	\N	VIGENTE	t	2022-05-21 15:37:51.488202	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66469	\N	alejandro.lima1	\N	63	16	2	15
404	\N	VIGENTE	t	2022-05-21 15:38:20.290749	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66223	\N	alejandro.lima1	\N	63	16	2	15
405	\N	VIGENTE	t	2022-05-21 15:38:45.980239	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66074	\N	alejandro.lima1	\N	63	16	2	15
406	\N	VIGENTE	t	2022-05-21 15:39:24.259111	2022-12-31	2022-05-12	2022-05-21 15:39:43.684414	192.168.201.214	192.168.201.214	66207	\N	alejandro.lima1	alejandro.lima1	63	16	2	15
407	\N	VIGENTE	t	2022-05-21 15:40:18.970769	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66077	\N	alejandro.lima1	\N	63	16	2	15
408	\N	VIGENTE	t	2022-05-21 15:41:18.873582	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66401	\N	alejandro.lima1	\N	63	16	2	15
409	\N	VIGENTE	t	2022-05-21 15:41:47.879616	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66226	\N	alejandro.lima1	\N	63	16	2	15
410	\N	VIGENTE	t	2022-05-21 15:42:22.953503	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66075	\N	alejandro.lima1	\N	63	16	2	15
411	\N	VIGENTE	t	2022-05-21 15:42:54.597643	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66072	\N	alejandro.lima1	\N	63	16	2	15
412	\N	VIGENTE	t	2022-05-21 15:43:27.360198	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66281	\N	alejandro.lima1	\N	63	16	2	15
413	\N	VIGENTE	t	2022-05-21 15:44:01.711269	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66093	\N	alejandro.lima1	\N	63	16	2	15
414	\N	VIGENTE	t	2022-05-21 15:44:45.611235	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66303	\N	alejandro.lima1	\N	63	16	2	15
415	\N	VIGENTE	t	2022-05-21 15:45:17.346011	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66195	\N	alejandro.lima1	\N	63	16	2	15
416	\N	VIGENTE	t	2022-05-21 15:46:17.102242	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66458	\N	alejandro.lima1	\N	63	16	2	15
417	\N	VIGENTE	t	2022-05-21 15:46:52.196959	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66219	\N	alejandro.lima1	\N	63	16	2	15
418	\N	VIGENTE	t	2022-05-21 15:47:23.770877	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66200	\N	alejandro.lima1	\N	63	16	2	15
419	\N	VIGENTE	t	2022-05-21 15:48:46.124357	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66205	\N	alejandro.lima1	\N	63	16	2	15
420	\N	VIGENTE	t	2022-05-21 15:49:13.908374	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66090	\N	alejandro.lima1	\N	63	16	2	15
421	\N	VIGENTE	t	2022-05-21 15:49:39.931431	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66286	\N	alejandro.lima1	\N	63	16	2	15
422	\N	VIGENTE	t	2022-05-21 15:50:15.481001	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66424	\N	alejandro.lima1	\N	63	16	2	15
423	\N	VIGENTE	t	2022-05-21 15:51:23.119853	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	16
424	\N	VIGENTE	t	2022-05-21 15:51:51.797427	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	16
425	\N	VIGENTE	t	2022-05-21 15:52:32.288134	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	16
426	\N	VIGENTE	t	2022-05-21 15:53:10.012274	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	16
427	\N	VIGENTE	t	2022-05-21 15:53:54.780314	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	16
428	\N	VIGENTE	t	2022-05-21 15:54:24.276341	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	16
429	\N	VIGENTE	t	2022-05-21 15:55:15.575468	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66405	\N	alejandro.lima1	\N	63	16	2	16
430	\N	VIGENTE	t	2022-05-21 15:55:43.451751	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66416	\N	alejandro.lima1	\N	63	16	2	16
431	\N	VIGENTE	t	2022-05-21 15:56:11.601884	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66422	\N	alejandro.lima1	\N	63	16	2	16
432	\N	VIGENTE	t	2022-05-21 15:56:45.315529	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66415	\N	alejandro.lima1	\N	63	16	2	16
433	\N	VIGENTE	t	2022-05-21 15:57:19.516266	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66454	\N	alejandro.lima1	\N	63	16	2	16
434	\N	VIGENTE	t	2022-05-21 16:03:06.039274	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66451	\N	alejandro.lima1	\N	63	16	2	16
435	\N	VIGENTE	t	2022-05-21 16:03:45.98881	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66192	\N	alejandro.lima1	\N	63	16	2	16
436	\N	VIGENTE	t	2022-05-21 16:04:15.986847	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66190	\N	alejandro.lima1	\N	63	16	2	16
437	\N	VIGENTE	t	2022-05-21 16:04:41.74048	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66495	\N	alejandro.lima1	\N	63	16	2	16
438	\N	VIGENTE	t	2022-05-21 16:05:12.572407	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66014	\N	alejandro.lima1	\N	63	16	2	16
439	\N	VIGENTE	t	2022-05-21 16:05:49.805196	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66193	\N	alejandro.lima1	\N	63	16	2	16
440	\N	VIGENTE	t	2022-05-21 16:06:14.630434	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66414	\N	alejandro.lima1	\N	63	16	2	16
441	\N	VIGENTE	t	2022-05-21 16:06:50.8573	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66164	\N	alejandro.lima1	\N	63	16	2	16
442	\N	VIGENTE	t	2022-05-21 16:07:28.291104	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66419	\N	alejandro.lima1	\N	63	16	2	16
443	\N	VIGENTE	t	2022-05-21 16:08:12.210262	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66404	\N	alejandro.lima1	\N	63	16	2	16
444	\N	VIGENTE	t	2022-05-21 16:08:44.207172	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66182	\N	alejandro.lima1	\N	63	16	2	16
445	\N	VIGENTE	t	2022-05-21 16:09:45.478669	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66187	\N	alejandro.lima1	\N	63	16	2	16
446	\N	VIGENTE	t	2022-05-21 16:10:12.93508	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66494	\N	alejandro.lima1	\N	63	16	2	16
447	\N	VIGENTE	t	2022-05-21 16:10:45.191257	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66186	\N	alejandro.lima1	\N	63	16	2	16
448	\N	VIGENTE	t	2022-05-21 16:11:11.007505	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66189	\N	alejandro.lima1	\N	63	16	2	16
449	\N	VIGENTE	t	2022-05-21 16:11:51.156512	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66040	\N	alejandro.lima1	\N	63	16	2	16
450	\N	VIGENTE	t	2022-05-21 16:12:15.954857	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66410	\N	alejandro.lima1	\N	63	16	2	16
451	\N	VIGENTE	t	2022-05-21 16:12:43.209895	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66409	\N	alejandro.lima1	\N	63	16	2	16
452	\N	VIGENTE	t	2022-05-21 16:13:11.611157	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66194	\N	alejandro.lima1	\N	63	16	2	16
453	\N	VIGENTE	t	2022-05-21 16:13:44.379682	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66498	\N	alejandro.lima1	\N	63	16	2	16
454	\N	VIGENTE	t	2022-05-21 16:14:09.6205	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66406	\N	alejandro.lima1	\N	63	16	2	16
455	\N	VIGENTE	t	2022-05-21 16:14:35.931362	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66403	\N	alejandro.lima1	\N	63	16	2	16
456	\N	VIGENTE	t	2022-05-21 16:15:01.498561	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66493	\N	alejandro.lima1	\N	63	16	2	16
457	\N	VIGENTE	t	2022-05-21 16:15:29.364756	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66496	\N	alejandro.lima1	\N	63	16	2	16
458	\N	VIGENTE	t	2022-05-21 16:15:56.982661	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66065	\N	alejandro.lima1	\N	63	16	2	16
459	\N	VIGENTE	t	2022-05-21 16:16:25.333143	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66452	\N	alejandro.lima1	\N	63	16	2	16
460	\N	VIGENTE	t	2022-05-21 16:16:53.112454	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66408	\N	alejandro.lima1	\N	63	16	2	16
461	\N	VIGENTE	t	2022-05-21 16:17:18.529904	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66188	\N	alejandro.lima1	\N	63	16	2	16
462	\N	VIGENTE	t	2022-05-21 16:17:42.610657	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66412	\N	alejandro.lima1	\N	63	16	2	16
463	\N	VIGENTE	t	2022-05-21 16:18:09.790406	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66184	\N	alejandro.lima1	\N	63	16	2	16
464	\N	VIGENTE	t	2022-05-21 16:18:40.93948	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66497	\N	alejandro.lima1	\N	63	16	2	16
465	\N	VIGENTE	t	2022-05-21 16:19:09.857359	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66402	\N	alejandro.lima1	\N	63	16	2	16
466	\N	VIGENTE	t	2022-05-21 16:19:37.408891	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66078	\N	alejandro.lima1	\N	63	16	2	16
467	\N	VIGENTE	t	2022-05-21 16:20:03.349396	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66181	\N	alejandro.lima1	\N	63	16	2	16
468	\N	VIGENTE	t	2022-05-21 16:20:27.500249	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66418	\N	alejandro.lima1	\N	63	16	2	16
469	\N	VIGENTE	t	2022-05-21 16:21:02.171145	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66453	\N	alejandro.lima1	\N	63	16	2	16
470	\N	VIGENTE	t	2022-05-21 16:21:32.404482	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66462	\N	alejandro.lima1	\N	63	16	2	16
471	\N	VIGENTE	t	2022-05-21 16:22:00.256828	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66427	\N	alejandro.lima1	\N	63	16	2	16
472	\N	VIGENTE	t	2022-05-21 16:22:34.162455	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66183	\N	alejandro.lima1	\N	63	16	2	16
473	\N	VIGENTE	t	2022-05-21 16:34:35.252411	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	17
474	\N	VIGENTE	t	2022-05-21 16:35:00.294321	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	17
475	\N	VIGENTE	t	2022-05-21 16:35:25.05182	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	17
476	\N	VIGENTE	t	2022-05-21 16:35:58.213225	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	17
477	\N	VIGENTE	t	2022-05-21 16:36:33.615071	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	17
478	\N	VIGENTE	t	2022-05-21 16:37:05.775602	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	17
479	\N	VIGENTE	t	2022-05-21 16:38:01.017877	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66485	\N	alejandro.lima1	\N	63	16	2	17
480	\N	VIGENTE	t	2022-05-21 16:38:34.785101	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66477	\N	alejandro.lima1	\N	63	16	2	17
481	\N	VIGENTE	t	2022-05-21 16:39:03.719028	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66199	\N	alejandro.lima1	\N	63	16	2	17
482	\N	VIGENTE	t	2022-05-21 16:39:35.909656	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66484	\N	alejandro.lima1	\N	63	16	2	17
483	\N	VIGENTE	t	2022-05-21 16:40:05.540404	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66490	\N	alejandro.lima1	\N	63	16	2	17
484	\N	VIGENTE	t	2022-05-21 16:40:55.569501	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66478	\N	alejandro.lima1	\N	63	16	2	17
485	\N	VIGENTE	t	2022-05-21 16:41:21.611761	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66284	\N	alejandro.lima1	\N	63	16	2	17
486	\N	VIGENTE	t	2022-05-21 16:41:46.976247	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66476	\N	alejandro.lima1	\N	63	16	2	17
487	\N	VIGENTE	t	2022-05-21 16:42:19.280222	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66483	\N	alejandro.lima1	\N	63	16	2	17
488	\N	VIGENTE	t	2022-05-21 16:42:54.850239	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66480	\N	alejandro.lima1	\N	63	16	2	17
489	\N	VIGENTE	t	2022-05-21 16:43:26.858079	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66473	\N	alejandro.lima1	\N	63	16	2	17
490	\N	VIGENTE	t	2022-05-21 16:43:59.684596	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66063	\N	alejandro.lima1	\N	63	16	2	17
491	\N	VIGENTE	t	2022-05-21 16:44:25.925615	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66482	\N	alejandro.lima1	\N	63	16	2	17
492	\N	VIGENTE	t	2022-05-21 16:44:50.843508	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66204	\N	alejandro.lima1	\N	63	16	2	17
493	\N	VIGENTE	t	2022-05-21 16:45:24.477494	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66489	\N	alejandro.lima1	\N	63	16	2	17
494	\N	VIGENTE	t	2022-05-21 16:45:48.404529	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66390	\N	alejandro.lima1	\N	63	16	2	17
495	\N	VIGENTE	t	2022-05-21 16:46:12.198588	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66212	\N	alejandro.lima1	\N	63	16	2	17
496	\N	VIGENTE	t	2022-05-21 16:47:07.21526	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66455	\N	alejandro.lima1	\N	63	16	2	17
497	\N	VIGENTE	t	2022-05-21 16:47:33.57019	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66211	\N	alejandro.lima1	\N	63	16	2	17
498	\N	VIGENTE	t	2022-05-21 16:48:01.68311	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66397	\N	alejandro.lima1	\N	63	16	2	17
499	\N	VIGENTE	t	2022-05-21 16:48:26.048047	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66202	\N	alejandro.lima1	\N	63	16	2	17
500	\N	VIGENTE	t	2022-05-21 16:48:51.757721	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66202	\N	alejandro.lima1	\N	63	16	2	17
501	\N	VIGENTE	t	2022-05-21 16:50:10.033955	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66459	\N	alejandro.lima1	\N	63	16	2	17
502	\N	VIGENTE	t	2022-05-21 16:50:41.505365	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66227	\N	alejandro.lima1	\N	63	16	2	17
503	\N	VIGENTE	t	2022-05-21 16:51:12.761097	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66168	\N	alejandro.lima1	\N	63	16	2	17
504	\N	VIGENTE	t	2022-05-21 16:51:39.279644	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66486	\N	alejandro.lima1	\N	63	16	2	17
505	\N	VIGENTE	t	2022-05-21 16:52:08.473056	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66481	\N	alejandro.lima1	\N	63	16	2	17
506	\N	VIGENTE	t	2022-05-21 16:52:33.33503	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66215	\N	alejandro.lima1	\N	63	16	2	17
507	\N	VIGENTE	t	2022-05-21 16:53:11.870576	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66221	\N	alejandro.lima1	\N	63	16	2	17
508	\N	VIGENTE	t	2022-05-21 16:53:43.045339	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66491	\N	alejandro.lima1	\N	63	16	2	17
509	\N	VIGENTE	t	2022-05-21 16:55:14.753898	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66487	\N	alejandro.lima1	\N	63	16	2	17
510	\N	VIGENTE	t	2022-05-21 16:55:46.865838	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66198	\N	alejandro.lima1	\N	63	16	2	17
511	\N	VIGENTE	t	2022-05-21 16:56:20.393284	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66232	\N	alejandro.lima1	\N	63	16	2	17
512	\N	VIGENTE	t	2022-05-21 16:56:43.725987	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66475	\N	alejandro.lima1	\N	63	16	2	17
513	\N	VIGENTE	t	2022-05-21 16:57:12.586294	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66474	\N	alejandro.lima1	\N	63	16	2	17
514	\N	VIGENTE	t	2022-05-21 16:57:41.894593	\N	2022-05-12	\N	192.168.201.214	\N	66225	\N	alejandro.lima1	\N	63	16	2	17
515	\N	VIGENTE	t	2022-05-21 16:58:13.967324	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66479	\N	alejandro.lima1	\N	63	16	2	17
516	\N	VIGENTE	t	2022-05-21 16:58:44.420775	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66230	\N	alejandro.lima1	\N	63	16	2	17
517	\N	VIGENTE	t	2022-05-21 17:00:12.831423	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66210	\N	alejandro.lima1	\N	63	16	2	17
518	\N	VIGENTE	t	2022-05-21 17:00:41.742932	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66208	\N	alejandro.lima1	\N	63	16	2	17
519	\N	VIGENTE	t	2022-05-21 17:01:14.067087	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66201	\N	alejandro.lima1	\N	63	16	2	17
520	\N	VIGENTE	t	2022-05-21 17:01:51.037578	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66472	\N	alejandro.lima1	\N	63	16	2	17
521	\N	VIGENTE	t	2022-05-21 17:02:58.15009	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	18
522	\N	VIGENTE	t	2022-05-21 17:06:05.871	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	18
523	\N	VIGENTE	t	2022-05-21 17:06:34.535852	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	18
524	\N	VIGENTE	t	2022-05-21 17:18:11.234504	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	18
525	\N	VIGENTE	t	2022-05-21 17:21:20.221328	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66083	\N	alejandro.lima1	\N	63	16	2	18
526	\N	VIGENTE	t	2022-05-21 17:21:58.534442	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66122	\N	alejandro.lima1	\N	63	16	2	18
527	\N	VIGENTE	t	2022-05-21 17:23:14.556034	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66116	\N	alejandro.lima1	\N	63	16	2	18
528	\N	VIGENTE	t	2022-05-21 17:23:55.715054	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66107	\N	alejandro.lima1	\N	63	16	2	18
529	\N	VIGENTE	t	2022-05-21 17:24:29.836721	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66311	\N	alejandro.lima1	\N	63	16	2	18
530	\N	VIGENTE	t	2022-05-21 17:25:00.37891	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66105	\N	alejandro.lima1	\N	63	16	2	18
531	\N	VIGENTE	t	2022-05-21 17:25:30.088623	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66118	\N	alejandro.lima1	\N	63	16	2	18
532	\N	VIGENTE	t	2022-05-21 17:25:57.565645	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66123	\N	alejandro.lima1	\N	63	16	2	18
533	\N	VIGENTE	t	2022-05-21 17:26:34.10256	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66431	\N	alejandro.lima1	\N	63	16	2	18
534	\N	VIGENTE	t	2022-05-21 17:27:29.691308	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66108	\N	alejandro.lima1	\N	63	16	2	18
535	\N	VIGENTE	t	2022-05-21 17:28:13.829802	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66111	\N	alejandro.lima1	\N	63	16	2	18
536	\N	VIGENTE	t	2022-05-21 17:29:04.982534	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66106	\N	alejandro.lima1	\N	63	\N	2	18
537	\N	VIGENTE	t	2022-05-21 17:29:38.27205	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66115	\N	alejandro.lima1	\N	63	16	2	18
538	\N	VIGENTE	t	2022-05-21 17:30:02.765172	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66126	\N	alejandro.lima1	\N	63	16	2	18
539	\N	VIGENTE	t	2022-05-21 17:30:44.800098	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66421	\N	alejandro.lima1	\N	63	16	2	18
540	\N	VIGENTE	t	2022-05-21 17:31:23.654648	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66110	\N	alejandro.lima1	\N	63	16	2	18
541	\N	VIGENTE	t	2022-05-21 17:31:50.243838	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66370	\N	alejandro.lima1	\N	63	16	2	18
542	\N	VIGENTE	t	2022-05-21 17:32:16.139674	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66120	\N	alejandro.lima1	\N	63	16	2	18
543	\N	VIGENTE	t	2022-05-21 17:32:39.516508	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66420	\N	alejandro.lima1	\N	63	16	2	18
544	\N	VIGENTE	t	2022-05-21 17:33:12.36145	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66103	\N	alejandro.lima1	\N	63	16	2	18
545	\N	VIGENTE	t	2022-05-21 17:33:36.017751	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66113	\N	alejandro.lima1	\N	63	16	2	18
546	\N	VIGENTE	t	2022-05-21 17:33:58.880316	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66124	\N	alejandro.lima1	\N	63	16	2	18
547	\N	VIGENTE	t	2022-05-21 17:34:57.798712	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66128	\N	alejandro.lima1	\N	63	16	2	18
548	\N	VIGENTE	t	2022-05-21 17:35:21.695224	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66102	\N	alejandro.lima1	\N	63	16	2	18
549	\N	VIGENTE	t	2022-05-21 17:35:46.3588	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66101	\N	alejandro.lima1	\N	63	16	2	18
550	\N	VIGENTE	t	2022-05-21 17:36:13.167114	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66109	\N	alejandro.lima1	\N	63	16	2	18
551	\N	VIGENTE	t	2022-05-21 17:36:48.930607	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66114	\N	alejandro.lima1	\N	63	16	2	18
552	\N	VIGENTE	t	2022-05-21 17:37:52.633905	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66104	\N	alejandro.lima1	\N	63	16	2	18
553	\N	VIGENTE	t	2022-05-21 17:38:18.376787	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66413	\N	alejandro.lima1	\N	63	16	2	18
554	\N	VIGENTE	t	2022-05-21 17:38:43.27054	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66061	\N	alejandro.lima1	\N	63	16	2	18
555	\N	VIGENTE	t	2022-05-21 17:39:13.276522	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66112	\N	alejandro.lima1	\N	63	16	2	18
556	\N	VIGENTE	t	2022-05-21 17:39:41.230967	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66500	\N	alejandro.lima1	\N	63	16	2	18
557	\N	VIGENTE	t	2022-05-21 17:40:07.836297	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66119	\N	alejandro.lima1	\N	63	16	2	18
558	\N	VIGENTE	t	2022-05-21 17:41:10.649246	\N	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	20
559	\N	VIGENTE	t	2022-05-21 17:41:45.77378	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	20
560	\N	VIGENTE	t	2022-05-21 17:42:15.312159	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	20
561	\N	VIGENTE	t	2022-05-21 17:42:49.005829	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66450	\N	alejandro.lima1	\N	63	16	2	20
562	\N	VIGENTE	t	2022-05-21 17:43:13.040465	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66020	\N	alejandro.lima1	\N	63	16	2	20
563	\N	VIGENTE	t	2022-05-21 17:43:37.113568	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66464	\N	alejandro.lima1	\N	63	16	2	20
564	\N	VIGENTE	t	2022-05-21 17:43:59.685638	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66127	\N	alejandro.lima1	\N	63	16	2	20
565	\N	VIGENTE	t	2022-05-21 17:44:33.282894	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66381	\N	alejandro.lima1	\N	63	16	2	20
566	\N	VIGENTE	t	2022-05-21 17:45:02.972793	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66180	\N	alejandro.lima1	\N	63	16	2	20
567	\N	VIGENTE	t	2022-05-21 17:45:34.057507	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66465	\N	alejandro.lima1	\N	63	16	2	20
568	\N	VIGENTE	t	2022-05-21 17:45:58.157348	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66380	\N	alejandro.lima1	\N	63	16	2	20
569	\N	VIGENTE	t	2022-05-21 17:46:45.106781	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66070	\N	alejandro.lima1	\N	63	16	2	20
570	\N	VIGENTE	t	2022-05-21 17:47:12.048313	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66191	\N	alejandro.lima1	\N	63	16	2	20
571	\N	VIGENTE	t	2022-05-21 17:47:38.421239	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66154	\N	alejandro.lima1	\N	63	16	2	20
572	\N	VIGENTE	t	2022-05-21 17:48:03.582585	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66391	\N	alejandro.lima1	\N	63	16	2	20
573	\N	VIGENTE	t	2022-05-21 17:48:31.288246	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66466	\N	alejandro.lima1	\N	63	16	2	20
574	\N	VIGENTE	t	2022-05-21 17:48:59.518838	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66369	\N	alejandro.lima1	\N	63	16	2	20
575	\N	VIGENTE	t	2022-05-21 17:49:26.628083	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66395	\N	alejandro.lima1	\N	63	16	2	20
576	\N	VIGENTE	t	2022-05-21 17:49:58.245115	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66179	\N	alejandro.lima1	\N	63	16	2	20
577	\N	VIGENTE	t	2022-05-21 17:50:28.108532	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66178	\N	alejandro.lima1	\N	63	16	2	20
578	\N	VIGENTE	t	2022-05-21 17:51:20.856439	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	56	6	2	19
579	\N	VIGENTE	t	2022-05-21 17:51:53.392027	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	58	9	2	19
580	\N	VIGENTE	t	2022-05-21 17:52:16.76851	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	62	15	2	19
581	\N	VIGENTE	t	2022-05-21 17:53:13.754165	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66162	\N	alejandro.lima1	\N	63	16	2	19
582	\N	VIGENTE	t	2022-05-21 17:53:41.136529	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66171	\N	alejandro.lima1	\N	63	16	2	19
583	\N	VIGENTE	t	2022-05-21 17:54:06.485199	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66349	\N	alejandro.lima1	\N	63	16	2	19
584	\N	VIGENTE	t	2022-05-21 17:54:39.093965	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66398	\N	alejandro.lima1	\N	63	16	2	19
585	\N	VIGENTE	t	2022-05-21 17:55:11.513073	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66169	\N	alejandro.lima1	\N	63	16	2	19
586	\N	VIGENTE	t	2022-05-21 17:55:36.242725	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66052	\N	alejandro.lima1	\N	63	16	2	19
587	\N	VIGENTE	t	2022-05-21 17:56:04.040681	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66467	\N	alejandro.lima1	\N	63	16	2	19
588	\N	VIGENTE	t	2022-05-21 17:56:30.40988	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66132	\N	alejandro.lima1	\N	63	16	2	19
589	\N	VIGENTE	t	2022-05-21 17:57:46.30262	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66165	\N	alejandro.lima1	\N	63	16	2	19
590	\N	VIGENTE	t	2022-05-21 17:59:17.779932	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66377	\N	alejandro.lima1	\N	63	16	2	19
591	\N	VIGENTE	t	2022-05-21 17:59:42.172732	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66304	\N	alejandro.lima1	\N	63	16	2	19
592	\N	VIGENTE	t	2022-05-21 18:01:09.392704	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66173	\N	alejandro.lima1	\N	63	16	2	19
593	\N	VIGENTE	t	2022-05-21 18:01:39.610582	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66385	\N	alejandro.lima1	\N	63	16	2	19
594	\N	VIGENTE	t	2022-05-21 18:02:09.072769	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66394	\N	alejandro.lima1	\N	63	16	2	19
595	\N	VIGENTE	t	2022-05-21 18:02:41.47039	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66167	\N	alejandro.lima1	\N	63	16	2	19
596	\N	VIGENTE	t	2022-05-21 18:03:06.81236	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66166	\N	alejandro.lima1	\N	63	16	2	19
597	\N	VIGENTE	t	2022-05-21 18:03:31.6871	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66161	\N	alejandro.lima1	\N	63	16	2	19
598	\N	VIGENTE	t	2022-05-21 18:03:56.138534	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66091	\N	alejandro.lima1	\N	63	16	2	19
599	\N	VIGENTE	t	2022-05-21 18:04:29.202878	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66035	\N	alejandro.lima1	\N	63	16	2	19
600	\N	VIGENTE	t	2022-05-21 18:04:53.626189	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66170	\N	alejandro.lima1	\N	63	16	2	19
601	\N	VIGENTE	t	2022-05-21 18:05:20.906402	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66488	\N	alejandro.lima1	\N	63	16	2	19
602	\N	VIGENTE	t	2022-05-21 18:05:50.07559	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66379	\N	alejandro.lima1	\N	63	16	2	19
603	\N	VIGENTE	t	2022-05-21 18:06:28.811718	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66176	\N	alejandro.lima1	\N	63	16	2	19
604	\N	VIGENTE	t	2022-05-21 18:06:58.542339	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66322	\N	alejandro.lima1	\N	63	16	2	19
605	\N	VIGENTE	t	2022-05-21 18:07:26.633691	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66276	\N	alejandro.lima1	\N	63	16	2	19
606	\N	VIGENTE	t	2022-05-21 18:07:52.230663	2022-12-31	2022-05-12	\N	192.168.201.214	\N	66386	\N	alejandro.lima1	\N	63	16	2	19
607	\N	VIGENTE	t	2022-05-21 18:16:46.517419	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	3	3	2	2
609	\N	VIGENTE	t	2022-05-21 19:19:45.082127	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	9	6	2	2
610	\N	VIGENTE	t	2022-05-21 19:20:35.100217	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	11	6	2	2
611	\N	VIGENTE	t	2022-05-21 19:21:22.47896	\N	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	10	11	2	2
612	\N	VIGENTE	t	2022-05-21 19:22:24.407153	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	6	12	2	2
613	\N	VIGENTE	t	2022-05-21 19:23:07.966829	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	8	15	2	2
614	\N	VIGENTE	t	2022-05-21 19:24:05.985939	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	7	15	2	2
616	\N	VIGENTE	t	2022-05-23 10:16:31.569513	2022-12-31	2022-05-12	\N	0:0:0:0:0:0:0:1	\N	4159	\N	alejandro.lima1	\N	64	17	2	12
617	\N	VIGENTE	t	2022-05-23 13:31:25.286476	2022-12-31	2022-05-12	\N	192.168.201.214	\N	20121	\N	alejandro.lima1	\N	64	17	2	12
618	\N	VIGENTE	t	2022-05-23 13:32:33.529441	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3582	\N	alejandro.lima1	\N	64	17	2	12
619	\N	VIGENTE	t	2022-05-23 13:33:11.803716	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3585	\N	alejandro.lima1	\N	64	17	2	12
620	\N	VIGENTE	t	2022-05-23 13:33:39.7774	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3559	\N	alejandro.lima1	\N	64	17	2	12
621	\N	VIGENTE	t	2022-05-23 13:34:08.421564	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3563	\N	alejandro.lima1	\N	64	17	2	12
622	\N	VIGENTE	t	2022-05-23 13:34:41.891997	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3561	\N	alejandro.lima1	\N	64	17	2	12
623	\N	VIGENTE	t	2022-05-23 13:35:09.326035	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3593	\N	alejandro.lima1	\N	64	17	2	12
624	\N	VIGENTE	t	2022-05-23 13:35:58.440307	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3786	\N	alejandro.lima1	\N	64	17	2	12
625	\N	VIGENTE	t	2022-05-23 13:36:22.914758	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3562	\N	alejandro.lima1	\N	64	17	2	12
626	\N	VIGENTE	t	2022-05-23 13:36:50.167312	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3560	\N	alejandro.lima1	\N	64	17	2	12
627	\N	VIGENTE	t	2022-05-23 13:37:22.277308	2022-12-31	2022-05-12	\N	192.168.201.214	\N	890	\N	alejandro.lima1	\N	64	17	2	12
628	\N	VIGENTE	t	2022-05-23 13:37:51.131473	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3565	\N	alejandro.lima1	\N	64	17	2	12
629	\N	VIGENTE	t	2022-05-23 13:38:17.127507	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3564	\N	alejandro.lima1	\N	64	17	2	12
630	\N	VIGENTE	t	2022-05-23 13:38:41.382695	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3347	\N	alejandro.lima1	\N	64	17	2	12
631	\N	VIGENTE	t	2022-05-23 13:39:18.704246	2022-12-31	2022-05-12	\N	192.168.201.214	\N	903	\N	alejandro.lima1	\N	64	17	2	12
633	\N	VIGENTE	t	2022-05-23 14:13:32.92632	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3578	\N	alejandro.lima1	\N	64	17	2	17
634	\N	VIGENTE	t	2022-05-23 14:17:09.840802	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3015	\N	alejandro.lima1	\N	64	17	2	17
635	\N	VIGENTE	t	2022-05-23 14:17:42.154692	2022-12-31	2022-05-12	\N	192.168.201.214	\N	1942	\N	alejandro.lima1	\N	64	17	2	17
636	\N	VIGENTE	t	2022-05-23 14:18:36.85163	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3583	\N	alejandro.lima1	\N	64	17	2	13
637	\N	VIGENTE	t	2022-05-23 14:19:09.666509	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3577	\N	alejandro.lima1	\N	64	17	2	13
638	\N	VIGENTE	t	2022-05-23 14:19:44.080313	2022-12-31	2022-05-12	\N	192.168.201.214	\N	2788	\N	alejandro.lima1	\N	64	17	2	13
639	\N	VIGENTE	t	2022-05-23 14:20:10.328906	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3552	\N	alejandro.lima1	\N	64	17	2	13
640	\N	VIGENTE	t	2022-05-23 14:20:48.530699	2022-12-31	2022-05-12	\N	192.168.201.214	\N	2429	\N	alejandro.lima1	\N	64	17	2	13
641	\N	VIGENTE	t	2022-05-23 14:22:22.769547	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3553	\N	alejandro.lima1	\N	64	17	2	13
642	\N	VIGENTE	t	2022-05-23 14:24:13.223919	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3558	\N	alejandro.lima1	\N	64	17	2	13
643	\N	VIGENTE	t	2022-05-23 14:24:43.000639	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3553	\N	alejandro.lima1	\N	64	17	2	13
644	\N	VIGENTE	t	2022-05-23 14:25:11.160836	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3594	\N	alejandro.lima1	\N	64	17	2	13
645	\N	VIGENTE	t	2022-05-23 14:25:43.62799	2022-12-31	2022-05-12	\N	192.168.201.214	\N	4396	\N	alejandro.lima1	\N	64	17	2	13
646	\N	VIGENTE	t	2022-05-23 14:26:10.97647	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3551	\N	alejandro.lima1	\N	64	17	2	13
647	\N	VIGENTE	t	2022-05-23 14:27:05.364641	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3450	\N	alejandro.lima1	\N	64	17	2	14
648	\N	VIGENTE	t	2022-05-23 14:27:38.700747	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3550	\N	alejandro.lima1	\N	64	17	2	14
649	\N	VIGENTE	t	2022-05-23 14:28:05.016848	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3360	\N	alejandro.lima1	\N	64	17	2	14
650	\N	VIGENTE	t	2022-05-23 14:28:32.737548	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3576	\N	alejandro.lima1	\N	64	17	2	14
651	\N	VIGENTE	t	2022-05-23 14:29:07.903216	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3691	\N	alejandro.lima1	\N	64	17	2	14
652	\N	VIGENTE	t	2022-05-23 14:31:42.0814	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3173	\N	alejandro.lima1	\N	64	17	2	14
653	\N	VIGENTE	t	2022-05-23 14:32:50.20696	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3449	\N	alejandro.lima1	\N	64	17	2	14
654	\N	VIGENTE	t	2022-05-23 14:33:46.237316	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3592	\N	alejandro.lima1	\N	64	17	2	14
655	\N	VIGENTE	t	2022-05-23 14:34:14.79872	2022-12-31	2022-05-12	\N	192.168.201.214	\N	2518	\N	alejandro.lima1	\N	64	17	2	14
656	\N	VIGENTE	t	2022-05-23 14:34:52.008276	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3414	\N	alejandro.lima1	\N	64	17	2	14
657	\N	VIGENTE	t	2022-05-23 14:35:26.620056	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3448	\N	alejandro.lima1	\N	64	17	2	14
658	\N	VIGENTE	t	2022-05-23 14:36:00.115822	2022-12-31	2022-05-12	\N	192.168.201.214	\N	2542	\N	alejandro.lima1	\N	64	17	2	14
659	\N	VIGENTE	t	2022-05-23 14:36:29.075809	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3581	\N	alejandro.lima1	\N	64	17	2	14
660	\N	VIGENTE	t	2022-05-23 14:37:03.483982	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3596	\N	alejandro.lima1	\N	64	17	2	14
661	\N	VIGENTE	t	2022-05-23 14:37:30.711524	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3598	\N	alejandro.lima1	\N	64	17	2	14
662	\N	VIGENTE	t	2022-05-23 14:38:00.310998	2022-12-31	2022-05-12	\N	192.168.201.214	\N	2533	\N	alejandro.lima1	\N	64	17	2	14
663	\N	VIGENTE	t	2022-05-23 14:38:26.727054	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3571	\N	alejandro.lima1	\N	64	17	2	14
664	\N	VIGENTE	t	2022-05-23 14:38:51.770246	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3597	\N	alejandro.lima1	\N	64	17	2	14
665	\N	VIGENTE	t	2022-05-23 14:39:25.369639	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3573	\N	alejandro.lima1	\N	64	17	2	14
666	\N	VIGENTE	t	2022-05-23 14:39:52.777312	2022-12-31	2022-05-12	\N	192.168.201.214	\N	1825	\N	alejandro.lima1	\N	64	17	2	14
667	\N	VIGENTE	t	2022-05-23 14:40:23.283792	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3599	\N	alejandro.lima1	\N	64	17	2	14
668	\N	VIGENTE	t	2022-05-23 14:41:04.906214	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3591	\N	alejandro.lima1	\N	64	17	2	16
669	\N	VIGENTE	t	2022-05-23 14:41:30.29974	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3438	\N	alejandro.lima1	\N	64	17	2	16
670	\N	VIGENTE	t	2022-05-23 14:41:58.079964	2022-12-31	2022-05-12	\N	192.168.201.214	\N	2491	\N	alejandro.lima1	\N	64	17	2	16
671	\N	VIGENTE	t	2022-05-23 14:42:25.456579	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3205	\N	alejandro.lima1	\N	64	17	2	16
672	\N	VIGENTE	t	2022-05-23 14:42:53.20315	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3590	\N	alejandro.lima1	\N	64	17	2	16
673	\N	VIGENTE	t	2022-05-23 14:43:18.792337	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3027	\N	alejandro.lima1	\N	64	17	2	16
674	\N	VIGENTE	t	2022-05-23 14:44:08.420494	2022-12-31	2022-05-12	\N	192.168.201.214	\N	935	\N	alejandro.lima1	\N	64	17	2	18
675	\N	VIGENTE	t	2022-05-23 14:44:55.690898	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3579	\N	alejandro.lima1	\N	64	17	2	19
676	\N	VIGENTE	t	2022-05-23 14:45:23.989943	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3587	\N	alejandro.lima1	\N	64	17	2	19
677	\N	VIGENTE	t	2022-05-23 14:45:54.535708	2022-12-31	2022-05-12	\N	192.168.201.214	\N	727	\N	alejandro.lima1	\N	64	17	2	19
678	\N	VIGENTE	t	2022-05-23 14:46:35.333023	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3580	\N	alejandro.lima1	\N	64	17	2	19
679	\N	VIGENTE	t	2022-05-23 14:56:56.834326	2022-12-31	2022-05-12	\N	192.168.201.214	\N	1116	\N	alejandro.lima1	\N	64	17	2	20
680	\N	VIGENTE	t	2022-05-23 14:57:30.9232	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3870	\N	alejandro.lima1	\N	64	17	2	20
681	\N	VIGENTE	t	2022-05-23 14:57:59.447184	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3864	\N	alejandro.lima1	\N	64	17	2	20
682	\N	VIGENTE	t	2022-05-23 14:58:25.634909	2022-12-31	2022-05-12	\N	192.168.201.214	\N	3869	\N	alejandro.lima1	\N	64	17	2	20
683	\N	VIGENTE	t	2022-05-23 14:59:32.42163	\N	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	18
684	\N	VIGENTE	t	2022-05-23 15:00:02.183788	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	18
685	\N	VIGENTE	t	2022-05-23 15:03:44.844184	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	4	8	2	2
686	\N	VIGENTE	t	2022-05-23 15:04:24.915335	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	5	10	2	2
687	\N	VIGENTE	t	2022-05-23 15:05:17.431689	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	20
688	\N	VIGENTE	t	2022-05-23 15:05:45.807339	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	20
689	\N	VIGENTE	t	2022-05-23 15:06:15.533038	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	20
690	\N	VIGENTE	t	2022-05-23 15:08:30.655653	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	57	10	2	19
691	\N	VIGENTE	t	2022-05-23 15:08:54.671899	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	59	10	2	19
692	\N	VIGENTE	t	2022-05-23 15:09:26.601852	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	60	10	2	19
693	\N	VIGENTE	t	2022-05-23 15:29:02.465033	2022-12-31	2022-05-12	\N	192.168.201.214	\N	N/C	\N	alejandro.lima1	\N	12	11	2	2
\.


--
-- TOC entry 4371 (class 0 OID 99605)
-- Dependencies: 248
-- Data for Name: organo_financiador; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.organo_financiador (id_organo_financiador, codigo, descripcion, id_fuente_financiamiento) FROM stdin;
1	230	OTROS RECURSOS ESPECIFICOS	1
2	111	TESORO GENERAL DE LA NACION	2
\.


--
-- TOC entry 4373 (class 0 OID 99611)
-- Dependencies: 250
-- Data for Name: puestos; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.puestos (idpuesto, codigo, descripcion, estado, estado_registro, fecha_creacion, fecha_fin, fecha_inicio, fecha_modificacion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion) FROM stdin;
7	07	TÉCNICO IV	BORRADOR	f	2022-05-12 13:31:32.290673	\N	2022-05-12	2022-05-16 17:55:01.753084	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
6	06	PROFESIONAL IX	BORRADOR	f	2022-05-12 13:31:16.05872	\N	2022-05-12	2022-05-16 17:55:05.353718	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
5	05	PROFESIONAL VIII	BORRADOR	f	2022-05-12 13:30:58.221682	\N	2022-05-12	2022-05-16 17:55:08.923184	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
4	04	PROFESIONAL IV	BORRADOR	f	2022-05-12 13:30:39.594454	\N	2022-05-12	2022-05-16 17:55:12.873576	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
3	03	RESPONSABLE II - PROFESIONAL I	BORRADOR	f	2022-05-12 13:30:23.654718	\N	2022-05-12	2022-05-16 17:55:17.914634	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
2	02	JEFE DE UNIDAD IV - ESPECIALISTA II	BORRADOR	f	2022-05-12 13:30:09.018058	\N	2022-05-12	2022-05-16 17:55:22.563312	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
22	2	JEFE DE UNIDAD IV	BORRADOR	t	2022-05-16 18:05:40.561715	2022-12-31	2022-05-12	2022-05-17 17:58:15.003209	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
17	3	RESPONSABLE II	BORRADOR	t	2022-05-16 18:02:06.283655	2022-12-31	2022-05-12	2022-05-17 17:58:35.768737	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
33	027	RESPONSABLE II	BORRADOR	f	2022-05-16 18:12:08.392027	2022-12-31	2022-05-12	2022-05-17 17:58:55.355952	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
40	034	RESPONSABLE II	BORRADOR	f	2022-05-16 18:42:39.45929	2022-12-31	2022-05-12	2022-05-17 17:59:08.446717	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
49	043	RESPONSABLE II	BORRADOR	f	2022-05-16 18:48:09.107272	2022-12-31	2022-05-12	2022-05-17 17:59:49.315775	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
24	018	RESPONSABLE II	BORRADOR	f	2022-05-16 18:06:49.745036	2022-12-31	2022-05-12	2022-05-17 18:00:06.744393	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
60	4	PROFESIONAL IV	BORRADOR	t	2022-05-16 18:53:47.235724	2022-12-31	2022-05-12	2022-05-17 18:00:51.155924	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
55	5	PROFESIONAL VIII	BORRADOR	t	2022-05-16 18:51:28.406418	2022-12-31	2022-05-12	2022-05-17 18:02:29.958802	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
50	044	PROFESIONAL VIII	BORRADOR	f	2022-05-16 18:48:41.077867	2022-12-31	2022-05-12	2022-05-17 18:02:37.180063	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
41	035	PROFESIONAL VIII	BORRADOR	f	2022-05-16 18:43:13.457377	2022-12-31	2022-05-12	2022-05-17 18:02:56.031895	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
19	013	PROFESIONAL VIII	BORRADOR	f	2022-05-16 18:03:49.869676	2022-12-31	2022-05-12	2022-05-17 18:03:23.019579	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
38	032	JEFE DE UNIDAD IV	BORRADOR	f	2022-05-16 18:14:42.692278	2022-12-31	2022-05-12	2022-05-17 18:04:29.776556	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
34	6	PROFESIONAL IX	BORRADOR	t	2022-05-16 18:12:34.315956	2022-12-31	2022-05-12	2022-05-17 18:06:55.766469	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
27	021	PROFESIONAL IX	BORRADOR	f	2022-05-16 18:08:54.885743	2022-12-31	2022-05-12	2022-05-17 18:07:06.794549	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
20	014	PROFESIONAL IX	BORRADOR	f	2022-05-16 18:04:17.44404	2022-12-31	2022-05-12	2022-05-17 18:07:18.596978	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
8	002	PROFESIONAL IX	BORRADOR	f	2022-05-16 17:56:43.195103	2022-12-31	2022-05-12	2022-05-17 18:07:36.792467	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
62	7	TECNICO IV	BORRADOR	t	2022-05-16 18:54:44.205761	2022-12-31	2022-05-12	2022-05-17 18:08:47.175776	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
51	045	TECNICO IV	BORRADOR	f	2022-05-16 18:49:07.733542	2022-12-31	2022-05-12	2022-05-17 18:09:05.802149	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
37	031	TECNICO IV	BORRADOR	f	2022-05-16 18:14:11.226219	2022-12-31	2022-05-12	2022-05-17 18:09:17.764641	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
36	030	TECNICO IV	BORRADOR	f	2022-05-16 18:13:47.934844	2022-12-31	2022-05-12	2022-05-17 18:09:34.187373	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
28	022	TECNICO IV	BORRADOR	f	2022-05-16 18:09:40.436386	2022-12-31	2022-05-12	2022-05-17 18:09:46.892504	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
18	012	TECNICO IV	BORRADOR	f	2022-05-16 18:03:00.864955	2022-12-31	2022-05-12	2022-05-17 18:10:09.075874	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
13	007	PROFESIONAL IV	BORRADOR	f	2022-05-16 17:59:38.177865	2022-12-31	2022-05-12	2022-05-17 18:10:35.279765	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
63	057	TECNICO V	BORRADOR	f	2022-05-16 18:56:14.789793	2022-12-31	2022-05-12	2022-05-17 18:11:43.533234	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
58	052	TECNICO V	BORRADOR	f	2022-05-16 18:52:49.669611	2022-12-31	2022-05-12	2022-05-17 18:12:00.417236	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
57	051	TECNICO V	BORRADOR	f	2022-05-16 18:52:21.078979	2022-12-31	2022-05-12	2022-05-17 18:12:13.906701	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
46	040	TECNICO V	BORRADOR	f	2022-05-16 18:46:01.246643	2022-12-31	2022-05-12	2022-05-17 18:12:28.144222	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
44	038	TECNICO V	BORRADOR	f	2022-05-16 18:44:59.564057	2022-12-31	2022-05-12	2022-05-17 18:12:38.79188	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
43	037	TECNICO V	BORRADOR	f	2022-05-16 18:44:37.072673	2022-12-31	2022-05-12	2022-05-17 18:12:43.399123	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
32	026	TECNICO V	BORRADOR	f	2022-05-16 18:11:34.029961	2022-12-31	2022-05-12	2022-05-17 18:12:49.729592	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
21	015	TECNICO V	BORRADOR	f	2022-05-16 18:04:48.144204	2022-12-31	2022-05-12	2022-05-17 18:12:59.959446	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
9	003	TECNICO V	BORRADOR	f	2022-05-16 17:57:22.793798	2022-12-31	2022-05-12	2022-05-17 18:13:13.406462	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
52	9	TECNICO VI	BORRADOR	t	2022-05-16 18:49:33.946414	2022-12-31	2022-05-12	2022-05-17 18:13:49.568718	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
39	033	TECNICO VI	BORRADOR	f	2022-05-16 18:15:11.052337	2022-12-31	2022-05-12	2022-05-17 18:14:08.191401	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
29	023	TECNICO V	BORRADOR	f	2022-05-16 18:10:06.696425	2022-12-31	2022-05-12	2022-05-17 18:14:24.505852	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
23	017	TECNICO VI	BORRADOR	f	2022-05-16 18:06:08.528811	2022-12-31	2022-05-12	2022-05-17 18:14:30.255386	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
16	010	TECNICO VI	BORRADOR	f	2022-05-16 18:01:25.454469	2022-12-31	2022-05-12	2022-05-17 18:14:34.948628	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
31	025	ADMINISTRATIVO III	BORRADOR	f	2022-05-16 18:11:06.683206	2022-12-31	2022-05-12	2022-05-17 18:15:43.265699	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
59	053	ADMINISTRATIVO IV	BORRADOR	f	2022-05-16 18:53:19.374622	2022-12-31	2022-05-12	2022-05-17 18:16:35.707746	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
53	047	ADMINISTRATIVO IV	BORRADOR	f	2022-05-16 18:50:21.574098	2022-12-31	2022-05-12	2022-05-17 18:16:49.8404	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
47	11	ADMINISTRATIVO II	BORRADOR	t	2022-05-16 18:46:51.537988	2022-12-31	2022-05-12	2022-05-17 18:22:14.202052	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
12	006	ADMINISTRATIVO IV	BORRADOR	f	2022-05-16 17:59:03.727046	2022-12-31	2022-05-12	2022-05-17 18:20:49.345655	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
10	10	ADMINISTRATIVO I	BORRADOR	t	2022-05-16 17:57:48.382815	2022-12-31	2022-05-12	2022-05-17 18:21:58.955985	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
1	1	JEFE DE UNIDAD III	BORRADOR	t	2022-05-12 13:29:03.359128	2022-12-31	2022-05-12	2022-05-17 17:57:48.206854	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1
54	048	RESPONSABLE II	BORRADOR	f	2022-05-16 18:51:02.463766	2022-12-31	2022-05-12	2022-05-17 17:59:32.559338	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
15	009	PROFESIONAL IV	BORRADOR	f	2022-05-16 18:00:44.611769	2022-12-31	2022-05-12	2022-05-17 18:01:47.16199	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
25	019	PROFESIONAL VIII	BORRADOR	f	2022-05-16 18:07:39.799336	2022-12-31	2022-05-12	2022-05-17 18:03:09.625467	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
26	020	PROFESIONAL IX	BORRADOR	f	2022-05-16 18:08:23.810952	2022-12-31	2022-05-12	2022-05-17 18:07:11.709013	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
56	050	TECNICO IV	BORRADOR	f	2022-05-16 18:51:55.91604	2022-12-31	2022-05-12	2022-05-17 18:08:59.618987	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
35	029	TECNICO IV	BORRADOR	f	2022-05-16 18:13:18.030283	2022-12-31	2022-05-12	2022-05-17 18:09:58.665112	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
64	8	TECNICO V	BORRADOR	t	2022-05-16 18:56:56.520761	2022-12-31	2022-05-12	2022-05-17 18:11:35.334601	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
61	055	TECNICO V	BORRADOR	f	2022-05-16 18:54:15.572521	2022-12-31	2022-05-12	2022-05-17 18:11:50.036782	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
45	039	TECNICO V	BORRADOR	f	2022-05-16 18:45:28.789196	2022-12-31	2022-05-12	2022-05-17 18:12:33.619378	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
30	024	TECNICO V	BORRADOR	f	2022-05-16 18:10:31.613759	2022-12-31	2022-05-12	2022-05-17 18:12:54.758886	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
42	036	TECNICO VI	BORRADOR	f	2022-05-16 18:43:46.082523	2022-12-31	2022-05-12	2022-05-17 18:14:03.647679	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
14	008	TECNICO VI	BORRADOR	f	2022-05-16 18:00:06.869539	2022-12-31	2022-05-12	2022-05-17 18:14:40.676693	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
48	042	ADMINISTRATIVO IV	BORRADOR	f	2022-05-16 18:47:35.243593	2022-12-31	2022-05-12	2022-05-17 18:16:58.607694	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
11	005	ADMINISTRATIVO IV	BORRADOR	f	2022-05-16 17:58:23.798426	2022-12-31	2022-05-12	2022-05-17 18:20:54.009739	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
65	12	ADMINISTRATIVO III	BORRADOR	t	2022-05-16 18:57:23.559006	2022-12-31	2022-05-12	2022-05-17 18:22:40.368696	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
66	13	ADMINISTRATIVO IV	BORRADOR	t	2022-05-16 18:58:27.024902	2022-12-31	2022-05-12	2022-05-17 18:23:00.47183	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
67	14	MEDICO ESPECIALISTA (TIEMPO COMPLETO)	BORRADOR	t	2022-05-16 18:59:08.592551	2022-12-31	2022-05-12	2022-05-17 18:24:28.732038	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1
68	15	MEDICO MI SALUD	BORRADOR	t	2022-05-21 18:44:46.883278	2022-12-31	2022-05-12	\N	192.168.201.214	\N	alejandro.lima1	\N
\.


--
-- TOC entry 4375 (class 0 OID 99616)
-- Dependencies: 252
-- Data for Name: unidad_organizacional; Type: TABLE DATA; Schema: estructura_organizacional; Owner: desarrollo
--

COPY estructura_organizacional.unidad_organizacional (iduo, descripcion, estado, estado_registro, fecha_creacion, fecha_fin, fecha_inicio, fecha_modificacion, funcion, host_creacion, host_modificacion, usuario_creacion, usuario_modificacion, idda, sigla) FROM stdin;
3	PLANIFICACIÓN ESTRATEGICA E INFORMACIÓN	1	t	2022-05-12 13:35:38.431718	\N	2022-05-12	\N	\N	192.168.200.198	\N	alejandro.lima1	\N	2	PL
5	OPERACIONES 	1	t	2022-05-12 13:36:28.875031	\N	2022-05-12	\N	\N	192.168.200.198	\N	alejandro.lima1	\N	3	OP
6	RECURSOS HUMANOS 	1	t	2022-05-12 13:36:59.007852	\N	2022-05-12	\N	\N	192.168.200.198	\N	alejandro.lima1	\N	4	RRHH
2	COORDINACION	1	t	2022-05-12 13:35:02.853164	\N	2022-05-12	2022-05-16 09:45:59.361698	\N	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1	1	CN
12	COORDINACION DEPARTAMENTAL DE LA PAZ	1	t	2022-05-16 09:54:04.487639	\N	2022-05-12	2022-05-16 09:54:30.439105	\N	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1	1	CDLP
13	COORDINACION DEPARTAMENTAL DE SANTA CRUZ	1	t	2022-05-16 09:55:15.558966	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDSCZ
14	COORDINACION DEPARTAMENTAL DE COCHABAMBA	1	t	2022-05-16 09:55:52.144484	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDCBBA
15	COORDINACION DEPARTAMENTAL DE POTOSI	1	t	2022-05-16 09:56:43.406614	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDPT
16	COORDINACION DEPARTAMENTAL DE CHUQUISACA	1	t	2022-05-16 09:57:15.163845	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDCHU
17	COORDINACION DEPARTAMENTAL DE ORURO	1	t	2022-05-16 09:57:50.370887	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDOR
18	COORDINACION DEPARTAMENTAL DE TARIJA	1	t	2022-05-16 09:58:30.727211	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDTJ
20	COORDINACION DEPARTAMENTAL DE PANDO	1	t	2022-05-16 09:59:40.556006	\N	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	1	CDPND
19	COORDINACION DEPARTAMENTAL DE BENI	1	t	2022-05-16 09:59:08.708635	\N	2022-05-12	2022-05-16 10:00:21.671362	\N	192.168.201.214	192.168.201.214	alejandro.lima1	alejandro.lima1	1	CDBN
4	 SISTEMAS E INFORMATICA	1	t	2022-05-12 13:36:14.251918	\N	2022-05-12	2022-05-16 10:05:41.419179	\N	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1	3	SIS
8	ADMINISTRATIVA	1	t	2022-05-12 13:37:41.088418	\N	2022-05-12	2022-05-16 10:06:15.010718	\N	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1	4	ADM
7	FINANCIERA	1	t	2022-05-12 13:37:12.510534	\N	2022-05-12	2022-05-16 10:06:27.58565	\N	192.168.200.198	192.168.201.214	alejandro.lima1	alejandro.lima1	4	FIN
21	OPERACIONES Y SISTEMAS	1	t	2022-05-18 15:01:06.733732	2022-12-31	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	3	OP-SIS
22	ADMINISTRATIVA FINANCIERA	1	t	2022-05-18 18:15:09.819443	2022-12-31	2022-05-12	\N	\N	192.168.201.214	\N	alejandro.lima1	\N	4	ADM-FIN
\.


--
-- TOC entry 4377 (class 0 OID 99623)
-- Dependencies: 254
-- Data for Name: asignacion_redsalud_centrosalud; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.asignacion_redsalud_centrosalud (id_asignacion_redsalud_centrosalud, estado, fecha_registro, id_centro_salud, id_red_salud) FROM stdin;
26	t	2022-06-01	8	12
\.


--
-- TOC entry 4379 (class 0 OID 99627)
-- Dependencies: 256
-- Data for Name: centro_atencion; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.centro_atencion (id_centro_salud, codigo, direccion, estado, nombre_centro_salud, telefono, id_municipio) FROM stdin;
\.


--
-- TOC entry 4381 (class 0 OID 99631)
-- Dependencies: 258
-- Data for Name: centro_salud; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.centro_salud (id_centro_salud, estado, nombre_centro_salud, telefono, id_municipio, codigo, direccion, latitud, longitud) FROM stdin;
11	t	C.S. SAPAHAQUI	5231478	3	01	calle argentina entre bolivia	\N	\N
12	t	C.S. LAYURI	5238976	3	02	av. 6 de agosto	\N	\N
13	t	C.S. LAHUACHACA	5238967	3	03	calle la esperanza 	\N	\N
14	t	C.S. DEL SUR	523777	4	01	calle los perdidos	\N	\N
15	t	C.S. CHOQUECOTA	5237898	4	02	calle la juventud eterna	\N	\N
16	t	C.S. CALUYO	5239614	5	01	calle los lamentos	\N	\N
17	t	C.S. CHORITOTORA	5236841	5	02	calle el engaño	\N	\N
18	t	C.S. AJOYA	5236413	5	03	calle la tecnologica	\N	\N
19	t	C.S. CHIPAYA	5234713	8	01	calle el encuentro	\N	\N
20	t	C.S. MARIA AUXILIADORA	5239137	9	01	calle las ayudas	\N	\N
21	t	C.S.  INTERNACION SAN JUAN DE CORQUE	5231596	10	01	calle la internación	\N	\N
22	t	C.S. CHOQUECOTA	5235223	11	01	caller principal entre calle final	\N	\N
23	t	C.S. AMARETE	5231479	6	01	calle la guerra	\N	\N
24	t	C.S. CAMINOS	5231473	7	01	calle el camino	\N	\N
25	t	C.S. HOSPITAL HOBRERO	5238974	1	02	bajo san antonio	-16.504730657237904	-68.13637417609908
8	t	C.S. IXIAMAS	523478	1	01	av.	-16.569279624267452	-68.17725028640601
10	t	C.S. LOS SAUCES	5234789	2	02	AV. EJERCITO	-16.50677771325812	-68.13831508609366
9	t	C.S. SAN BUENAVENTURA	5236977	2	01	av. los andes	-16.501452530475525	-68.16213586595113
\.


--
-- TOC entry 4383 (class 0 OID 99637)
-- Dependencies: 260
-- Data for Name: departamento; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.departamento (id_departamento, codigo, descripcion, estado, latitud, longitud, zoom) FROM stdin;
1	01	LA PAZ	t	-16.4966348012818	-68.1274974346161	13
2	02	ORURO	t	-17.9612527	-67.0874548	13
3	03	POTOSI	t	-19.590844152960933	-65.75497760130057	13
4	04	TARIJA	t	-21.53372924847549	-64.73918352168018	13
5	05	COCHABAMBA	t	-17.39487263666279	-66.15767734141008	11
6	06	PANDO	t	-11.054429637103798	-67.37192728839834	8
7	07	BENI	t	-13.774066408054814	-64.95138268329953	7
8	08	SANTA CRUZ	t	-17.784324090235096	-63.18243023755881	13
9	09	CHUQUISACA	t	-19.046541312042145	-65.25932183358114	13
\.


--
-- TOC entry 4385 (class 0 OID 99643)
-- Dependencies: 262
-- Data for Name: gestion; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.gestion (id_gestion, estado, gestion) FROM stdin;
2	VIGENTE	2022
1	CERRADO	2021
\.


--
-- TOC entry 4387 (class 0 OID 99649)
-- Dependencies: 264
-- Data for Name: localidad; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.localidad (id_localidad, codigo, descripcion, estado, idmunicipio) FROM stdin;
\.


--
-- TOC entry 4389 (class 0 OID 99655)
-- Dependencies: 266
-- Data for Name: municipio; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.municipio (id_municipio, codigo, descripcion, estado, idprovincia, id_provincia) FROM stdin;
1	01	IXIAMAS	t	\N	1
2	02	SAN BUENAVENTURA	t	\N	1
3	01	SICA SICA	t	\N	2
4	02	AYO AYO	t	\N	2
5	03	CALAMARCA	t	\N	2
6	01	GENERAL JUAN JOSÉ PÉREZ	t	\N	3
7	02	CURVA	t	\N	3
8	01	CHIPAYA	t	\N	4
9	02	COIPASA	t	\N	4
10	01	CORQUE	t	\N	5
11	02	CHOQUECOTA	t	\N	5
12	01	SACACA	t	\N	6
13	01	PADCAYA	t	\N	7
14	01	VACAS	t	\N	8
15	01	SANTA ROSA DEL ABUNÁ	t	\N	9
16	01	COTOCA	t	\N	10
17	01	VILLA AZURDUY	t	\N	11
18	01	TRINIDAD	t	\N	12
\.


--
-- TOC entry 4391 (class 0 OID 99661)
-- Dependencies: 268
-- Data for Name: persona; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.persona (type_class, idpersona, complemento, correo_electronico, foto, nombres, nro_documento, primer_apellido, segundo_apellido, id_tipo_documento, id_genero) FROM stdin;
ADMINISTRATIVO	3		deybes.condori@bja.gob.bo	27f9edaa-8564-4cc2-afdb-0586704cbf2b_452749.jpg	DEYBES RICHARD	8643549	CONDORI	CONDORI	1	2
ADMINISTRATIVO	4	\N	zulma.rodriguez@bja.gob.bo	7c182b2c-7cfd-43be-9d0e-8a0ad7d1005e_MV5BODg3MzYwMjE4N15BMl5BanBnXkFtZTcwMjU5NzAzNw@@._V1_.jpg	ZULMA ZULEMA	6449404	RODRIGUEZ	QUINSAMOLLE	1	1
MEDICO	6	\N	lourdes.ramirez@bja.gob.bo	bd9104db-f0bd-4f57-8244-3cfe58857fdd_200px-JenniferAnistonFeb09.jpg	LOURDES TEREZA	5745523	RAMIREZ	COLQUE	1	1
ADMINISTRATIVO	1	OR	alejandro.lima@bja.gob.bo	5202b276-bfe7-4af5-b3f9-cedf3d755c6e_ernesto.jpg	ALEJANDRO	3119362	LIMA	MALDONADO	1	2
\.


--
-- TOC entry 4393 (class 0 OID 99667)
-- Dependencies: 270
-- Data for Name: provincia; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.provincia (id_provincia, codigo, descripcion, estado, iddepartamento, id_departamento) FROM stdin;
1	01	ABEL ITURRALDE	t	\N	1
2	02	AROMA	t	\N	1
3	03	SAAVEDRA	t	\N	1
4	01	SABAYA	t	\N	2
5	02	CARANGAS	t	\N	2
6	01	ALONSO DE IBÁÑEZ	t	\N	3
7	01	ANICETO ARCE	t	\N	4
8	01	ARANI	t	\N	5
9	01	ABUNÁ	t	\N	6
10	01	ANDRÉS IBÁÑEZ	t	\N	8
11	01	AZURDUY	t	\N	9
12	01	CERCADO	t	\N	7
\.


--
-- TOC entry 4395 (class 0 OID 99673)
-- Dependencies: 272
-- Data for Name: red_salud; Type: TABLE DATA; Schema: nucleo; Owner: desarrollo
--

COPY nucleo.red_salud (id_red_salud, codigo, estado, nombre_red_salud, id_municipio, id_departamento) FROM stdin;
11	01	t	RED URBANA	1	\N
12	02	t	RED RURAL	1	\N
13	01	t	RED FRONTERIZO	8	\N
14	01	t	RED PERIURBANA	2	\N
\.


--
-- TOC entry 4397 (class 0 OID 99679)
-- Dependencies: 274
-- Data for Name: asignacion_titular; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.asignacion_titular (id_asignacion_titular, id_familia, id_titular) FROM stdin;
\.


--
-- TOC entry 4399 (class 0 OID 99683)
-- Dependencies: 276
-- Data for Name: asignaciontitular; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.asignaciontitular (idasignaciontitular, idfamilia, idtitular) FROM stdin;
\.


--
-- TOC entry 4401 (class 0 OID 99687)
-- Dependencies: 278
-- Data for Name: beneficiario; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.beneficiario (codigo_beneficioario, defuncion, idpersona, codigo_beneficiario, departamento, mucicpio, pais, provincia) FROM stdin;
\.


--
-- TOC entry 4402 (class 0 OID 99690)
-- Dependencies: 279
-- Data for Name: centro_atencion; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.centro_atencion (id_centro_atencion, centro_inscripcion, estado, idpersona, id_centro_salud) FROM stdin;
\.


--
-- TOC entry 4404 (class 0 OID 99694)
-- Dependencies: 281
-- Data for Name: control; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.control (id_control, fecha_control, fecha_registro, numero_control, peso, estado_pago, fecha_programada, observaciones, talla, id_trabajo_centro_salud) FROM stdin;
\.


--
-- TOC entry 4406 (class 0 OID 99698)
-- Dependencies: 283
-- Data for Name: control_madre; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.control_madre (id_control) FROM stdin;
\.


--
-- TOC entry 4407 (class 0 OID 99701)
-- Dependencies: 284
-- Data for Name: control_menor; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.control_menor (desnutricion_aguda, desnutricion_cronica, id_control) FROM stdin;
\.


--
-- TOC entry 4408 (class 0 OID 99704)
-- Dependencies: 285
-- Data for Name: corresponsabilidad; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.corresponsabilidad (id_corresponsabilidad, discapacidad, fecha_registro, id_trabajo_centro_salud) FROM stdin;
\.


--
-- TOC entry 4410 (class 0 OID 99708)
-- Dependencies: 287
-- Data for Name: corresponsabilidad_madre; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.corresponsabilidad_madre (aro, diagnostico_cie_10, fecha_ultima_menstruacion, fecha_ultimo_parto, numero_embarazon, talla, id_corresponsabilidad, numero_embarazo) FROM stdin;
\.


--
-- TOC entry 4411 (class 0 OID 99711)
-- Dependencies: 288
-- Data for Name: corresponsabilidad_menor; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.corresponsabilidad_menor (id_corresponsabilidad) FROM stdin;
\.


--
-- TOC entry 4412 (class 0 OID 99714)
-- Dependencies: 289
-- Data for Name: familia; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.familia (id_familia, direccion, estado, nombre_familia, observacion, idtipofamilia) FROM stdin;
\.


--
-- TOC entry 4414 (class 0 OID 99720)
-- Dependencies: 291
-- Data for Name: grupo_familia; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.grupo_familia (id_grupo_familia, estado, idpersona, idfamilia, idparentesco) FROM stdin;
\.


--
-- TOC entry 4416 (class 0 OID 99724)
-- Dependencies: 293
-- Data for Name: grupofamiliar; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.grupofamiliar (idgrupofamiliar, estado, idpersona, idfamilia) FROM stdin;
\.


--
-- TOC entry 4418 (class 0 OID 99728)
-- Dependencies: 295
-- Data for Name: madre; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.madre (idpersona) FROM stdin;
\.


--
-- TOC entry 4419 (class 0 OID 99731)
-- Dependencies: 296
-- Data for Name: menor; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.menor (folio, partida, idpersona, idlocalidad) FROM stdin;
\.


--
-- TOC entry 4420 (class 0 OID 99736)
-- Dependencies: 297
-- Data for Name: parentesco; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.parentesco (id_parentesco, descripcion_parentesco, estado) FROM stdin;
\.


--
-- TOC entry 4422 (class 0 OID 99740)
-- Dependencies: 299
-- Data for Name: tipo_familia; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.tipo_familia (id_tipo_familia, descripcion_tipo_familia, estado) FROM stdin;
\.


--
-- TOC entry 4424 (class 0 OID 99744)
-- Dependencies: 301
-- Data for Name: titular; Type: TABLE DATA; Schema: nucleo_bono; Owner: desarrollo
--

COPY nucleo_bono.titular (idtitular, idpersona, id_titular) FROM stdin;
\.


--
-- TOC entry 4426 (class 0 OID 99748)
-- Dependencies: 303
-- Data for Name: beneficiario_seguimiento; Type: TABLE DATA; Schema: public; Owner: desarrollo
--

COPY public.beneficiario_seguimiento (beneficiario_idbeneficiario, seguimientos_idobservacion) FROM stdin;
\.


--
-- TOC entry 4427 (class 0 OID 99751)
-- Dependencies: 304
-- Data for Name: biometrica_empleado; Type: TABLE DATA; Schema: reloj; Owner: desarrollo
--

COPY reloj.biometrica_empleado (id_biometrica_empleado, clave, codigo, flag, habilitado, privilegio, usuario, idpersona) FROM stdin;
\.


--
-- TOC entry 4429 (class 0 OID 99755)
-- Dependencies: 306
-- Data for Name: marcador_biometrico; Type: TABLE DATA; Schema: reloj; Owner: desarrollo
--

COPY reloj.marcador_biometrico (idmarcador, estado_registro, fecha_creacion, fecha_modificacion, host_creacion, host_modificacion, ip, marca, modelo, nfc, nombre_marcador, pin, puerto, reconocimientodactilar, reconocimientofacial, ubicacion, usuario_creacion, usuario_modificacion, id_piso) FROM stdin;
1	t	2020-09-29 09:00:00	\N	Ninguno	\N	192.168.1.10	ZKTeco	MB160	f	\N	t	4370	t	t	CULTURA	aalvarez	\N	\N
\.


--
-- TOC entry 4431 (class 0 OID 99762)
-- Dependencies: 308
-- Data for Name: marcados; Type: TABLE DATA; Schema: reloj; Owner: desarrollo
--

COPY reloj.marcados (id_marcados, codigo, estado_registro, fecha, hora, ip_marcador_biometrico, idmarcador) FROM stdin;
1	1	t	2021-04-12	22:41:09	192.168.1.10	1
2	1	t	2021-04-12	22:53:17	192.168.1.10	1
3	1	t	2021-04-12	22:53:25	192.168.1.10	1
4	1	t	2021-04-12	22:53:39	192.168.1.10	1
5	3779318	t	2021-04-13	12:27:29	192.168.1.10	1
6	3779318	t	2021-04-13	12:38:11	192.168.1.10	1
7	3779318	t	2021-04-13	14:06:34	192.168.1.10	1
8	3779318	t	2021-04-13	14:06:47	192.168.1.10	1
9	3779318	t	2021-04-13	14:07:11	192.168.1.10	1
10	3779318	t	2021-04-13	14:07:37	192.168.1.10	1
11	3779318	t	2021-04-13	14:08:23	192.168.1.10	1
12	3119362	t	2021-04-13	14:12:01	192.168.1.10	1
13	7345398	t	2021-05-25	12:52:16	192.168.1.10	1
14	7345398	t	2021-05-25	12:55:43	192.168.1.10	1
15	7345398	t	2021-05-25	13:03:15	192.168.1.10	1
16	7345398	t	2021-05-25	13:06:46	192.168.1.10	1
17	7345398	t	2021-05-25	13:09:32	192.168.1.10	1
18	7345398	t	2021-05-25	13:17:04	192.168.1.10	1
19	7345398	t	2021-05-25	13:19:43	192.168.1.10	1
20	3513476	t	2021-05-25	13:23:01	192.168.1.10	1
21	7345398	t	2021-05-25	13:40:09	192.168.1.10	1
22	7345398	t	2021-05-25	13:41:26	192.168.1.10	1
23	7345398	t	2021-05-25	13:43:19	192.168.1.10	1
24	3513476	t	2021-05-25	13:45:42	192.168.1.10	1
25	3513476	t	2021-05-25	13:46:57	192.168.1.10	1
26	7345398	t	2021-05-25	14:24:26	192.168.1.10	1
27	4074434	t	2021-05-25	14:32:22	192.168.1.10	1
28	4074434	t	2021-05-25	14:36:35	192.168.1.10	1
29	7345398	t	2021-05-25	16:18:33	192.168.1.10	1
30	7345398	t	2021-05-25	16:26:53	192.168.1.10	1
31	7345398	t	2021-05-25	16:36:14	192.168.1.10	1
32	7345398	t	2021-05-26	08:39:06	192.168.1.10	1
33	7345398	t	2021-05-26	10:31:29	192.168.1.10	1
34	7345398	t	2021-05-26	13:58:19	192.168.1.10	1
35	7345398	t	2021-05-26	14:06:10	192.168.1.10	1
36	7345398	t	2021-05-26	16:30:26	192.168.1.10	1
37	7345398	t	2021-05-27	08:33:14	192.168.1.10	1
38	7345398	t	2021-05-27	16:13:00	192.168.1.10	1
39	7345398	t	2021-05-28	14:01:46	192.168.1.10	1
40	7345398	t	2021-05-28	14:04:15	192.168.1.10	1
41	7345398	t	2021-05-28	14:09:57	192.168.1.10	1
42	4074434	t	2021-05-28	14:14:41	192.168.1.10	1
43	3513476	t	2021-05-28	16:13:44	192.168.1.10	1
44	7345398	t	2021-05-29	19:15:29	192.168.1.10	1
45	3119362	t	2021-05-29	19:21:21	192.168.1.10	1
46	3119362	t	2021-05-29	19:21:42	192.168.1.10	1
47	3119362	t	2021-05-29	19:24:14	192.168.1.10	1
48	3119362	t	2021-05-29	19:29:06	192.168.1.10	1
\.


--
-- TOC entry 4433 (class 0 OID 99767)
-- Dependencies: 310
-- Data for Name: registro_facial_biometrica; Type: TABLE DATA; Schema: reloj; Owner: desarrollo
--

COPY reloj.registro_facial_biometrica (id_registro_facial_bio_long, face, longitud_face, id_biometrica_empleado) FROM stdin;
\.


--
-- TOC entry 4435 (class 0 OID 99773)
-- Dependencies: 312
-- Data for Name: registro_huella_biometrica; Type: TABLE DATA; Schema: reloj; Owner: desarrollo
--

COPY reloj.registro_huella_biometrica (id_registro_huella_biometrica, huella, indice, lingitud_huella, id_biometrica_empleado) FROM stdin;
\.


--
-- TOC entry 4437 (class 0 OID 99779)
-- Dependencies: 314
-- Data for Name: administrativo; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.administrativo (idpersona, id_oficina) FROM stdin;
3	3
1	3
4	4
\.


--
-- TOC entry 4438 (class 0 OID 99782)
-- Dependencies: 315
-- Data for Name: cas; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.cas (id_cas, anio, codigo, dias, estado, fecha_tramite, mes, nro_tramite, id_file_personal) FROM stdin;
1	1	00125	5	t	2022-03-10	2	78955	7
\.


--
-- TOC entry 4440 (class 0 OID 99786)
-- Dependencies: 317
-- Data for Name: centro_formacion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.centro_formacion (id_centro_formacion, centro_formacion, ciudad, pais) FROM stdin;
4	UNIVERSIDAD TECNICA DE ORURO	ORURO	BOLIVIA
3	UNIVERSIDAD MAYOR DE SAN ANDRES	LA PAZ	BOLIVIA
\.


--
-- TOC entry 4442 (class 0 OID 99792)
-- Dependencies: 319
-- Data for Name: comision_estudio; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.comision_estudio (adjunto, cite, institucion, invitacion, pais, id_justificacion) FROM stdin;
\.


--
-- TOC entry 4443 (class 0 OID 99797)
-- Dependencies: 320
-- Data for Name: condicion_laboral; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.condicion_laboral (id_condicion_laboral, estado, tipo, id_file_personal, idorganigramadetalle) FROM stdin;
9	t	CONTRATO	7	29
10	t	PLANTA	1	67
\.


--
-- TOC entry 4445 (class 0 OID 99801)
-- Dependencies: 322
-- Data for Name: contrato; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.contrato (fecha_creacion, fecha_fin, fecha_inicio, nro_contrato, id_condicion_laboral, id_tipo_contrato) FROM stdin;
2022-05-27	2022-12-31	2022-02-17	C-PBJA-105	9	1
\.


--
-- TOC entry 4446 (class 0 OID 99804)
-- Dependencies: 323
-- Data for Name: curso; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.curso (id_curso, estado, fecha_realizada, tematica, tipo_curso, tipo_participacion, id_file_personal, id_institucion) FROM stdin;
3	ENTREGADO	\N	NO VIOLENCIA CONTRA LA MUJER	CURSO	AUDIENCIA	7	1
\.


--
-- TOC entry 4448 (class 0 OID 99810)
-- Dependencies: 325
-- Data for Name: dependiente; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.dependiente (id_dependiente, apellidos, fecha_nacimiento, nombres, parentesco) FROM stdin;
\.


--
-- TOC entry 4450 (class 0 OID 99814)
-- Dependencies: 327
-- Data for Name: detalle_hora; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.detalle_hora (id_detalle_hora, hora_entrada, hora_salida, id_tipo_horario) FROM stdin;
\.


--
-- TOC entry 4552 (class 0 OID 101059)
-- Dependencies: 429
-- Data for Name: detalle_requisito; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.detalle_requisito (id_detalle_requito, id_parametrica, estado, id_gestion) FROM stdin;
1	3	t	2
2	5	t	2
3	4	t	2
4	6	t	2
6	8	t	2
7	9	t	2
9	11	t	2
8	10	t	2
5	7	f	2
10	12	t	2
\.


--
-- TOC entry 4452 (class 0 OID 99818)
-- Dependencies: 329
-- Data for Name: documento; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.documento (id_documento, estado, fecha_registro, observacion, id_file_personal, id_parametrica) FROM stdin;
\.


--
-- TOC entry 4454 (class 0 OID 99824)
-- Dependencies: 331
-- Data for Name: empleado; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.empleado (celular, codigo, direccion, extension, fecha_nacimiento, telefono, tipo_sangre, idpersona) FROM stdin;
71109586	3119362	CIUDAD DE LA PAZ EL ALTO	OR	1969-12-13	52347	ORH(+)	1
72359982	8643549	BAJO SAN ANTONIO	PT	1990-11-08	\N	ORH(+)	3
7531598	6449404	AVENIDA PRADO	CH	1981-06-16	\N	ORH(+)	4
7536982	5745523	SARRIO KANTUTA CALLE SE/"B" Y "C" N° 12-OR	OR	1986-04-05	\N	ORH(+)	6
\.


--
-- TOC entry 4455 (class 0 OID 99827)
-- Dependencies: 332
-- Data for Name: feriado; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.feriado (id_feriado, descripcion, fecha, id_gestion) FROM stdin;
\.


--
-- TOC entry 4457 (class 0 OID 99831)
-- Dependencies: 334
-- Data for Name: file_personal; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.file_personal (id_file_personal, fecha_creacion, idpersona) FROM stdin;
1	2020-12-16	1
7	2022-05-24	3
8	2022-05-24	4
10	2022-06-02	6
\.


--
-- TOC entry 4459 (class 0 OID 99835)
-- Dependencies: 336
-- Data for Name: genero; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.genero (id_parametrica) FROM stdin;
1
2
\.


--
-- TOC entry 4460 (class 0 OID 99842)
-- Dependencies: 337
-- Data for Name: infraccion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.infraccion (id_infraccion, duracion, fecha, unidad, id_kardex_asistencia, id_tipo_infraccion) FROM stdin;
\.


--
-- TOC entry 4462 (class 0 OID 99846)
-- Dependencies: 339
-- Data for Name: infraestructura; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.infraestructura (id_infraestructura, descripcion, latitud, longitud) FROM stdin;
1	BONO JUANA AZURDUY	-16.505543310211802	-68.13079655170442
2	OFICINA REGIONAL LA PAZ	-16.511128921139356	-68.12649965286256
\.


--
-- TOC entry 4464 (class 0 OID 99850)
-- Dependencies: 341
-- Data for Name: institucion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.institucion (id_institucion, ciudad, institucion, pais) FROM stdin;
1	LA PAZ	EGPP	BOLIVIA
2	LA PAZ	CERCAMP	BOLIVIA
\.


--
-- TOC entry 4466 (class 0 OID 99854)
-- Dependencies: 343
-- Data for Name: justificacion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.justificacion (id_justificacion, estado_justificacion, fecha_inicio, fecha_solicitud, fecha_termino, id_file_personal) FROM stdin;
\.


--
-- TOC entry 4468 (class 0 OID 99858)
-- Dependencies: 345
-- Data for Name: kardex_asistencia; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.kardex_asistencia (id_kardex_asistencia, estado_registro, fecha, hora, idpersona) FROM stdin;
4	t	2021-04-13	14:12:01	1
5	t	2021-05-29	19:21:21	1
6	t	2021-05-29	19:24:14	1
7	t	2021-05-29	19:29:06	1
\.


--
-- TOC entry 4470 (class 0 OID 99862)
-- Dependencies: 347
-- Data for Name: licencia; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.licencia (adjunto, concepto, hora_inicio, hora_termino, mimetype_adjunto, id_justificacion) FROM stdin;
\.


--
-- TOC entry 4471 (class 0 OID 99865)
-- Dependencies: 348
-- Data for Name: limite_permitido; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.limite_permitido (id_limite_permitido, cantidad_maxima, descripcion, dias_para_solicitud, estado, periodo) FROM stdin;
\.


--
-- TOC entry 4473 (class 0 OID 99869)
-- Dependencies: 350
-- Data for Name: medico; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.medico (matricula_colegio_medico, idpersona, id_municipio) FROM stdin;
M-102	6	8
\.


--
-- TOC entry 4474 (class 0 OID 99872)
-- Dependencies: 351
-- Data for Name: memorandum; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.memorandum (id_memorandu, fecha_recepcion, fecha_registro, nombre_archivo, nro_memorandum, id_condicion_laboral, idpersona, id_tipo_memorandum, resumen) FROM stdin;
2	2022-05-27	2022-05-27	\N	MSyD/BJA/COM/349/2020	9	3	2	Llamada de atención por llegar en estado de ebriedad a su puesto de trabajo
\.


--
-- TOC entry 4476 (class 0 OID 99876)
-- Dependencies: 353
-- Data for Name: oficina; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.oficina (id_oficina, descripcion, estado, id_piso) FROM stdin;
1	RECURSOS HUMANOS	t	1
2	OFICINA JURIDICA	t	3
3	OFICINA DE SISTEMAS	t	2
4	OFICINA DE COORDINACION NACIONAL	t	3
\.


--
-- TOC entry 4478 (class 0 OID 99880)
-- Dependencies: 355
-- Data for Name: parametricas; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.parametricas (id_parametrica, abreviatura, descripcion, estado) FROM stdin;
1	F	FEMENINO	t
2	M	MASCULINO	t
3	TPN	TITULO EN PROVICION NACIONAL	t
5	C.N.	CERTIFICADO DE NACIMIENTO	t
4	C.I.	FOTOCOPIA DE CEDULA DE IDENTIDAD	t
6	CNCM	CERTIFICADO DE NO VIOLENCIA CONTRA LA MUJER	t
7	SM	SERVICIO MILITAR (VARONES)	t
8	AAA	ABSTRACTO APORTE AFP	t
9	CDA	CERTIFICADO DE ANTECEDENTES	t
10	CL	CERTIFICADO LEY 078	t
11	CRP	CERTIFICADO RESPONSABILIDAD PUBLICA	t
12	CIA	CERTIFICADO DE IDIOMA AYMARA	t
\.


--
-- TOC entry 4480 (class 0 OID 99884)
-- Dependencies: 357
-- Data for Name: permiso; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.permiso (concepto, hora_inicio, hora_termino, motivo, id_justificacion) FROM stdin;
\.


--
-- TOC entry 4481 (class 0 OID 99887)
-- Dependencies: 358
-- Data for Name: piso; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.piso (id_piso, nombre, id_infraestructura) FROM stdin;
1	Planta baja	1
3	Segundo Piso	1
2	Primer piso	1
4	Planta baja	2
\.


--
-- TOC entry 4483 (class 0 OID 99891)
-- Dependencies: 360
-- Data for Name: planta; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.planta (fecha_finalizacion, id_condicion_laboral) FROM stdin;
\N	10
\.


--
-- TOC entry 4484 (class 0 OID 99894)
-- Dependencies: 361
-- Data for Name: recindir_condicion_laboral; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.recindir_condicion_laboral (id_recindir_condicion_laboral, motivo, id_condicion_laboral) FROM stdin;
\.


--
-- TOC entry 4486 (class 0 OID 99898)
-- Dependencies: 363
-- Data for Name: requisito; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.requisito (id_parametrica) FROM stdin;
3
4
5
6
7
8
9
10
11
12
\.


--
-- TOC entry 4487 (class 0 OID 99901)
-- Dependencies: 364
-- Data for Name: tipo_contrato; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_contrato (id_tipo_contrato, estado, tipo_contrato) FROM stdin;
1	t	EVENTUAL
2	t	CONSULTOR EN LINEA
3	t	UNIPERSONAL
\.


--
-- TOC entry 4489 (class 0 OID 99905)
-- Dependencies: 366
-- Data for Name: tipo_documento; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_documento (id_tipo_documento, tipo_documento, sigla_documento) FROM stdin;
1	CEDULA DE IDENTIDAD	\N
2	PASAPORTE	\N
\.


--
-- TOC entry 4491 (class 0 OID 99909)
-- Dependencies: 368
-- Data for Name: tipo_horario; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_horario (id_tipo_horario, descripcion, domingo, duracion_minutos, estado_tipo_horario, jueves, lunes, martes, miercoles, sabado, viernes, id_tipo_tolerancia) FROM stdin;
\.


--
-- TOC entry 4493 (class 0 OID 99913)
-- Dependencies: 370
-- Data for Name: tipo_infraccion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_infraccion (id_tipo_infraccion, continuidad, descripcion, desde_min, dias, hasta_min, nro_repeticiones, id_tipo_sancion) FROM stdin;
\.


--
-- TOC entry 4495 (class 0 OID 99917)
-- Dependencies: 372
-- Data for Name: tipo_memorandum; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_memorandum (id_tipo_memorandum, descripcion) FROM stdin;
1	DESIGNACION
2	LLAMADA DE ATENCION
\.


--
-- TOC entry 4497 (class 0 OID 99921)
-- Dependencies: 374
-- Data for Name: tipo_sancion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_sancion (id_tipo_sancion, descripcion, dias_haber, estado) FROM stdin;
\.


--
-- TOC entry 4499 (class 0 OID 99925)
-- Dependencies: 376
-- Data for Name: tipo_tolerancia; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.tipo_tolerancia (id_tipo_tolerancia, descripcion, duracion_minutos, estado) FROM stdin;
\.


--
-- TOC entry 4501 (class 0 OID 99929)
-- Dependencies: 378
-- Data for Name: titulo; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.titulo (id_titulo, estado, fechaobtenida, gradoestudio, numerotitulo, pdf, titulo, id_centro_formacion, id_file_personal) FROM stdin;
2	ENTREGADO	2022-06-29	LICENCIADO	T-4589	\N	INGENIERO DE SISTEMAS	4	7
3	ENTREGADO	2014-11-19	TEC. SUPERIOR	TT-125	\N	TEC. SUP. DE SISTEMAS INFORMATICOS	3	7
\.


--
-- TOC entry 4503 (class 0 OID 99935)
-- Dependencies: 380
-- Data for Name: trabajocentrosalud; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.trabajocentrosalud (id_trabajo_centro_salud, base, estado, fecha_culminacion, fecha_inicio) FROM stdin;
\.


--
-- TOC entry 4505 (class 0 OID 99939)
-- Dependencies: 382
-- Data for Name: vacacion; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.vacacion (saldo_actual, saldo_anterior, id_justificacion) FROM stdin;
\.


--
-- TOC entry 4554 (class 0 OID 101073)
-- Dependencies: 431
-- Data for Name: verificacion_requisito; Type: TABLE DATA; Schema: rrhh; Owner: desarrollo
--

COPY rrhh.verificacion_requisito (id_verificacion_requisito, id_detalle_requisito, id_file_personal, id_gestion, estado) FROM stdin;
2	2	7	2	t
3	6	7	2	t
4	8	7	2	t
5	9	7	2	t
6	3	7	2	t
7	4	7	2	t
1	1	7	2	t
8	2	7	1	t
9	7	7	2	t
\.


--
-- TOC entry 4506 (class 0 OID 99942)
-- Dependencies: 383
-- Data for Name: menu; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.menu (idmenu, caret, descripcion, estado, fecharegistro, icon, title, idsistema) FROM stdin;
1	t	Creación de Sistemas, Roles y Permisos	t	2020-10-28 00:00:00	fas fa-cog	PERMISO	1
2	t	Administración de Menus y Sub-Menus	t	2020-10-28 00:00:00	fas fa-cogs	MENU	1
3	t	Registro de Usuarios	t	2020-10-28 00:00:00	fas fa-user	PERSONA	1
4	t	Registro de Parametros	t	2020-10-28 00:00:00	fas fa-cog	PARAMETROS	1
5	t	Administración de Marcadores Biometricos	t	2020-10-28 00:00:00	fas fa-hdd	MARCADORES	2
6	t	Lista de todos los marcados del biometrico	t	2020-10-28 00:00:00	fas fa-address-card	LECTURAS REGISTRADAS	2
9	t	Registrar al Personal en Recursos Humanos	t	2020-10-28 00:00:00	fas fa-users	REGISTRO DE PERSONAL	3
10	t	Administracion de licencias, vacaciones, permisos y asistencia del personal	t	2020-10-28 00:00:00	fas fa-university	CONTROL PERSONAL	3
11	t	Informacion y solicitudes necesarias	t	2020-10-28 00:00:00	fas fa-neuter	FUNCIONARIO	3
12	t	Administración de diferentes opciones en el Sistema	t	2020-10-28 00:00:00	fas fa-unlock	ADMINISTRACION	3
14	t	Organización de departamentos, provincias y municipios	t	2022-02-15 15:02:01.188	fas fa-university	ORGANIZACION TERRITORIAL	1
15	t	Creación de centros de salud	t	2022-02-15 17:38:20.715	fas fa-hospital	ORGANIZACION INFRAESTRUCTURA	1
7	t	Se define la Estructura Organizacional	t	2020-10-28 00:00:00	fas fa-hospital	ESTRUCTURA ORGANIZACIONAL	4
8	t	Se define la Escala Salarial	t	2020-10-28 00:00:00	fas fa-industry	Escala Salarial	4
13	t	Administración de Organigrama	t	2020-10-28 00:00:00	fas fa-address-book	ORGANIGRAMA	4
16	t	Ranking de pagos 	t	2020-05-13 00:00:00	fas fa-briefcase	RANKING PAGOS	5
17	t	Seguimiento de activaciones y pagos	t	2020-05-13 00:00:00	fas fa-address-book	SEGUIMIENTO	5
18	t	Reportes del area de planificacion	t	2020-05-13 00:00:00	fas fa-cog	PLANIFICACION	5
19	t	Reportes del programa de las naciones unidas para el desarrollo	t	2020-05-13 00:00:00	fas fa-address-book	PNUD	5
20	t	Registro de Bancarizacion PBJA	t	2022-05-13 00:00:00	fas fa-users	BENEFICIARIOS BJA	6
\.


--
-- TOC entry 4508 (class 0 OID 99946)
-- Dependencies: 385
-- Data for Name: permiso; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.permiso (idpermiso, descripcion, nombre, observacion) FROM stdin;
1	Administrador de Sistemas	ADMIN	s/o
2	uSUARIO COMUN PLANIFICACION	USUARIO PLANIFICACION	\N
\.


--
-- TOC entry 4510 (class 0 OID 99952)
-- Dependencies: 387
-- Data for Name: permisorol; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.permisorol (idpermiso, idrol) FROM stdin;
2	6
2	9
1	1
1	2
1	3
1	6
1	7
1	8
1	5
1	4
\.


--
-- TOC entry 4511 (class 0 OID 99955)
-- Dependencies: 388
-- Data for Name: rol; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.rol (idrol, descripcion, estado, fecharegistro, rol, idsistema) FROM stdin;
1	Administrador del sistema	t	2020-10-28	ROL_REGISTRARSISTEMA_ADMIN	1
2	Administrador del sistema	t	2020-10-28	ROL_APPRELOJ_ADMIN	2
3	Administrador del sistema	t	2020-10-28	ROL_APPRRHH_ADMIN	3
4	Administrador del sistema	t	2020-10-28	ROL_APPEO_ADMIN	4
6	Administrador del sistema	t	2022-05-13	ROL_BANCARIZACION_ADMIN	6
7	Administrador del sistema	t	2022-05-13	ROL_BANCARIZACION_INFORMATICO	6
8	Administrador del sistema	t	2022-05-13	ROL_BANCARIZACION_ESTADISTICO	6
5	Administrador del sistema	t	2022-05-13	ROL_APPPBJAGERENCIAL_ADMIN	5
9	REPORTES DE PLANIFICACION	t	2022-05-13	ROL_APP-PBJAGERENCIAL_PLANIFICACION	5
\.


--
-- TOC entry 4513 (class 0 OID 99959)
-- Dependencies: 390
-- Data for Name: rolsubmenu; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.rolsubmenu (idrol, idsubmenu) FROM stdin;
2	8
2	9
4	10
4	11
4	12
4	13
4	14
4	15
4	16
4	17
4	18
4	19
4	37
4	38
1	1
1	2
1	3
1	4
1	5
1	6
1	7
1	46
1	47
1	48
1	52
1	53
8	70
7	69
6	68
6	69
6	70
9	55
9	56
9	57
9	58
9	59
9	60
9	61
9	62
9	63
9	71
9	82
9	83
9	84
9	85
9	86
5	55
5	56
5	57
5	58
5	59
5	60
5	61
5	64
5	65
5	66
5	67
5	62
5	63
5	71
5	82
5	84
5	83
5	85
5	86
3	20
3	21
3	22
3	23
3	24
3	25
3	26
3	27
3	39
3	28
3	29
3	30
3	31
3	32
3	33
3	34
3	35
3	36
3	87
3	89
\.


--
-- TOC entry 4514 (class 0 OID 99962)
-- Dependencies: 391
-- Data for Name: sistema; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.sistema (idsistema, access_token_validity_seconds, activo, authorities, authorized_grant_types, auto_approve, client_id, client_secret, creado_por, descripcion, fecharegistro, icono, ip_creacion, nombre, refresh_token_validity_seconds, registered_redirect_uri, resource_ids, scope, scoped, secret_required, sigla) FROM stdin;
1	3600	t	\N	password,refresh_token	t	ssoadmin	insanedevil	alima	modulo que administra la configuracion sso	2020-09-21	fas fa-desktop	192.168.12.12	MODULO DE ADMINISTRACION SSO 	3600	desarrollo.bja.gob.bo/app-registrarSistema	oauth2-resource	read,write	f	t	app-registrarSistema
3	3600	t	 	password,refresh_token	t	850c0ad5-4936-4701-a315-aec7eb9cd5a6appRRHH	f6e872ec-befa-40e7-8cca-b4d16260e7a4	admin	Administracion y Control de Recursos Humanos	2020-10-21	fas fa-newspaper	192.168.12.10	Modulo Recursos Humanos	3600	desarrollo.bja.gob.bo/app-rrhh	oauth2-resource	read,write	f	t	app-rrhh
2	3600	t	 	password,refresh_token	t	630e5cc5-fd07-4151-8dfe-c3406b9d8b45appReloj	acb7ad71-5a1e-47a5-b940-c144713b0082	admin	Administración de los Marcadores Biométricos	2020-09-28	fas fa-cog	0:0:0:0:0:0:0:1	Modulo Marcadores Biométricos	3600	desarrollo.bja.gob.bo/app-reloj	oauth2-resource	read,write	f	t	app-reloj
6	3600	t	\N	password,refresh_token	t	6b3c61ae-3626-44d6-83ed-9ab37b5a7343MDB	1b204b0d-f4ee-4802-8334-0f55ce0ce3fd	admin	Administracion y Control Bancarizacion	2022-05-12	fas fa-address-book	127.0.0.1	Modulo Bancarizacion PBJA	3600	desarrollo.bja.gob.bo/app-bancarizacion	oauth2-resource	read,write	f	t	app-bancarizacion
5	3600	t	 	password,refresh_token	t	d01e4144-c049-47b3-9642-d1c584994e74app-pbjaGerencial	2ac0d265-3a96-4ce2-a531-0d26b75e340e	alejandro.lima1	Administracion Gerencial de Reportes pbja	2022-05-13	fas fa-university	192.168.200.198	Modulo Gerencial PBJA	3600	desarrollo.bja.gob.bo/app-pbjaGerencial	oauth2-resource	read,write	f	t	app-pbjaGerencial
4	3600	t	 	password,refresh_token	t	dc139ac1-d10f-468f-a954-e93fe6a3957dappeo	b4ecf674-1779-46b6-b7cc-4452cdd58b04	admin	Administra la Estructura Organica del Ministerio de la presidencia	2020-09-28	fas fa-cog	0:0:0:0:0:0:0:1	Modulo Estructura Organizacional	3600	desarrollo.bja.gob.bo/app-estorganizacion	oauth2-resource	read,write	f	t	app-estorganizacion
\.


--
-- TOC entry 4516 (class 0 OID 99968)
-- Dependencies: 393
-- Data for Name: submenu; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.submenu (idsubmenu, estado, fecharegistro, title, url, idmenu) FROM stdin;
1	t	2020-10-28 00:00:00	Roles	rol	1
2	t	2020-10-28 00:00:00	Permisos	permiso	1
3	t	2020-10-28 00:00:00	Sistemas	sistema	1
4	t	2020-10-28 00:00:00	Menu	menu	2
5	t	2020-10-28 00:00:00	Sub-Menu	submenu	2
6	t	2020-10-28 00:00:00	Personas	persona	3
7	t	2020-10-28 00:00:00	Gestión	gestion	4
8	t	2020-10-28 00:00:00	Marcadores	marcadores	5
9	t	2020-10-28 00:00:00	Marcados	marcados	6
20	t	2020-10-28 00:00:00	Funcionarios	empleado	9
21	t	2020-10-28 00:00:00	File Personal	filepersonal	9
22	t	2020-10-28 00:00:00	Asistencia General	kardexpersonal	10
23	t	2020-10-28 00:00:00	Kardex Licencias	kardexlicencias	11
24	t	2020-10-28 00:00:00	Kardex Permisos	kpermisos	11
25	t	2020-10-28 00:00:00	Kardex Vacación	vacacion	11
26	t	2020-10-28 00:00:00	Solicitud Comisión Estudio	comisionestudio	11
27	t	2020-10-28 00:00:00	Ver Asistencia	kardexfuncionario	11
40	t	2022-02-15 15:03:10.766	Depatamento	departamento	\N
41	t	2022-02-15 15:03:26.389	Depatamento	departamento	\N
42	t	2022-02-15 15:03:26.391	Provincia	provincia	\N
43	t	2022-02-15 15:03:44.075	Depatamento	departamento	\N
44	t	2022-02-15 15:03:44.076	Provincia	provincia	\N
45	t	2022-02-15 15:03:44.078	Municipios	municipio	\N
46	t	2022-02-15 15:03:52.243	Depatamento	departamento	14
47	t	2022-02-15 15:03:52.245	Provincia	provincia	14
48	t	2022-02-15 15:03:52.247	Municipio	municipio	14
49	t	2022-02-15 17:39:02.9	Centro de Salud	centro_salud	\N
50	t	2022-02-15 17:39:23.039	Centro de Salud	centro_salud	\N
51	t	2022-02-15 17:39:23.041	Redes de Salud	red_salud	\N
52	t	2022-02-15 17:39:29.951	Redes de Salud	red_salud	15
53	t	2022-02-15 17:39:29.952	Centros de Salud	centro_salud	15
10	t	2020-10-28 00:00:00	Entidad	entidad	7
11	t	2020-10-28 00:00:00	Dirección Administrativas	direcciones_administrativas	7
12	t	2020-10-28 00:00:00	Unidad Organizacional	unidad_organizacional	7
13	t	2020-10-28 00:00:00	Cargo	cargo	7
14	t	2020-10-28 00:00:00	Puesto	puesto	7
15	t	2020-10-28 00:00:00	Categorias	categoria	8
16	t	2020-10-28 00:00:00	Fuente Financiamiento	fuentefinanciamiento	8
17	t	2020-10-28 00:00:00	Organo Financiador	organofinanciador	8
18	t	2020-10-28 00:00:00	Escala Salarial	escalasalarial	8
19	t	2020-10-28 00:00:00	Detalle Escala Salarial	detalleescalasalarial	8
38	t	2020-10-28 00:00:00	Organigrama	organigrama	13
39	t	2020-10-28 00:00:00	Detalle Organigrama	organigrama_detalle	13
55	t	2022-05-13 00:00:00	Ranking Nacional	rankingPagoNacional	16
56	t	2022-05-13 00:00:00	Ranking por Departamentos	rankingPagoDepartamento	16
57	t	2022-05-13 00:00:00	Ranking por Provincia	rankingPagoProvincia	16
58	t	2022-05-13 00:00:00	Rankingpor Municipio	rankingPagoMunicipio	16
59	t	2022-05-13 00:00:00	Ranking por Red Salud	rankingPagoRedSalud	16
60	t	2022-05-13 00:00:00	Ranking por Establecimiento	rankingPagoEstablecimiento	16
61	t	2022-05-13 00:00:00	Ranking por Medico	rankingPagoMedico	16
64	t	2022-05-13 00:00:00	Planificacion por Departamento	planificacionDepartamento	18
65	t	2022-05-13 00:00:00	Planificacion por Provincia	planificacionProvincia	18
66	t	2022-05-13 00:00:00	Madres Inscritas 	madresInscritas	19
67	t	2022-05-13 00:00:00	Menores Inscritos	menoresInscritos	19
68	t	2022-05-13 00:00:00	Beneficiarios	beneficiario	20
69	t	2022-05-13 00:00:00	Registro Beneficiarios	registrobeneficiario	20
70	t	2022-05-13 00:00:00	Verificacion Beneficiarios	verificacionbeneficiario	20
72	t	2022-05-20 17:30:05.362	Seguimiento Departamento	seguimientoActPagDepartamento	\N
73	t	2022-05-20 17:30:13.122	Seguimiento Departamento	seguimientoActPagDepartamento	\N
62	t	2022-05-13 00:00:00	Controles Madres	controlMadres	17
63	t	2022-05-13 00:00:00	Controles Menores	controlMenores	17
74	t	2022-05-20 17:30:13.123	Seguimiento Provincia	seguimientoActPagProvincia	\N
71	t	2022-05-17 14:35:20.558	Seguimiento General	seguimientoActPagGeneral	17
75	t	2022-05-20 17:30:23.841	Seguimiento Departamento	seguimientoActPagDepartamento	\N
76	t	2022-05-20 17:30:23.845	Seguimiento Provincia	seguimientoActPagProvincia	\N
77	t	2022-05-20 17:30:23.847	Seguimiento Municipio	seguimientoActPagMunicipio	\N
78	t	2022-05-20 17:30:32.813	Seguimiento Departamento	seguimientoActPagDepartamento	\N
79	t	2022-05-20 17:30:32.814	Seguimiento Provincia	seguimientoActPagProvincia	\N
80	t	2022-05-20 17:30:32.815	Seguimiento Municipio	seguimientoActPagMunicipio	\N
81	t	2022-05-20 17:30:32.82	Seguimiento Red Salud	seguimientoActPagRedSalud	\N
82	t	2022-05-20 17:30:41.348	Seguimiento Departamento	seguimientoActPagDepartamento	17
83	t	2022-05-20 17:30:41.349	Seguimiento Provincia	seguimientoActPagProvincia	17
84	t	2022-05-20 17:30:41.349	Seguimiento Municipio	seguimientoActPagMunicipio	17
85	t	2022-05-20 17:30:41.35	Seguimiento Red Salud	seguimientoActPagRedSalud	17
86	t	2022-05-20 17:30:41.351	Seguimiento Establecimiento	seguimientoActPagEstablecimiento	17
88	t	2022-06-07 14:58:01.607	Detalle Requisito	detalleRequisito	\N
28	t	2020-10-28 00:00:00	Infraestructura	infraestructura	12
29	t	2020-10-28 00:00:00	Pisos	piso	12
30	t	2020-10-28 00:00:00	Tipo Documento	tipodocumento	12
31	t	2020-10-28 00:00:00	Tipo Memorandum	tipomemorandum	12
32	t	2020-10-28 00:00:00	Tipo Contrato	tipocontrato	12
33	t	2020-10-28 00:00:00	Centro Formación	centroformacion	12
34	t	2020-10-28 00:00:00	Institución	institucion	12
35	t	2020-10-28 00:00:00	Requisitos	requisito	12
36	t	2020-10-28 00:00:00	Género	genero	12
37	t	2020-10-28 00:00:00	Oficina	oficina	12
87	t	2022-06-06 16:26:52.998	Requisitos Habilitados	requisitosHabilitados	12
89	t	2022-06-07 14:58:17.181	Detalle Requisito	detalleRequisitos	12
\.


--
-- TOC entry 4518 (class 0 OID 99974)
-- Dependencies: 395
-- Data for Name: usuario; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.usuario (idusuario, activo, clave, fecharegistro, usuario, idpersona) FROM stdin;
1	t	$2a$08$sixuq8siFEk0CBpzpwzGNOFtdN4gxq3rFPB8ssGcY7oLe7djtnzjC	2020-10-27	alejandro.lima1	1
\.


--
-- TOC entry 4520 (class 0 OID 99978)
-- Dependencies: 397
-- Data for Name: usuariopermiso; Type: TABLE DATA; Schema: seguridad; Owner: desarrollo
--

COPY seguridad.usuariopermiso (idusuario, idpermiso) FROM stdin;
1	1
\.


--
-- TOC entry 4521 (class 0 OID 99981)
-- Dependencies: 398
-- Data for Name: causa; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.causa (id_causa, descripcion_causa, estado) FROM stdin;
\.


--
-- TOC entry 4523 (class 0 OID 99985)
-- Dependencies: 400
-- Data for Name: control_subsidio; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.control_subsidio (id_control_subsidio, fecha_control, idcontrol, idsubsidio) FROM stdin;
\.


--
-- TOC entry 4525 (class 0 OID 99989)
-- Dependencies: 402
-- Data for Name: convenio_sedem; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.convenio_sedem (id_conveni_sedem, descripcion_convenio, estado) FROM stdin;
\.


--
-- TOC entry 4527 (class 0 OID 99993)
-- Dependencies: 404
-- Data for Name: detalle_causa; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.detalle_causa (id_detalle_causa, idcausa, idprovincia, idsuspencionsubsidio) FROM stdin;
\.


--
-- TOC entry 4529 (class 0 OID 99997)
-- Dependencies: 406
-- Data for Name: detalle_paquete; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.detalle_paquete (id_detalle_paquete, cantidad, estado, idpaquete, idproducto) FROM stdin;
\.


--
-- TOC entry 4531 (class 0 OID 100001)
-- Dependencies: 408
-- Data for Name: entrega_paquete; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.entrega_paquete (id_entrega_paquete, fecha_entrega, hora_entrega, idpaquetehabilitado, idpuntodistribucionsedem) FROM stdin;
\.


--
-- TOC entry 4533 (class 0 OID 100005)
-- Dependencies: 410
-- Data for Name: paquete; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.paquete (id_paquete, descripcion_paquete, estado, idconveniosedem, idtipopaquete) FROM stdin;
\.


--
-- TOC entry 4534 (class 0 OID 100008)
-- Dependencies: 411
-- Data for Name: paquete_departamento; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.paquete_departamento (id_paquete_departamento, estado, iddepartamento, idpaquete) FROM stdin;
\.


--
-- TOC entry 4536 (class 0 OID 100012)
-- Dependencies: 413
-- Data for Name: paquete_habilitado; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.paquete_habilitado (id_paquete_habilitado, idcontrolsubsidio, idpaquete) FROM stdin;
\.


--
-- TOC entry 4539 (class 0 OID 100017)
-- Dependencies: 416
-- Data for Name: producto; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.producto (id_producto, descripcion_producto, estado, unidad) FROM stdin;
\.


--
-- TOC entry 4541 (class 0 OID 100023)
-- Dependencies: 418
-- Data for Name: punto_distribucion_sedem; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.punto_distribucion_sedem (id_punto_distribucion_sedem, direccion, idlocalidad, idtipopuntodistribucion) FROM stdin;
\.


--
-- TOC entry 4543 (class 0 OID 100027)
-- Dependencies: 420
-- Data for Name: subsidio; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.subsidio (id_subsidio, estado, fecha_conclusion, fecha_habilitacion, idcorresponsabilidad) FROM stdin;
\.


--
-- TOC entry 4545 (class 0 OID 100031)
-- Dependencies: 422
-- Data for Name: suspencion_subsidio; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.suspencion_subsidio (id_suspencion_subsidio, comprobante_causal, fecha_suspencion, idsubsidio) FROM stdin;
\.


--
-- TOC entry 4547 (class 0 OID 100035)
-- Dependencies: 424
-- Data for Name: tipo_paquete; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.tipo_paquete (id_tipo_paquete, descripcion_tipo_paquete, estado) FROM stdin;
\.


--
-- TOC entry 4549 (class 0 OID 100039)
-- Dependencies: 426
-- Data for Name: tipo_punto_distribucion; Type: TABLE DATA; Schema: subsidio; Owner: desarrollo
--

COPY subsidio.tipo_punto_distribucion (id_tipo_punto_distribucion, descripcion_tipo_punto_distribucion, estado) FROM stdin;
\.


--
-- TOC entry 4618 (class 0 OID 0)
-- Dependencies: 218
-- Name: beneficiario_idbeneficiario_seq; Type: SEQUENCE SET; Schema: bancarizacion; Owner: desarrollo
--

SELECT pg_catalog.setval('bancarizacion.beneficiario_idbeneficiario_seq', 1, false);


--
-- TOC entry 4619 (class 0 OID 0)
-- Dependencies: 221
-- Name: cuentabancaria_idcuentabancaria_seq; Type: SEQUENCE SET; Schema: bancarizacion; Owner: desarrollo
--

SELECT pg_catalog.setval('bancarizacion.cuentabancaria_idcuentabancaria_seq', 1, false);


--
-- TOC entry 4620 (class 0 OID 0)
-- Dependencies: 223
-- Name: entidadbancaria_identidadbancaria_seq; Type: SEQUENCE SET; Schema: bancarizacion; Owner: desarrollo
--

SELECT pg_catalog.setval('bancarizacion.entidadbancaria_identidadbancaria_seq', 1, false);


--
-- TOC entry 4621 (class 0 OID 0)
-- Dependencies: 225
-- Name: seguimiento_idobservacion_seq; Type: SEQUENCE SET; Schema: bancarizacion; Owner: desarrollo
--

SELECT pg_catalog.setval('bancarizacion.seguimiento_idobservacion_seq', 1, false);


--
-- TOC entry 4622 (class 0 OID 0)
-- Dependencies: 227
-- Name: tipocuenta_idtipocuenta_seq; Type: SEQUENCE SET; Schema: bancarizacion; Owner: desarrollo
--

SELECT pg_catalog.setval('bancarizacion.tipocuenta_idtipocuenta_seq', 1, false);


--
-- TOC entry 4623 (class 0 OID 0)
-- Dependencies: 229
-- Name: verificacion_idverificacion_seq; Type: SEQUENCE SET; Schema: bancarizacion; Owner: desarrollo
--

SELECT pg_catalog.setval('bancarizacion.verificacion_idverificacion_seq', 1, false);


--
-- TOC entry 4624 (class 0 OID 0)
-- Dependencies: 231
-- Name: cargos_idcargo_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.cargos_idcargo_seq', 64, true);


--
-- TOC entry 4625 (class 0 OID 0)
-- Dependencies: 233
-- Name: categorias_idcategoria_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.categorias_idcategoria_seq', 2, true);


--
-- TOC entry 4626 (class 0 OID 0)
-- Dependencies: 235
-- Name: detalle_escala_salarial_id_detalle_escala_salarial_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq', 17, true);


--
-- TOC entry 4627 (class 0 OID 0)
-- Dependencies: 237
-- Name: direccion_administrativa_idda_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.direccion_administrativa_idda_seq', 4, true);


--
-- TOC entry 4628 (class 0 OID 0)
-- Dependencies: 239
-- Name: entidad_identidad_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.entidad_identidad_seq', 2, true);


--
-- TOC entry 4629 (class 0 OID 0)
-- Dependencies: 241
-- Name: escala_salarial_id_escala_salarial_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.escala_salarial_id_escala_salarial_seq', 19, true);


--
-- TOC entry 4630 (class 0 OID 0)
-- Dependencies: 243
-- Name: fuente_financiamiento_id_fuente_financiamiento_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq', 4, true);


--
-- TOC entry 4631 (class 0 OID 0)
-- Dependencies: 246
-- Name: organigrama_detalle_idorganigramadetalle_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq', 693, true);


--
-- TOC entry 4632 (class 0 OID 0)
-- Dependencies: 247
-- Name: organigrama_idorganigrama_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.organigrama_idorganigrama_seq', 5, true);


--
-- TOC entry 4633 (class 0 OID 0)
-- Dependencies: 249
-- Name: organo_financiador_id_organo_financiador_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.organo_financiador_id_organo_financiador_seq', 4, true);


--
-- TOC entry 4634 (class 0 OID 0)
-- Dependencies: 251
-- Name: puestos_idpuesto_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.puestos_idpuesto_seq', 68, true);


--
-- TOC entry 4635 (class 0 OID 0)
-- Dependencies: 253
-- Name: unidad_organizacional_iduo_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: desarrollo
--

SELECT pg_catalog.setval('estructura_organizacional.unidad_organizacional_iduo_seq', 22, true);


--
-- TOC entry 4636 (class 0 OID 0)
-- Dependencies: 255
-- Name: asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.asignacion_redsalud_centrosal_id_asignacion_redsalud_centro_seq', 26, true);


--
-- TOC entry 4637 (class 0 OID 0)
-- Dependencies: 257
-- Name: centro_atencion_id_centro_salud_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.centro_atencion_id_centro_salud_seq', 1, false);


--
-- TOC entry 4638 (class 0 OID 0)
-- Dependencies: 259
-- Name: centro_salud_id_centro_salud_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.centro_salud_id_centro_salud_seq', 25, true);


--
-- TOC entry 4639 (class 0 OID 0)
-- Dependencies: 261
-- Name: departamento_id_departamento_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.departamento_id_departamento_seq', 9, true);


--
-- TOC entry 4640 (class 0 OID 0)
-- Dependencies: 263
-- Name: gestion_id_gestion_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.gestion_id_gestion_seq', 2, true);


--
-- TOC entry 4641 (class 0 OID 0)
-- Dependencies: 265
-- Name: localidad_id_localidad_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.localidad_id_localidad_seq', 1, false);


--
-- TOC entry 4642 (class 0 OID 0)
-- Dependencies: 267
-- Name: municipio_id_municipio_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.municipio_id_municipio_seq', 18, true);


--
-- TOC entry 4643 (class 0 OID 0)
-- Dependencies: 269
-- Name: persona_idpersona_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.persona_idpersona_seq', 6, true);


--
-- TOC entry 4644 (class 0 OID 0)
-- Dependencies: 271
-- Name: provincia_id_provincia_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.provincia_id_provincia_seq', 12, true);


--
-- TOC entry 4645 (class 0 OID 0)
-- Dependencies: 273
-- Name: red_salud_id_red_salud_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo.red_salud_id_red_salud_seq', 14, true);


--
-- TOC entry 4646 (class 0 OID 0)
-- Dependencies: 275
-- Name: asignacion_titular_id_asignacion_titular_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.asignacion_titular_id_asignacion_titular_seq', 1, false);


--
-- TOC entry 4647 (class 0 OID 0)
-- Dependencies: 277
-- Name: asignaciontitular_idasignaciontitular_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.asignaciontitular_idasignaciontitular_seq', 1, false);


--
-- TOC entry 4648 (class 0 OID 0)
-- Dependencies: 280
-- Name: centro_atencion_id_centro_atencion_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.centro_atencion_id_centro_atencion_seq', 1, false);


--
-- TOC entry 4649 (class 0 OID 0)
-- Dependencies: 282
-- Name: control_id_control_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.control_id_control_seq', 1, false);


--
-- TOC entry 4650 (class 0 OID 0)
-- Dependencies: 286
-- Name: corresponsabilidad_id_corresponsabilidad_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.corresponsabilidad_id_corresponsabilidad_seq', 1, false);


--
-- TOC entry 4651 (class 0 OID 0)
-- Dependencies: 290
-- Name: familia_id_familia_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.familia_id_familia_seq', 1, false);


--
-- TOC entry 4652 (class 0 OID 0)
-- Dependencies: 292
-- Name: grupo_familia_id_grupo_familia_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.grupo_familia_id_grupo_familia_seq', 1, false);


--
-- TOC entry 4653 (class 0 OID 0)
-- Dependencies: 294
-- Name: grupofamiliar_idgrupofamiliar_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.grupofamiliar_idgrupofamiliar_seq', 1, false);


--
-- TOC entry 4654 (class 0 OID 0)
-- Dependencies: 298
-- Name: parentesco_id_parentesco_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.parentesco_id_parentesco_seq', 1, false);


--
-- TOC entry 4655 (class 0 OID 0)
-- Dependencies: 300
-- Name: tipo_familia_id_tipo_familia_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.tipo_familia_id_tipo_familia_seq', 1, false);


--
-- TOC entry 4656 (class 0 OID 0)
-- Dependencies: 302
-- Name: titular_idtitular_seq; Type: SEQUENCE SET; Schema: nucleo_bono; Owner: desarrollo
--

SELECT pg_catalog.setval('nucleo_bono.titular_idtitular_seq', 1, false);


--
-- TOC entry 4657 (class 0 OID 0)
-- Dependencies: 305
-- Name: biometrica_empleado_id_biometrica_empleado_seq; Type: SEQUENCE SET; Schema: reloj; Owner: desarrollo
--

SELECT pg_catalog.setval('reloj.biometrica_empleado_id_biometrica_empleado_seq', 2, true);


--
-- TOC entry 4658 (class 0 OID 0)
-- Dependencies: 307
-- Name: marcador_biometrico_idmarcador_seq; Type: SEQUENCE SET; Schema: reloj; Owner: desarrollo
--

SELECT pg_catalog.setval('reloj.marcador_biometrico_idmarcador_seq', 1, true);


--
-- TOC entry 4659 (class 0 OID 0)
-- Dependencies: 309
-- Name: marcados_id_marcados_seq; Type: SEQUENCE SET; Schema: reloj; Owner: desarrollo
--

SELECT pg_catalog.setval('reloj.marcados_id_marcados_seq', 48, true);


--
-- TOC entry 4660 (class 0 OID 0)
-- Dependencies: 311
-- Name: registro_facial_biometrica_id_registro_facial_bio_long_seq; Type: SEQUENCE SET; Schema: reloj; Owner: desarrollo
--

SELECT pg_catalog.setval('reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq', 1, false);


--
-- TOC entry 4661 (class 0 OID 0)
-- Dependencies: 313
-- Name: registro_huella_biometrica_id_registro_huella_biometrica_seq; Type: SEQUENCE SET; Schema: reloj; Owner: desarrollo
--

SELECT pg_catalog.setval('reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq', 1, false);


--
-- TOC entry 4662 (class 0 OID 0)
-- Dependencies: 316
-- Name: cas_id_cas_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.cas_id_cas_seq', 1, true);


--
-- TOC entry 4663 (class 0 OID 0)
-- Dependencies: 318
-- Name: centro_formacion_id_centro_formacion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.centro_formacion_id_centro_formacion_seq', 6, true);


--
-- TOC entry 4664 (class 0 OID 0)
-- Dependencies: 321
-- Name: condicion_laboral_id_condicion_laboral_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.condicion_laboral_id_condicion_laboral_seq', 10, true);


--
-- TOC entry 4665 (class 0 OID 0)
-- Dependencies: 324
-- Name: curso_id_curso_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.curso_id_curso_seq', 3, true);


--
-- TOC entry 4666 (class 0 OID 0)
-- Dependencies: 326
-- Name: dependiente_id_dependiente_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.dependiente_id_dependiente_seq', 1, false);


--
-- TOC entry 4667 (class 0 OID 0)
-- Dependencies: 328
-- Name: detalle_hora_id_detalle_hora_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.detalle_hora_id_detalle_hora_seq', 1, false);


--
-- TOC entry 4668 (class 0 OID 0)
-- Dependencies: 428
-- Name: detalle_requisito_id_detalle_requito_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.detalle_requisito_id_detalle_requito_seq', 10, true);


--
-- TOC entry 4669 (class 0 OID 0)
-- Dependencies: 330
-- Name: documento_id_documento_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.documento_id_documento_seq', 1, false);


--
-- TOC entry 4670 (class 0 OID 0)
-- Dependencies: 333
-- Name: feriado_id_feriado_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.feriado_id_feriado_seq', 1, false);


--
-- TOC entry 4671 (class 0 OID 0)
-- Dependencies: 335
-- Name: file_personal_id_file_personal_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.file_personal_id_file_personal_seq', 10, true);


--
-- TOC entry 4672 (class 0 OID 0)
-- Dependencies: 338
-- Name: infraccion_id_infraccion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.infraccion_id_infraccion_seq', 1, false);


--
-- TOC entry 4673 (class 0 OID 0)
-- Dependencies: 340
-- Name: infraestructura_id_infraestructura_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.infraestructura_id_infraestructura_seq', 2, true);


--
-- TOC entry 4674 (class 0 OID 0)
-- Dependencies: 342
-- Name: institucion_id_institucion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.institucion_id_institucion_seq', 2, true);


--
-- TOC entry 4675 (class 0 OID 0)
-- Dependencies: 344
-- Name: justificacion_id_justificacion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.justificacion_id_justificacion_seq', 1, false);


--
-- TOC entry 4676 (class 0 OID 0)
-- Dependencies: 346
-- Name: kardex_asistencia_id_kardex_asistencia_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.kardex_asistencia_id_kardex_asistencia_seq', 7, true);


--
-- TOC entry 4677 (class 0 OID 0)
-- Dependencies: 349
-- Name: limite_permitido_id_limite_permitido_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.limite_permitido_id_limite_permitido_seq', 1, false);


--
-- TOC entry 4678 (class 0 OID 0)
-- Dependencies: 352
-- Name: memorandum_id_memorandu_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.memorandum_id_memorandu_seq', 2, true);


--
-- TOC entry 4679 (class 0 OID 0)
-- Dependencies: 354
-- Name: oficina_id_oficina_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.oficina_id_oficina_seq', 4, true);


--
-- TOC entry 4680 (class 0 OID 0)
-- Dependencies: 356
-- Name: parametricas_id_parametrica_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.parametricas_id_parametrica_seq', 12, true);


--
-- TOC entry 4681 (class 0 OID 0)
-- Dependencies: 359
-- Name: piso_id_piso_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.piso_id_piso_seq', 4, true);


--
-- TOC entry 4682 (class 0 OID 0)
-- Dependencies: 362
-- Name: recindir_condicion_laboral_id_recindir_condicion_laboral_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq', 5, true);


--
-- TOC entry 4683 (class 0 OID 0)
-- Dependencies: 365
-- Name: tipo_contrato_id_tipo_contrato_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_contrato_id_tipo_contrato_seq', 3, true);


--
-- TOC entry 4684 (class 0 OID 0)
-- Dependencies: 367
-- Name: tipo_documento_id_tipo_documento_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_documento_id_tipo_documento_seq', 2, true);


--
-- TOC entry 4685 (class 0 OID 0)
-- Dependencies: 369
-- Name: tipo_horario_id_tipo_horario_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_horario_id_tipo_horario_seq', 1, false);


--
-- TOC entry 4686 (class 0 OID 0)
-- Dependencies: 371
-- Name: tipo_infraccion_id_tipo_infraccion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_infraccion_id_tipo_infraccion_seq', 1, false);


--
-- TOC entry 4687 (class 0 OID 0)
-- Dependencies: 373
-- Name: tipo_memorandum_id_tipo_memorandum_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_memorandum_id_tipo_memorandum_seq', 2, true);


--
-- TOC entry 4688 (class 0 OID 0)
-- Dependencies: 375
-- Name: tipo_sancion_id_tipo_sancion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_sancion_id_tipo_sancion_seq', 1, false);


--
-- TOC entry 4689 (class 0 OID 0)
-- Dependencies: 377
-- Name: tipo_tolerancia_id_tipo_tolerancia_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.tipo_tolerancia_id_tipo_tolerancia_seq', 1, false);


--
-- TOC entry 4690 (class 0 OID 0)
-- Dependencies: 379
-- Name: titulo_id_titulo_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.titulo_id_titulo_seq', 3, true);


--
-- TOC entry 4691 (class 0 OID 0)
-- Dependencies: 381
-- Name: trabajocentrosalud_id_trabajo_centro_salud_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.trabajocentrosalud_id_trabajo_centro_salud_seq', 1, false);


--
-- TOC entry 4692 (class 0 OID 0)
-- Dependencies: 430
-- Name: verificacion_requisito_id_verificacion_requisito_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: desarrollo
--

SELECT pg_catalog.setval('rrhh.verificacion_requisito_id_verificacion_requisito_seq', 9, true);


--
-- TOC entry 4693 (class 0 OID 0)
-- Dependencies: 384
-- Name: menu_idmenu_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: desarrollo
--

SELECT pg_catalog.setval('seguridad.menu_idmenu_seq', 20, true);


--
-- TOC entry 4694 (class 0 OID 0)
-- Dependencies: 386
-- Name: permiso_idpermiso_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: desarrollo
--

SELECT pg_catalog.setval('seguridad.permiso_idpermiso_seq', 2, true);


--
-- TOC entry 4695 (class 0 OID 0)
-- Dependencies: 389
-- Name: rol_idrol_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: desarrollo
--

SELECT pg_catalog.setval('seguridad.rol_idrol_seq', 9, true);


--
-- TOC entry 4696 (class 0 OID 0)
-- Dependencies: 392
-- Name: sistema_idsistema_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: desarrollo
--

SELECT pg_catalog.setval('seguridad.sistema_idsistema_seq', 4, true);


--
-- TOC entry 4697 (class 0 OID 0)
-- Dependencies: 394
-- Name: submenu_idsubmenu_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: desarrollo
--

SELECT pg_catalog.setval('seguridad.submenu_idsubmenu_seq', 89, true);


--
-- TOC entry 4698 (class 0 OID 0)
-- Dependencies: 396
-- Name: usuario_idusuario_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: desarrollo
--

SELECT pg_catalog.setval('seguridad.usuario_idusuario_seq', 4, true);


--
-- TOC entry 4699 (class 0 OID 0)
-- Dependencies: 399
-- Name: causa_id_causa_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.causa_id_causa_seq', 1, false);


--
-- TOC entry 4700 (class 0 OID 0)
-- Dependencies: 401
-- Name: control_subsidio_id_control_subsidio_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.control_subsidio_id_control_subsidio_seq', 1, false);


--
-- TOC entry 4701 (class 0 OID 0)
-- Dependencies: 403
-- Name: convenio_sedem_id_conveni_sedem_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.convenio_sedem_id_conveni_sedem_seq', 1, false);


--
-- TOC entry 4702 (class 0 OID 0)
-- Dependencies: 405
-- Name: detalle_causa_id_detalle_causa_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.detalle_causa_id_detalle_causa_seq', 1, false);


--
-- TOC entry 4703 (class 0 OID 0)
-- Dependencies: 407
-- Name: detalle_paquete_id_detalle_paquete_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.detalle_paquete_id_detalle_paquete_seq', 1, false);


--
-- TOC entry 4704 (class 0 OID 0)
-- Dependencies: 409
-- Name: entrega_paquete_id_entrega_paquete_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.entrega_paquete_id_entrega_paquete_seq', 1, false);


--
-- TOC entry 4705 (class 0 OID 0)
-- Dependencies: 412
-- Name: paquete_departamento_id_paquete_departamento_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.paquete_departamento_id_paquete_departamento_seq', 1, false);


--
-- TOC entry 4706 (class 0 OID 0)
-- Dependencies: 414
-- Name: paquete_habilitado_id_paquete_habilitado_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.paquete_habilitado_id_paquete_habilitado_seq', 1, false);


--
-- TOC entry 4707 (class 0 OID 0)
-- Dependencies: 415
-- Name: paquete_id_paquete_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.paquete_id_paquete_seq', 1, false);


--
-- TOC entry 4708 (class 0 OID 0)
-- Dependencies: 417
-- Name: producto_id_producto_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.producto_id_producto_seq', 1, false);


--
-- TOC entry 4709 (class 0 OID 0)
-- Dependencies: 419
-- Name: punto_distribucion_sedem_id_punto_distribucion_sedem_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.punto_distribucion_sedem_id_punto_distribucion_sedem_seq', 1, false);


--
-- TOC entry 4710 (class 0 OID 0)
-- Dependencies: 421
-- Name: subsidio_id_subsidio_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.subsidio_id_subsidio_seq', 1, false);


--
-- TOC entry 4711 (class 0 OID 0)
-- Dependencies: 423
-- Name: suspencion_subsidio_id_suspencion_subsidio_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.suspencion_subsidio_id_suspencion_subsidio_seq', 1, false);


--
-- TOC entry 4712 (class 0 OID 0)
-- Dependencies: 425
-- Name: tipo_paquete_id_tipo_paquete_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.tipo_paquete_id_tipo_paquete_seq', 1, false);


--
-- TOC entry 4713 (class 0 OID 0)
-- Dependencies: 427
-- Name: tipo_punto_distribucion_id_tipo_punto_distribucion_seq; Type: SEQUENCE SET; Schema: subsidio; Owner: desarrollo
--

SELECT pg_catalog.setval('subsidio.tipo_punto_distribucion_id_tipo_punto_distribucion_seq', 1, false);


--
-- TOC entry 3811 (class 2606 OID 100100)
-- Name: beneficiario beneficiario_pkey; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.beneficiario
    ADD CONSTRAINT beneficiario_pkey PRIMARY KEY (idbeneficiario);


--
-- TOC entry 3815 (class 2606 OID 100102)
-- Name: cuentabancaria cuentabancaria_pkey; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.cuentabancaria
    ADD CONSTRAINT cuentabancaria_pkey PRIMARY KEY (idcuentabancaria);


--
-- TOC entry 3817 (class 2606 OID 100104)
-- Name: entidadbancaria entidadbancaria_pkey; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.entidadbancaria
    ADD CONSTRAINT entidadbancaria_pkey PRIMARY KEY (identidadbancaria);


--
-- TOC entry 3819 (class 2606 OID 100106)
-- Name: seguimiento seguimiento_pkey; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.seguimiento
    ADD CONSTRAINT seguimiento_pkey PRIMARY KEY (idobservacion);


--
-- TOC entry 3821 (class 2606 OID 100108)
-- Name: tipocuenta tipocuenta_pkey; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.tipocuenta
    ADD CONSTRAINT tipocuenta_pkey PRIMARY KEY (idtipocuenta);


--
-- TOC entry 3813 (class 2606 OID 100110)
-- Name: beneficiario_seguimiento uk_bvly5aejxd53b6mv403vo1uq4; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.beneficiario_seguimiento
    ADD CONSTRAINT uk_bvly5aejxd53b6mv403vo1uq4 UNIQUE (seguimientos_idobservacion);


--
-- TOC entry 3823 (class 2606 OID 100112)
-- Name: verificacion verificacion_pkey; Type: CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.verificacion
    ADD CONSTRAINT verificacion_pkey PRIMARY KEY (idverificacion);


--
-- TOC entry 3825 (class 2606 OID 100114)
-- Name: cargos cargos_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.cargos
    ADD CONSTRAINT cargos_pkey PRIMARY KEY (idcargo);


--
-- TOC entry 3827 (class 2606 OID 100116)
-- Name: categorias categorias_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.categorias
    ADD CONSTRAINT categorias_pkey PRIMARY KEY (idcategoria);


--
-- TOC entry 3829 (class 2606 OID 100118)
-- Name: detalle_escala_salarial detalle_escala_salarial_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT detalle_escala_salarial_pkey PRIMARY KEY (id_detalle_escala_salarial);


--
-- TOC entry 3831 (class 2606 OID 100120)
-- Name: direccion_administrativa direccion_administrativa_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.direccion_administrativa
    ADD CONSTRAINT direccion_administrativa_pkey PRIMARY KEY (idda);


--
-- TOC entry 3833 (class 2606 OID 100122)
-- Name: entidad entidad_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.entidad
    ADD CONSTRAINT entidad_pkey PRIMARY KEY (identidad);


--
-- TOC entry 3835 (class 2606 OID 100124)
-- Name: escala_salarial escala_salarial_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial
    ADD CONSTRAINT escala_salarial_pkey PRIMARY KEY (id_escala_salarial);


--
-- TOC entry 3837 (class 2606 OID 100126)
-- Name: fuente_financiamiento fuente_financiamiento_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.fuente_financiamiento
    ADD CONSTRAINT fuente_financiamiento_pkey PRIMARY KEY (id_fuente_financiamiento);


--
-- TOC entry 3841 (class 2606 OID 100128)
-- Name: organigrama_detalle organigrama_detalle_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT organigrama_detalle_pkey PRIMARY KEY (idorganigramadetalle);


--
-- TOC entry 3839 (class 2606 OID 100130)
-- Name: organigrama organigrama_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama
    ADD CONSTRAINT organigrama_pkey PRIMARY KEY (idorganigrama);


--
-- TOC entry 3843 (class 2606 OID 100132)
-- Name: organo_financiador organo_financiador_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organo_financiador
    ADD CONSTRAINT organo_financiador_pkey PRIMARY KEY (id_organo_financiador);


--
-- TOC entry 3845 (class 2606 OID 100134)
-- Name: puestos puestos_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.puestos
    ADD CONSTRAINT puestos_pkey PRIMARY KEY (idpuesto);


--
-- TOC entry 3847 (class 2606 OID 100136)
-- Name: unidad_organizacional unidad_organizacional_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.unidad_organizacional
    ADD CONSTRAINT unidad_organizacional_pkey PRIMARY KEY (iduo);


--
-- TOC entry 3849 (class 2606 OID 100138)
-- Name: asignacion_redsalud_centrosalud asignacion_redsalud_centrosalud_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.asignacion_redsalud_centrosalud
    ADD CONSTRAINT asignacion_redsalud_centrosalud_pkey PRIMARY KEY (id_asignacion_redsalud_centrosalud);


--
-- TOC entry 3851 (class 2606 OID 100140)
-- Name: centro_atencion centro_atencion_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.centro_atencion
    ADD CONSTRAINT centro_atencion_pkey PRIMARY KEY (id_centro_salud);


--
-- TOC entry 3853 (class 2606 OID 100142)
-- Name: centro_salud centro_salud_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.centro_salud
    ADD CONSTRAINT centro_salud_pkey PRIMARY KEY (id_centro_salud);


--
-- TOC entry 3855 (class 2606 OID 100144)
-- Name: departamento departamento_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.departamento
    ADD CONSTRAINT departamento_pkey PRIMARY KEY (id_departamento);


--
-- TOC entry 3857 (class 2606 OID 100146)
-- Name: gestion gestion_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.gestion
    ADD CONSTRAINT gestion_pkey PRIMARY KEY (id_gestion);


--
-- TOC entry 3859 (class 2606 OID 100148)
-- Name: localidad localidad_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.localidad
    ADD CONSTRAINT localidad_pkey PRIMARY KEY (id_localidad);


--
-- TOC entry 3861 (class 2606 OID 100150)
-- Name: municipio municipio_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.municipio
    ADD CONSTRAINT municipio_pkey PRIMARY KEY (id_municipio);


--
-- TOC entry 3863 (class 2606 OID 100152)
-- Name: persona persona_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.persona
    ADD CONSTRAINT persona_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3865 (class 2606 OID 100154)
-- Name: provincia provincia_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.provincia
    ADD CONSTRAINT provincia_pkey PRIMARY KEY (id_provincia);


--
-- TOC entry 3867 (class 2606 OID 100156)
-- Name: red_salud red_salud_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.red_salud
    ADD CONSTRAINT red_salud_pkey PRIMARY KEY (id_red_salud);


--
-- TOC entry 3869 (class 2606 OID 100158)
-- Name: asignacion_titular asignacion_titular_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.asignacion_titular
    ADD CONSTRAINT asignacion_titular_pkey PRIMARY KEY (id_asignacion_titular);


--
-- TOC entry 3871 (class 2606 OID 100160)
-- Name: asignaciontitular asignaciontitular_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.asignaciontitular
    ADD CONSTRAINT asignaciontitular_pkey PRIMARY KEY (idasignaciontitular);


--
-- TOC entry 3873 (class 2606 OID 100162)
-- Name: beneficiario beneficiario_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.beneficiario
    ADD CONSTRAINT beneficiario_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3875 (class 2606 OID 100164)
-- Name: centro_atencion centro_atencion_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.centro_atencion
    ADD CONSTRAINT centro_atencion_pkey PRIMARY KEY (id_centro_atencion);


--
-- TOC entry 3879 (class 2606 OID 100166)
-- Name: control_madre control_madre_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.control_madre
    ADD CONSTRAINT control_madre_pkey PRIMARY KEY (id_control);


--
-- TOC entry 3881 (class 2606 OID 100168)
-- Name: control_menor control_menor_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.control_menor
    ADD CONSTRAINT control_menor_pkey PRIMARY KEY (id_control);


--
-- TOC entry 3877 (class 2606 OID 100170)
-- Name: control control_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.control
    ADD CONSTRAINT control_pkey PRIMARY KEY (id_control);


--
-- TOC entry 3885 (class 2606 OID 100172)
-- Name: corresponsabilidad_madre corresponsabilidad_madre_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.corresponsabilidad_madre
    ADD CONSTRAINT corresponsabilidad_madre_pkey PRIMARY KEY (id_corresponsabilidad);


--
-- TOC entry 3887 (class 2606 OID 100174)
-- Name: corresponsabilidad_menor corresponsabilidad_menor_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.corresponsabilidad_menor
    ADD CONSTRAINT corresponsabilidad_menor_pkey PRIMARY KEY (id_corresponsabilidad);


--
-- TOC entry 3883 (class 2606 OID 100176)
-- Name: corresponsabilidad corresponsabilidad_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.corresponsabilidad
    ADD CONSTRAINT corresponsabilidad_pkey PRIMARY KEY (id_corresponsabilidad);


--
-- TOC entry 3889 (class 2606 OID 100178)
-- Name: familia familia_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.familia
    ADD CONSTRAINT familia_pkey PRIMARY KEY (id_familia);


--
-- TOC entry 3891 (class 2606 OID 100180)
-- Name: grupo_familia grupo_familia_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupo_familia
    ADD CONSTRAINT grupo_familia_pkey PRIMARY KEY (id_grupo_familia);


--
-- TOC entry 3893 (class 2606 OID 100182)
-- Name: grupofamiliar grupofamiliar_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupofamiliar
    ADD CONSTRAINT grupofamiliar_pkey PRIMARY KEY (idgrupofamiliar);


--
-- TOC entry 3895 (class 2606 OID 100184)
-- Name: madre madre_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.madre
    ADD CONSTRAINT madre_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3897 (class 2606 OID 100186)
-- Name: menor menor_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.menor
    ADD CONSTRAINT menor_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3899 (class 2606 OID 100188)
-- Name: parentesco parentesco_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.parentesco
    ADD CONSTRAINT parentesco_pkey PRIMARY KEY (id_parentesco);


--
-- TOC entry 3901 (class 2606 OID 100190)
-- Name: tipo_familia tipo_familia_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.tipo_familia
    ADD CONSTRAINT tipo_familia_pkey PRIMARY KEY (id_tipo_familia);


--
-- TOC entry 3903 (class 2606 OID 100192)
-- Name: titular titular_pkey; Type: CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.titular
    ADD CONSTRAINT titular_pkey PRIMARY KEY (idtitular);


--
-- TOC entry 3905 (class 2606 OID 100194)
-- Name: beneficiario_seguimiento uk_bvly5aejxd53b6mv403vo1uq4; Type: CONSTRAINT; Schema: public; Owner: desarrollo
--

ALTER TABLE ONLY public.beneficiario_seguimiento
    ADD CONSTRAINT uk_bvly5aejxd53b6mv403vo1uq4 UNIQUE (seguimientos_idobservacion);


--
-- TOC entry 3907 (class 2606 OID 100196)
-- Name: biometrica_empleado biometrica_empleado_pkey; Type: CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.biometrica_empleado
    ADD CONSTRAINT biometrica_empleado_pkey PRIMARY KEY (id_biometrica_empleado);


--
-- TOC entry 3911 (class 2606 OID 100198)
-- Name: marcador_biometrico marcador_biometrico_pkey; Type: CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.marcador_biometrico
    ADD CONSTRAINT marcador_biometrico_pkey PRIMARY KEY (idmarcador);


--
-- TOC entry 3913 (class 2606 OID 100200)
-- Name: marcados marcados_pkey; Type: CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.marcados
    ADD CONSTRAINT marcados_pkey PRIMARY KEY (id_marcados);


--
-- TOC entry 3915 (class 2606 OID 100202)
-- Name: registro_facial_biometrica registro_facial_biometrica_pkey; Type: CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.registro_facial_biometrica
    ADD CONSTRAINT registro_facial_biometrica_pkey PRIMARY KEY (id_registro_facial_bio_long);


--
-- TOC entry 3917 (class 2606 OID 100204)
-- Name: registro_huella_biometrica registro_huella_biometrica_pkey; Type: CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.registro_huella_biometrica
    ADD CONSTRAINT registro_huella_biometrica_pkey PRIMARY KEY (id_registro_huella_biometrica);


--
-- TOC entry 3909 (class 2606 OID 100206)
-- Name: biometrica_empleado uk_idnbwnyqw6o68q1x4vf4gcmhh; Type: CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.biometrica_empleado
    ADD CONSTRAINT uk_idnbwnyqw6o68q1x4vf4gcmhh UNIQUE (codigo);


--
-- TOC entry 3919 (class 2606 OID 100208)
-- Name: administrativo administrativo_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.administrativo
    ADD CONSTRAINT administrativo_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3921 (class 2606 OID 100210)
-- Name: cas cas_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.cas
    ADD CONSTRAINT cas_pkey PRIMARY KEY (id_cas);


--
-- TOC entry 3923 (class 2606 OID 100212)
-- Name: centro_formacion centro_formacion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.centro_formacion
    ADD CONSTRAINT centro_formacion_pkey PRIMARY KEY (id_centro_formacion);


--
-- TOC entry 3925 (class 2606 OID 100214)
-- Name: comision_estudio comision_estudio_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.comision_estudio
    ADD CONSTRAINT comision_estudio_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 3927 (class 2606 OID 100216)
-- Name: condicion_laboral condicion_laboral_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.condicion_laboral
    ADD CONSTRAINT condicion_laboral_pkey PRIMARY KEY (id_condicion_laboral);


--
-- TOC entry 3929 (class 2606 OID 100218)
-- Name: contrato contrato_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.contrato
    ADD CONSTRAINT contrato_pkey PRIMARY KEY (id_condicion_laboral);


--
-- TOC entry 3931 (class 2606 OID 100220)
-- Name: curso curso_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.curso
    ADD CONSTRAINT curso_pkey PRIMARY KEY (id_curso);


--
-- TOC entry 3933 (class 2606 OID 100222)
-- Name: dependiente dependiente_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.dependiente
    ADD CONSTRAINT dependiente_pkey PRIMARY KEY (id_dependiente);


--
-- TOC entry 3935 (class 2606 OID 100224)
-- Name: detalle_hora detalle_hora_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_hora
    ADD CONSTRAINT detalle_hora_pkey PRIMARY KEY (id_detalle_hora);


--
-- TOC entry 4059 (class 2606 OID 101064)
-- Name: detalle_requisito detalle_requisito_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_requisito
    ADD CONSTRAINT detalle_requisito_pkey PRIMARY KEY (id_detalle_requito);


--
-- TOC entry 3937 (class 2606 OID 100226)
-- Name: documento documento_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.documento
    ADD CONSTRAINT documento_pkey PRIMARY KEY (id_documento);


--
-- TOC entry 3939 (class 2606 OID 100228)
-- Name: empleado empleado_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT empleado_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3943 (class 2606 OID 100230)
-- Name: feriado feriado_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.feriado
    ADD CONSTRAINT feriado_pkey PRIMARY KEY (id_feriado);


--
-- TOC entry 3945 (class 2606 OID 100232)
-- Name: file_personal file_personal_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.file_personal
    ADD CONSTRAINT file_personal_pkey PRIMARY KEY (id_file_personal);


--
-- TOC entry 3947 (class 2606 OID 100234)
-- Name: genero genero_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.genero
    ADD CONSTRAINT genero_pkey PRIMARY KEY (id_parametrica);


--
-- TOC entry 3949 (class 2606 OID 100238)
-- Name: infraccion infraccion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.infraccion
    ADD CONSTRAINT infraccion_pkey PRIMARY KEY (id_infraccion);


--
-- TOC entry 3951 (class 2606 OID 100240)
-- Name: infraestructura infraestructura_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.infraestructura
    ADD CONSTRAINT infraestructura_pkey PRIMARY KEY (id_infraestructura);


--
-- TOC entry 3953 (class 2606 OID 100242)
-- Name: institucion institucion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.institucion
    ADD CONSTRAINT institucion_pkey PRIMARY KEY (id_institucion);


--
-- TOC entry 3955 (class 2606 OID 100244)
-- Name: justificacion justificacion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.justificacion
    ADD CONSTRAINT justificacion_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 3957 (class 2606 OID 100246)
-- Name: kardex_asistencia kardex_asistencia_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.kardex_asistencia
    ADD CONSTRAINT kardex_asistencia_pkey PRIMARY KEY (id_kardex_asistencia);


--
-- TOC entry 3959 (class 2606 OID 100248)
-- Name: licencia licencia_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.licencia
    ADD CONSTRAINT licencia_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 3961 (class 2606 OID 100250)
-- Name: limite_permitido limite_permitido_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.limite_permitido
    ADD CONSTRAINT limite_permitido_pkey PRIMARY KEY (id_limite_permitido);


--
-- TOC entry 3963 (class 2606 OID 100252)
-- Name: medico medico_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.medico
    ADD CONSTRAINT medico_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 3965 (class 2606 OID 100254)
-- Name: memorandum memorandum_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT memorandum_pkey PRIMARY KEY (id_memorandu);


--
-- TOC entry 3967 (class 2606 OID 100256)
-- Name: oficina oficina_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.oficina
    ADD CONSTRAINT oficina_pkey PRIMARY KEY (id_oficina);


--
-- TOC entry 3969 (class 2606 OID 100258)
-- Name: parametricas parametricas_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.parametricas
    ADD CONSTRAINT parametricas_pkey PRIMARY KEY (id_parametrica);


--
-- TOC entry 3971 (class 2606 OID 100260)
-- Name: permiso permiso_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.permiso
    ADD CONSTRAINT permiso_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 3973 (class 2606 OID 100262)
-- Name: piso piso_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.piso
    ADD CONSTRAINT piso_pkey PRIMARY KEY (id_piso);


--
-- TOC entry 3975 (class 2606 OID 100264)
-- Name: planta planta_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.planta
    ADD CONSTRAINT planta_pkey PRIMARY KEY (id_condicion_laboral);


--
-- TOC entry 3977 (class 2606 OID 100266)
-- Name: recindir_condicion_laboral recindir_condicion_laboral_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.recindir_condicion_laboral
    ADD CONSTRAINT recindir_condicion_laboral_pkey PRIMARY KEY (id_recindir_condicion_laboral);


--
-- TOC entry 3979 (class 2606 OID 100268)
-- Name: requisito requisito_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.requisito
    ADD CONSTRAINT requisito_pkey PRIMARY KEY (id_parametrica);


--
-- TOC entry 3981 (class 2606 OID 100270)
-- Name: tipo_contrato tipo_contrato_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_contrato
    ADD CONSTRAINT tipo_contrato_pkey PRIMARY KEY (id_tipo_contrato);


--
-- TOC entry 3983 (class 2606 OID 100272)
-- Name: tipo_documento tipo_documento_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_documento
    ADD CONSTRAINT tipo_documento_pkey PRIMARY KEY (id_tipo_documento);


--
-- TOC entry 3985 (class 2606 OID 100274)
-- Name: tipo_horario tipo_horario_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_horario
    ADD CONSTRAINT tipo_horario_pkey PRIMARY KEY (id_tipo_horario);


--
-- TOC entry 3987 (class 2606 OID 100276)
-- Name: tipo_infraccion tipo_infraccion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_infraccion
    ADD CONSTRAINT tipo_infraccion_pkey PRIMARY KEY (id_tipo_infraccion);


--
-- TOC entry 3989 (class 2606 OID 100278)
-- Name: tipo_memorandum tipo_memorandum_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_memorandum
    ADD CONSTRAINT tipo_memorandum_pkey PRIMARY KEY (id_tipo_memorandum);


--
-- TOC entry 3991 (class 2606 OID 100280)
-- Name: tipo_sancion tipo_sancion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_sancion
    ADD CONSTRAINT tipo_sancion_pkey PRIMARY KEY (id_tipo_sancion);


--
-- TOC entry 3993 (class 2606 OID 100282)
-- Name: tipo_tolerancia tipo_tolerancia_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_tolerancia
    ADD CONSTRAINT tipo_tolerancia_pkey PRIMARY KEY (id_tipo_tolerancia);


--
-- TOC entry 3995 (class 2606 OID 100284)
-- Name: titulo titulo_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.titulo
    ADD CONSTRAINT titulo_pkey PRIMARY KEY (id_titulo);


--
-- TOC entry 3997 (class 2606 OID 100286)
-- Name: trabajocentrosalud trabajocentrosalud_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.trabajocentrosalud
    ADD CONSTRAINT trabajocentrosalud_pkey PRIMARY KEY (id_trabajo_centro_salud);


--
-- TOC entry 3941 (class 2606 OID 100288)
-- Name: empleado uk_fing7v2pjf9e4u0x5aio8whdb; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT uk_fing7v2pjf9e4u0x5aio8whdb UNIQUE (codigo);


--
-- TOC entry 3999 (class 2606 OID 100290)
-- Name: vacacion vacacion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.vacacion
    ADD CONSTRAINT vacacion_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 4061 (class 2606 OID 101078)
-- Name: verificacion_requisito verificacion_requisito_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.verificacion_requisito
    ADD CONSTRAINT verificacion_requisito_pkey PRIMARY KEY (id_verificacion_requisito);


--
-- TOC entry 4001 (class 2606 OID 100292)
-- Name: menu menu_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.menu
    ADD CONSTRAINT menu_pkey PRIMARY KEY (idmenu);


--
-- TOC entry 4003 (class 2606 OID 100294)
-- Name: permiso permiso_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.permiso
    ADD CONSTRAINT permiso_pkey PRIMARY KEY (idpermiso);


--
-- TOC entry 4007 (class 2606 OID 100296)
-- Name: rol rol_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.rol
    ADD CONSTRAINT rol_pkey PRIMARY KEY (idrol);


--
-- TOC entry 4011 (class 2606 OID 100298)
-- Name: sistema sistema_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT sistema_pkey PRIMARY KEY (idsistema);


--
-- TOC entry 4021 (class 2606 OID 100300)
-- Name: submenu submenu_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.submenu
    ADD CONSTRAINT submenu_pkey PRIMARY KEY (idsubmenu);


--
-- TOC entry 4005 (class 2606 OID 100302)
-- Name: permisorol uk2dovo3emrn4slwl6gl3pgs9it; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.permisorol
    ADD CONSTRAINT uk2dovo3emrn4slwl6gl3pgs9it UNIQUE (idpermiso, idrol);


--
-- TOC entry 4027 (class 2606 OID 100304)
-- Name: usuariopermiso uk5ij69b9ahx65dv6c2ctdgs15m; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuariopermiso
    ADD CONSTRAINT uk5ij69b9ahx65dv6c2ctdgs15m UNIQUE (idusuario, idpermiso);


--
-- TOC entry 4013 (class 2606 OID 100306)
-- Name: sistema uk_18nkm043oc1s20um3ohhy8sxi; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_18nkm043oc1s20um3ohhy8sxi UNIQUE (client_id);


--
-- TOC entry 4015 (class 2606 OID 100308)
-- Name: sistema uk_4ji81s4bu1dgply4a4ayme7dj; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_4ji81s4bu1dgply4a4ayme7dj UNIQUE (nombre);


--
-- TOC entry 4017 (class 2606 OID 100310)
-- Name: sistema uk_6iqqbwtu4ecd6kjd3xxf7elh4; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_6iqqbwtu4ecd6kjd3xxf7elh4 UNIQUE (sigla);


--
-- TOC entry 4023 (class 2606 OID 100312)
-- Name: usuario uk_i02kr8ui5pqddyd7pkm3v4jbt; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuario
    ADD CONSTRAINT uk_i02kr8ui5pqddyd7pkm3v4jbt UNIQUE (usuario);


--
-- TOC entry 4019 (class 2606 OID 100314)
-- Name: sistema uk_iafilp7tamkd2v1p8rjdqwjl1; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_iafilp7tamkd2v1p8rjdqwjl1 UNIQUE (client_secret);


--
-- TOC entry 4009 (class 2606 OID 100316)
-- Name: rolsubmenu ukgwtxf752lrpoltropp6ixy2gp; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.rolsubmenu
    ADD CONSTRAINT ukgwtxf752lrpoltropp6ixy2gp UNIQUE (idrol, idsubmenu);


--
-- TOC entry 4025 (class 2606 OID 100318)
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (idusuario);


--
-- TOC entry 4029 (class 2606 OID 100320)
-- Name: causa causa_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.causa
    ADD CONSTRAINT causa_pkey PRIMARY KEY (id_causa);


--
-- TOC entry 4031 (class 2606 OID 100322)
-- Name: control_subsidio control_subsidio_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.control_subsidio
    ADD CONSTRAINT control_subsidio_pkey PRIMARY KEY (id_control_subsidio);


--
-- TOC entry 4033 (class 2606 OID 100324)
-- Name: convenio_sedem convenio_sedem_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.convenio_sedem
    ADD CONSTRAINT convenio_sedem_pkey PRIMARY KEY (id_conveni_sedem);


--
-- TOC entry 4035 (class 2606 OID 100326)
-- Name: detalle_causa detalle_causa_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_causa
    ADD CONSTRAINT detalle_causa_pkey PRIMARY KEY (id_detalle_causa);


--
-- TOC entry 4037 (class 2606 OID 100328)
-- Name: detalle_paquete detalle_paquete_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_paquete
    ADD CONSTRAINT detalle_paquete_pkey PRIMARY KEY (id_detalle_paquete);


--
-- TOC entry 4039 (class 2606 OID 100330)
-- Name: entrega_paquete entrega_paquete_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.entrega_paquete
    ADD CONSTRAINT entrega_paquete_pkey PRIMARY KEY (id_entrega_paquete);


--
-- TOC entry 4043 (class 2606 OID 100332)
-- Name: paquete_departamento paquete_departamento_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete_departamento
    ADD CONSTRAINT paquete_departamento_pkey PRIMARY KEY (id_paquete_departamento);


--
-- TOC entry 4045 (class 2606 OID 100334)
-- Name: paquete_habilitado paquete_habilitado_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete_habilitado
    ADD CONSTRAINT paquete_habilitado_pkey PRIMARY KEY (id_paquete_habilitado);


--
-- TOC entry 4041 (class 2606 OID 100336)
-- Name: paquete paquete_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete
    ADD CONSTRAINT paquete_pkey PRIMARY KEY (id_paquete);


--
-- TOC entry 4047 (class 2606 OID 100338)
-- Name: producto producto_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.producto
    ADD CONSTRAINT producto_pkey PRIMARY KEY (id_producto);


--
-- TOC entry 4049 (class 2606 OID 100340)
-- Name: punto_distribucion_sedem punto_distribucion_sedem_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.punto_distribucion_sedem
    ADD CONSTRAINT punto_distribucion_sedem_pkey PRIMARY KEY (id_punto_distribucion_sedem);


--
-- TOC entry 4051 (class 2606 OID 100342)
-- Name: subsidio subsidio_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.subsidio
    ADD CONSTRAINT subsidio_pkey PRIMARY KEY (id_subsidio);


--
-- TOC entry 4053 (class 2606 OID 100344)
-- Name: suspencion_subsidio suspencion_subsidio_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.suspencion_subsidio
    ADD CONSTRAINT suspencion_subsidio_pkey PRIMARY KEY (id_suspencion_subsidio);


--
-- TOC entry 4055 (class 2606 OID 100346)
-- Name: tipo_paquete tipo_paquete_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.tipo_paquete
    ADD CONSTRAINT tipo_paquete_pkey PRIMARY KEY (id_tipo_paquete);


--
-- TOC entry 4057 (class 2606 OID 100348)
-- Name: tipo_punto_distribucion tipo_punto_distribucion_pkey; Type: CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.tipo_punto_distribucion
    ADD CONSTRAINT tipo_punto_distribucion_pkey PRIMARY KEY (id_tipo_punto_distribucion);


--
-- TOC entry 4065 (class 2606 OID 100349)
-- Name: cuentabancaria fk20vnf5fo8jm0ib6jt1t6kwryw; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.cuentabancaria
    ADD CONSTRAINT fk20vnf5fo8jm0ib6jt1t6kwryw FOREIGN KEY (id_titular) REFERENCES nucleo_bono.titular(idtitular);


--
-- TOC entry 4070 (class 2606 OID 100354)
-- Name: verificacion fk56hcxropuad92r1t5v1jvy4jf; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.verificacion
    ADD CONSTRAINT fk56hcxropuad92r1t5v1jvy4jf FOREIGN KEY (idcuentabancaria) REFERENCES bancarizacion.cuentabancaria(idcuentabancaria);


--
-- TOC entry 4068 (class 2606 OID 100359)
-- Name: tipocuenta fk8x7ljvq5mo782okb63eh20xd8; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.tipocuenta
    ADD CONSTRAINT fk8x7ljvq5mo782okb63eh20xd8 FOREIGN KEY (id_entidad_bancaria) REFERENCES bancarizacion.entidadbancaria(identidadbancaria);


--
-- TOC entry 4066 (class 2606 OID 100364)
-- Name: seguimiento fkbsk0utq6j1t4yhax9xchrbisj; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.seguimiento
    ADD CONSTRAINT fkbsk0utq6j1t4yhax9xchrbisj FOREIGN KEY (idverificacion) REFERENCES bancarizacion.verificacion(idverificacion);


--
-- TOC entry 4069 (class 2606 OID 100369)
-- Name: tipocuenta fkcw4rljwynsml1k7kjkigqjn32; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.tipocuenta
    ADD CONSTRAINT fkcw4rljwynsml1k7kjkigqjn32 FOREIGN KEY (identidadbancaria) REFERENCES bancarizacion.entidadbancaria(identidadbancaria);


--
-- TOC entry 4062 (class 2606 OID 100374)
-- Name: beneficiario_seguimiento fkfqg64xblt935rmy343tpy53g5; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.beneficiario_seguimiento
    ADD CONSTRAINT fkfqg64xblt935rmy343tpy53g5 FOREIGN KEY (beneficiariobancarizacion_idbeneficiario) REFERENCES bancarizacion.beneficiario(idbeneficiario);


--
-- TOC entry 4063 (class 2606 OID 100379)
-- Name: beneficiario_seguimiento fkl2qn4myxm2vkbcve90ukornnr; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.beneficiario_seguimiento
    ADD CONSTRAINT fkl2qn4myxm2vkbcve90ukornnr FOREIGN KEY (seguimientos_idobservacion) REFERENCES bancarizacion.seguimiento(idobservacion);


--
-- TOC entry 4064 (class 2606 OID 100384)
-- Name: beneficiario_seguimiento fkm8k6ty2n010r9704x93ksrgsd; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.beneficiario_seguimiento
    ADD CONSTRAINT fkm8k6ty2n010r9704x93ksrgsd FOREIGN KEY (beneficiario_idbeneficiario) REFERENCES bancarizacion.beneficiario(idbeneficiario);


--
-- TOC entry 4071 (class 2606 OID 100389)
-- Name: verificacion fkmlwgxbhu0e7psle6xgcwucdd2; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.verificacion
    ADD CONSTRAINT fkmlwgxbhu0e7psle6xgcwucdd2 FOREIGN KEY (id_cuenta_bancaria) REFERENCES bancarizacion.cuentabancaria(idcuentabancaria);


--
-- TOC entry 4072 (class 2606 OID 100394)
-- Name: verificacion fkp3tp9mxi7v1j0wel2abw9loa3; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.verificacion
    ADD CONSTRAINT fkp3tp9mxi7v1j0wel2abw9loa3 FOREIGN KEY (idtipocuenta) REFERENCES bancarizacion.tipocuenta(idtipocuenta);


--
-- TOC entry 4067 (class 2606 OID 100399)
-- Name: seguimiento fkruu6mnfa07aev82q7wc8wa5ku; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.seguimiento
    ADD CONSTRAINT fkruu6mnfa07aev82q7wc8wa5ku FOREIGN KEY (id_verificacion) REFERENCES bancarizacion.verificacion(idverificacion);


--
-- TOC entry 4073 (class 2606 OID 100404)
-- Name: verificacion fkruu7iqgrky4skok5krwld8x2d; Type: FK CONSTRAINT; Schema: bancarizacion; Owner: desarrollo
--

ALTER TABLE ONLY bancarizacion.verificacion
    ADD CONSTRAINT fkruu7iqgrky4skok5krwld8x2d FOREIGN KEY (id_tipo_cuenta) REFERENCES bancarizacion.tipocuenta(idtipocuenta);


--
-- TOC entry 4081 (class 2606 OID 100409)
-- Name: organigrama_detalle fk7564j7l591rsu71nh8d0ghn30; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fk7564j7l591rsu71nh8d0ghn30 FOREIGN KEY (idorganigrama) REFERENCES estructura_organizacional.organigrama(idorganigrama);


--
-- TOC entry 4086 (class 2606 OID 100414)
-- Name: unidad_organizacional fka12idapa7e1aebplucxa3tu8a; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.unidad_organizacional
    ADD CONSTRAINT fka12idapa7e1aebplucxa3tu8a FOREIGN KEY (idda) REFERENCES estructura_organizacional.direccion_administrativa(idda);


--
-- TOC entry 4078 (class 2606 OID 100419)
-- Name: escala_salarial fkavw0tpcndtaqk0h9cdeauw25v; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial
    ADD CONSTRAINT fkavw0tpcndtaqk0h9cdeauw25v FOREIGN KEY (id_gestion) REFERENCES nucleo.gestion(id_gestion);


--
-- TOC entry 4074 (class 2606 OID 100424)
-- Name: detalle_escala_salarial fkb0kh14u4ygriqleg5lhm99ew6; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT fkb0kh14u4ygriqleg5lhm99ew6 FOREIGN KEY (idpuesto) REFERENCES estructura_organizacional.puestos(idpuesto);


--
-- TOC entry 4082 (class 2606 OID 100429)
-- Name: organigrama_detalle fkikkbqn3rjbn991bfenxcri3qg; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkikkbqn3rjbn991bfenxcri3qg FOREIGN KEY (idcargo) REFERENCES estructura_organizacional.cargos(idcargo);


--
-- TOC entry 4075 (class 2606 OID 100434)
-- Name: detalle_escala_salarial fkjia4x7c9j89qvipfqkc32hktq; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT fkjia4x7c9j89qvipfqkc32hktq FOREIGN KEY (id_escala_salarial) REFERENCES estructura_organizacional.escala_salarial(id_escala_salarial);


--
-- TOC entry 4085 (class 2606 OID 100439)
-- Name: organo_financiador fklea1qg3k9h2h9dgl6pxgnhdbo; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organo_financiador
    ADD CONSTRAINT fklea1qg3k9h2h9dgl6pxgnhdbo FOREIGN KEY (id_fuente_financiamiento) REFERENCES estructura_organizacional.fuente_financiamiento(id_fuente_financiamiento);


--
-- TOC entry 4079 (class 2606 OID 100444)
-- Name: escala_salarial fkliyor6sge5hr1i8xla8vo7ja6; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial
    ADD CONSTRAINT fkliyor6sge5hr1i8xla8vo7ja6 FOREIGN KEY (id_organo_financiador) REFERENCES estructura_organizacional.organo_financiador(id_organo_financiador);


--
-- TOC entry 4076 (class 2606 OID 100449)
-- Name: detalle_escala_salarial fklunlp6hxy8f6c1j1x9y9qk8b8; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT fklunlp6hxy8f6c1j1x9y9qk8b8 FOREIGN KEY (idcategoria) REFERENCES estructura_organizacional.categorias(idcategoria);


--
-- TOC entry 4083 (class 2606 OID 100454)
-- Name: organigrama_detalle fkmpmb6qeayna8ag55i0xxnq400; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkmpmb6qeayna8ag55i0xxnq400 FOREIGN KEY (iduo) REFERENCES estructura_organizacional.unidad_organizacional(iduo);


--
-- TOC entry 4084 (class 2606 OID 100459)
-- Name: organigrama_detalle fkntutrk4asndiwmk1tinl93b80; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkntutrk4asndiwmk1tinl93b80 FOREIGN KEY (id_detalle_escala_salarial) REFERENCES estructura_organizacional.detalle_escala_salarial(id_detalle_escala_salarial);


--
-- TOC entry 4080 (class 2606 OID 100464)
-- Name: organigrama fkp799h1m5eydrldmgv3mubq330; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.organigrama
    ADD CONSTRAINT fkp799h1m5eydrldmgv3mubq330 FOREIGN KEY (identidad) REFERENCES estructura_organizacional.entidad(identidad);


--
-- TOC entry 4077 (class 2606 OID 100469)
-- Name: direccion_administrativa fkqsgn8i4u3fbodok1ipqhsw7fq; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: desarrollo
--

ALTER TABLE ONLY estructura_organizacional.direccion_administrativa
    ADD CONSTRAINT fkqsgn8i4u3fbodok1ipqhsw7fq FOREIGN KEY (identidad) REFERENCES estructura_organizacional.entidad(identidad);


--
-- TOC entry 4090 (class 2606 OID 100474)
-- Name: centro_salud fk3e6bu1u8dn9euxf1orjkkuo3q; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.centro_salud
    ADD CONSTRAINT fk3e6bu1u8dn9euxf1orjkkuo3q FOREIGN KEY (id_municipio) REFERENCES nucleo.municipio(id_municipio);


--
-- TOC entry 4096 (class 2606 OID 100479)
-- Name: provincia fk6cbbq0bw2kxpe01wojtf54ejr; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.provincia
    ADD CONSTRAINT fk6cbbq0bw2kxpe01wojtf54ejr FOREIGN KEY (iddepartamento) REFERENCES nucleo.departamento(id_departamento);


--
-- TOC entry 4092 (class 2606 OID 100484)
-- Name: municipio fk81ok2frik1psn39lrvj1jdod8; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.municipio
    ADD CONSTRAINT fk81ok2frik1psn39lrvj1jdod8 FOREIGN KEY (id_provincia) REFERENCES nucleo.provincia(id_provincia);


--
-- TOC entry 4097 (class 2606 OID 100489)
-- Name: provincia fkda0y89t9gblsel3gicgs5ebho; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.provincia
    ADD CONSTRAINT fkda0y89t9gblsel3gicgs5ebho FOREIGN KEY (id_departamento) REFERENCES nucleo.departamento(id_departamento);


--
-- TOC entry 4087 (class 2606 OID 100494)
-- Name: asignacion_redsalud_centrosalud fkewgd26vdtu62vgvc79p45l37e; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.asignacion_redsalud_centrosalud
    ADD CONSTRAINT fkewgd26vdtu62vgvc79p45l37e FOREIGN KEY (id_centro_salud) REFERENCES nucleo.centro_salud(id_centro_salud);


--
-- TOC entry 4094 (class 2606 OID 100499)
-- Name: persona fki1djd3oysnrlgn00kho3gdlfj; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.persona
    ADD CONSTRAINT fki1djd3oysnrlgn00kho3gdlfj FOREIGN KEY (id_tipo_documento) REFERENCES rrhh.tipo_documento(id_tipo_documento);


--
-- TOC entry 4098 (class 2606 OID 101033)
-- Name: red_salud fkjo0nr3dl1tmht59furr5lcb4u; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.red_salud
    ADD CONSTRAINT fkjo0nr3dl1tmht59furr5lcb4u FOREIGN KEY (id_municipio) REFERENCES nucleo.municipio(id_municipio);


--
-- TOC entry 4095 (class 2606 OID 100504)
-- Name: persona fkjvoavxc2w38q0hik5uk7km00i; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.persona
    ADD CONSTRAINT fkjvoavxc2w38q0hik5uk7km00i FOREIGN KEY (id_genero) REFERENCES rrhh.genero(id_parametrica);


--
-- TOC entry 4089 (class 2606 OID 100509)
-- Name: centro_atencion fklie3yfe6nrcte3k3f9cvmmm0e; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.centro_atencion
    ADD CONSTRAINT fklie3yfe6nrcte3k3f9cvmmm0e FOREIGN KEY (id_municipio) REFERENCES nucleo.municipio(id_municipio);


--
-- TOC entry 4088 (class 2606 OID 100514)
-- Name: asignacion_redsalud_centrosalud fkm8k5aiu1b926oo3fyxkl39f09; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.asignacion_redsalud_centrosalud
    ADD CONSTRAINT fkm8k5aiu1b926oo3fyxkl39f09 FOREIGN KEY (id_red_salud) REFERENCES nucleo.red_salud(id_red_salud);


--
-- TOC entry 4091 (class 2606 OID 100519)
-- Name: localidad fknrb63i2v9vjolwfscr07oqdd4; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.localidad
    ADD CONSTRAINT fknrb63i2v9vjolwfscr07oqdd4 FOREIGN KEY (idmunicipio) REFERENCES nucleo.municipio(id_municipio);


--
-- TOC entry 4099 (class 2606 OID 101038)
-- Name: red_salud fkp6jptdhvj0uciwf9c7qjewm3i; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.red_salud
    ADD CONSTRAINT fkp6jptdhvj0uciwf9c7qjewm3i FOREIGN KEY (id_departamento) REFERENCES nucleo.departamento(id_departamento);


--
-- TOC entry 4093 (class 2606 OID 100529)
-- Name: municipio fkqdup67yu0gpic7qqktgr87apq; Type: FK CONSTRAINT; Schema: nucleo; Owner: desarrollo
--

ALTER TABLE ONLY nucleo.municipio
    ADD CONSTRAINT fkqdup67yu0gpic7qqktgr87apq FOREIGN KEY (idprovincia) REFERENCES nucleo.provincia(id_provincia);


--
-- TOC entry 4110 (class 2606 OID 100534)
-- Name: corresponsabilidad fk5wi0hjwaysvu3kh0y6xlgi902; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.corresponsabilidad
    ADD CONSTRAINT fk5wi0hjwaysvu3kh0y6xlgi902 FOREIGN KEY (id_trabajo_centro_salud) REFERENCES rrhh.trabajocentrosalud(id_trabajo_centro_salud);


--
-- TOC entry 4100 (class 2606 OID 100539)
-- Name: asignacion_titular fk6xhn8mkxxysrih1ef3e3to0se; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.asignacion_titular
    ADD CONSTRAINT fk6xhn8mkxxysrih1ef3e3to0se FOREIGN KEY (id_titular) REFERENCES nucleo_bono.titular(idtitular);


--
-- TOC entry 4114 (class 2606 OID 100544)
-- Name: grupo_familia fk8ojfviej77g9sn5nk4trd3wbb; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupo_familia
    ADD CONSTRAINT fk8ojfviej77g9sn5nk4trd3wbb FOREIGN KEY (idpersona) REFERENCES nucleo_bono.beneficiario(idpersona);


--
-- TOC entry 4102 (class 2606 OID 100549)
-- Name: asignaciontitular fk9snwal341brv6jco0b1lng2v8; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.asignaciontitular
    ADD CONSTRAINT fk9snwal341brv6jco0b1lng2v8 FOREIGN KEY (idtitular) REFERENCES nucleo_bono.titular(idtitular);


--
-- TOC entry 4122 (class 2606 OID 100554)
-- Name: titular fka3ab5hhrmg0e45pk1gyld5cp4; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.titular
    ADD CONSTRAINT fka3ab5hhrmg0e45pk1gyld5cp4 FOREIGN KEY (idpersona) REFERENCES nucleo.persona(idpersona);


--
-- TOC entry 4113 (class 2606 OID 100559)
-- Name: familia fkcnykeh6jtlg74xnut98hkasni; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.familia
    ADD CONSTRAINT fkcnykeh6jtlg74xnut98hkasni FOREIGN KEY (idtipofamilia) REFERENCES nucleo_bono.tipo_familia(id_tipo_familia);


--
-- TOC entry 4120 (class 2606 OID 100564)
-- Name: menor fkfctpawxjjfdo13tgiygintogv; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.menor
    ADD CONSTRAINT fkfctpawxjjfdo13tgiygintogv FOREIGN KEY (idpersona) REFERENCES nucleo_bono.beneficiario(idpersona);


--
-- TOC entry 4105 (class 2606 OID 100569)
-- Name: centro_atencion fkg3bmq45alrp7qek2gawh22pmc; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.centro_atencion
    ADD CONSTRAINT fkg3bmq45alrp7qek2gawh22pmc FOREIGN KEY (id_centro_salud) REFERENCES nucleo.centro_atencion(id_centro_salud);


--
-- TOC entry 4107 (class 2606 OID 100574)
-- Name: control fkgjlfcpdhmmui9qdcfysjvdfcp; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.control
    ADD CONSTRAINT fkgjlfcpdhmmui9qdcfysjvdfcp FOREIGN KEY (id_trabajo_centro_salud) REFERENCES rrhh.trabajocentrosalud(id_trabajo_centro_salud);


--
-- TOC entry 4115 (class 2606 OID 100579)
-- Name: grupo_familia fkgl44iy7kie5ay3j5cqsjcsfp2; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupo_familia
    ADD CONSTRAINT fkgl44iy7kie5ay3j5cqsjcsfp2 FOREIGN KEY (idparentesco) REFERENCES nucleo_bono.parentesco(id_parentesco);


--
-- TOC entry 4103 (class 2606 OID 100584)
-- Name: asignaciontitular fkkbwsi0rhgg6bmdgmuieuqp56d; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.asignaciontitular
    ADD CONSTRAINT fkkbwsi0rhgg6bmdgmuieuqp56d FOREIGN KEY (idfamilia) REFERENCES nucleo_bono.familia(id_familia);


--
-- TOC entry 4121 (class 2606 OID 100589)
-- Name: menor fkljj3847qrqvo2pmttcaqisnf6; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.menor
    ADD CONSTRAINT fkljj3847qrqvo2pmttcaqisnf6 FOREIGN KEY (idlocalidad) REFERENCES nucleo.localidad(id_localidad);


--
-- TOC entry 4104 (class 2606 OID 100594)
-- Name: beneficiario fkluwkv926fmktmmkcr21bq7jch; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.beneficiario
    ADD CONSTRAINT fkluwkv926fmktmmkcr21bq7jch FOREIGN KEY (idpersona) REFERENCES nucleo.persona(idpersona);


--
-- TOC entry 4108 (class 2606 OID 100599)
-- Name: control_madre fknwo3k95hfso7loe2gyuscp5n5; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.control_madre
    ADD CONSTRAINT fknwo3k95hfso7loe2gyuscp5n5 FOREIGN KEY (id_control) REFERENCES nucleo_bono.control(id_control);


--
-- TOC entry 4111 (class 2606 OID 100604)
-- Name: corresponsabilidad_madre fko7tosd7odthklgx5jkvx204ss; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.corresponsabilidad_madre
    ADD CONSTRAINT fko7tosd7odthklgx5jkvx204ss FOREIGN KEY (id_corresponsabilidad) REFERENCES nucleo_bono.corresponsabilidad(id_corresponsabilidad);


--
-- TOC entry 4101 (class 2606 OID 100609)
-- Name: asignacion_titular fko86t9rrmti729xqpt2qn0jr81; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.asignacion_titular
    ADD CONSTRAINT fko86t9rrmti729xqpt2qn0jr81 FOREIGN KEY (id_familia) REFERENCES nucleo_bono.familia(id_familia);


--
-- TOC entry 4117 (class 2606 OID 100614)
-- Name: grupofamiliar fkobkt3ad2pfuli8a6xu6ck4pe5; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupofamiliar
    ADD CONSTRAINT fkobkt3ad2pfuli8a6xu6ck4pe5 FOREIGN KEY (idfamilia) REFERENCES nucleo_bono.familia(id_familia);


--
-- TOC entry 4119 (class 2606 OID 100619)
-- Name: madre fkohe1aw7xfuto27pja7edny2ox; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.madre
    ADD CONSTRAINT fkohe1aw7xfuto27pja7edny2ox FOREIGN KEY (idpersona) REFERENCES nucleo_bono.beneficiario(idpersona);


--
-- TOC entry 4116 (class 2606 OID 100624)
-- Name: grupo_familia fkq53p3yqsplkcqkjgqs7l29if0; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupo_familia
    ADD CONSTRAINT fkq53p3yqsplkcqkjgqs7l29if0 FOREIGN KEY (idfamilia) REFERENCES nucleo_bono.familia(id_familia);


--
-- TOC entry 4118 (class 2606 OID 100629)
-- Name: grupofamiliar fkq85c4hm28ca8mivaydywcc8l5; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.grupofamiliar
    ADD CONSTRAINT fkq85c4hm28ca8mivaydywcc8l5 FOREIGN KEY (idpersona) REFERENCES nucleo_bono.beneficiario(idpersona);


--
-- TOC entry 4106 (class 2606 OID 100634)
-- Name: centro_atencion fkqwkh8fjm754je7dr3f4y04191; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.centro_atencion
    ADD CONSTRAINT fkqwkh8fjm754je7dr3f4y04191 FOREIGN KEY (idpersona) REFERENCES nucleo_bono.beneficiario(idpersona);


--
-- TOC entry 4109 (class 2606 OID 100639)
-- Name: control_menor fksxbhnc6aoqe63vojii59tnn80; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.control_menor
    ADD CONSTRAINT fksxbhnc6aoqe63vojii59tnn80 FOREIGN KEY (id_control) REFERENCES nucleo_bono.control(id_control);


--
-- TOC entry 4112 (class 2606 OID 100644)
-- Name: corresponsabilidad_menor fktlebgout5m5yp3ckvyc1sqme2; Type: FK CONSTRAINT; Schema: nucleo_bono; Owner: desarrollo
--

ALTER TABLE ONLY nucleo_bono.corresponsabilidad_menor
    ADD CONSTRAINT fktlebgout5m5yp3ckvyc1sqme2 FOREIGN KEY (id_corresponsabilidad) REFERENCES nucleo_bono.corresponsabilidad(id_corresponsabilidad);


--
-- TOC entry 4125 (class 2606 OID 100649)
-- Name: marcados fk1nucdrixnt5m7ad80trk18d4y; Type: FK CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.marcados
    ADD CONSTRAINT fk1nucdrixnt5m7ad80trk18d4y FOREIGN KEY (idmarcador) REFERENCES reloj.marcador_biometrico(idmarcador);


--
-- TOC entry 4127 (class 2606 OID 100654)
-- Name: registro_huella_biometrica fk4uejhwgi7959m5mayor77jpr5; Type: FK CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.registro_huella_biometrica
    ADD CONSTRAINT fk4uejhwgi7959m5mayor77jpr5 FOREIGN KEY (id_biometrica_empleado) REFERENCES reloj.biometrica_empleado(id_biometrica_empleado);


--
-- TOC entry 4123 (class 2606 OID 100659)
-- Name: biometrica_empleado fkg6m7v1xmnyn3ojtovxc2jac4f; Type: FK CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.biometrica_empleado
    ADD CONSTRAINT fkg6m7v1xmnyn3ojtovxc2jac4f FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 4126 (class 2606 OID 100664)
-- Name: registro_facial_biometrica fkinab61t1tdcprbxsssn33owev; Type: FK CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.registro_facial_biometrica
    ADD CONSTRAINT fkinab61t1tdcprbxsssn33owev FOREIGN KEY (id_biometrica_empleado) REFERENCES reloj.biometrica_empleado(id_biometrica_empleado);


--
-- TOC entry 4124 (class 2606 OID 100669)
-- Name: marcador_biometrico fkp07r3mgyhlpdwhodtiakpdwqg; Type: FK CONSTRAINT; Schema: reloj; Owner: desarrollo
--

ALTER TABLE ONLY reloj.marcador_biometrico
    ADD CONSTRAINT fkp07r3mgyhlpdwhodtiakpdwqg FOREIGN KEY (id_piso) REFERENCES rrhh.piso(id_piso);


--
-- TOC entry 4139 (class 2606 OID 100674)
-- Name: documento fk11f4exad44mn503lxsr0fafg2; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.documento
    ADD CONSTRAINT fk11f4exad44mn503lxsr0fafg2 FOREIGN KEY (id_parametrica) REFERENCES rrhh.requisito(id_parametrica);


--
-- TOC entry 4196 (class 2606 OID 101089)
-- Name: detalle_requisito fk1lcia7cdpey3jwcqm36ax9cng; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_requisito
    ADD CONSTRAINT fk1lcia7cdpey3jwcqm36ax9cng FOREIGN KEY (id_gestion) REFERENCES nucleo.gestion(id_gestion);


--
-- TOC entry 4161 (class 2606 OID 100679)
-- Name: tipo_horario fk29rrebk89kk26jblc7v2w8s09; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_horario
    ADD CONSTRAINT fk29rrebk89kk26jblc7v2w8s09 FOREIGN KEY (id_tipo_horario) REFERENCES rrhh.tipo_horario(id_tipo_horario);


--
-- TOC entry 4130 (class 2606 OID 100684)
-- Name: cas fk2nw27jibvwswi1m83w54m0yyq; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.cas
    ADD CONSTRAINT fk2nw27jibvwswi1m83w54m0yyq FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4134 (class 2606 OID 100689)
-- Name: contrato fk39kcipdsdxfggxtae0w0r8od7; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.contrato
    ADD CONSTRAINT fk39kcipdsdxfggxtae0w0r8od7 FOREIGN KEY (id_tipo_contrato) REFERENCES rrhh.tipo_contrato(id_tipo_contrato);


--
-- TOC entry 4198 (class 2606 OID 101084)
-- Name: verificacion_requisito fk4a6k6y9ldfq91j6c0bbcdil2m; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.verificacion_requisito
    ADD CONSTRAINT fk4a6k6y9ldfq91j6c0bbcdil2m FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4199 (class 2606 OID 101098)
-- Name: verificacion_requisito fk4dumns9eddj82eyfeaj4y56rj; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.verificacion_requisito
    ADD CONSTRAINT fk4dumns9eddj82eyfeaj4y56rj FOREIGN KEY (id_gestion) REFERENCES nucleo.gestion(id_gestion);


--
-- TOC entry 4164 (class 2606 OID 100694)
-- Name: titulo fk4lsru5pt03ty9wxt7fb8ak2gr; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.titulo
    ADD CONSTRAINT fk4lsru5pt03ty9wxt7fb8ak2gr FOREIGN KEY (id_centro_formacion) REFERENCES rrhh.centro_formacion(id_centro_formacion);


--
-- TOC entry 4159 (class 2606 OID 100699)
-- Name: recindir_condicion_laboral fk4mxhe3fclrjcu9te72owvcxf8; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.recindir_condicion_laboral
    ADD CONSTRAINT fk4mxhe3fclrjcu9te72owvcxf8 FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 4145 (class 2606 OID 100704)
-- Name: infraccion fk6ewedw0bpcodsgqla8rx0u042; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.infraccion
    ADD CONSTRAINT fk6ewedw0bpcodsgqla8rx0u042 FOREIGN KEY (id_tipo_infraccion) REFERENCES rrhh.tipo_infraccion(id_tipo_infraccion);


--
-- TOC entry 4155 (class 2606 OID 100709)
-- Name: oficina fk6nyt5001eko0g9w59s5oc1vdl; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.oficina
    ADD CONSTRAINT fk6nyt5001eko0g9w59s5oc1vdl FOREIGN KEY (id_piso) REFERENCES rrhh.piso(id_piso);


--
-- TOC entry 4128 (class 2606 OID 101016)
-- Name: administrativo fk851yvsu12u9nevorenudumcyl; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.administrativo
    ADD CONSTRAINT fk851yvsu12u9nevorenudumcyl FOREIGN KEY (id_oficina) REFERENCES rrhh.oficina(id_oficina);


--
-- TOC entry 4144 (class 2606 OID 100714)
-- Name: genero fk89ppmbqu2yacex5807crnqnma; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.genero
    ADD CONSTRAINT fk89ppmbqu2yacex5807crnqnma FOREIGN KEY (id_parametrica) REFERENCES rrhh.parametricas(id_parametrica);


--
-- TOC entry 4166 (class 2606 OID 100719)
-- Name: vacacion fk9ltod4txvpy640fmuld27li6p; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.vacacion
    ADD CONSTRAINT fk9ltod4txvpy640fmuld27li6p FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 4143 (class 2606 OID 100724)
-- Name: file_personal fk9v5up7xtfqm39khkgpcajtsyr; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.file_personal
    ADD CONSTRAINT fk9v5up7xtfqm39khkgpcajtsyr FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 4132 (class 2606 OID 100729)
-- Name: condicion_laboral fkaekxrq6yus57ef44pvuf5r0v1; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.condicion_laboral
    ADD CONSTRAINT fkaekxrq6yus57ef44pvuf5r0v1 FOREIGN KEY (idorganigramadetalle) REFERENCES estructura_organizacional.organigrama_detalle(idorganigramadetalle);


--
-- TOC entry 4200 (class 2606 OID 101079)
-- Name: verificacion_requisito fkaqubb7enpjux77jeq9da9xwu3; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.verificacion_requisito
    ADD CONSTRAINT fkaqubb7enpjux77jeq9da9xwu3 FOREIGN KEY (id_detalle_requisito) REFERENCES rrhh.detalle_requisito(id_detalle_requito);


--
-- TOC entry 4148 (class 2606 OID 100734)
-- Name: kardex_asistencia fkawgi4bhoj7v4mdalnasnct8xs; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.kardex_asistencia
    ADD CONSTRAINT fkawgi4bhoj7v4mdalnasnct8xs FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 4129 (class 2606 OID 100739)
-- Name: administrativo fke6lmlchomvrr48csx5xwmajh0; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.administrativo
    ADD CONSTRAINT fke6lmlchomvrr48csx5xwmajh0 FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 4147 (class 2606 OID 100744)
-- Name: justificacion fkelju5on1u9jx2mctkhjmy2col; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.justificacion
    ADD CONSTRAINT fkelju5on1u9jx2mctkhjmy2col FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4152 (class 2606 OID 100749)
-- Name: memorandum fkeukcl7yoih6njh3b63qo5dnub; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT fkeukcl7yoih6njh3b63qo5dnub FOREIGN KEY (id_tipo_memorandum) REFERENCES rrhh.tipo_memorandum(id_tipo_memorandum);


--
-- TOC entry 4146 (class 2606 OID 100754)
-- Name: infraccion fkew3lvhrl7hjcicpl0wtqrgr68; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.infraccion
    ADD CONSTRAINT fkew3lvhrl7hjcicpl0wtqrgr68 FOREIGN KEY (id_kardex_asistencia) REFERENCES rrhh.kardex_asistencia(id_kardex_asistencia);


--
-- TOC entry 4135 (class 2606 OID 100759)
-- Name: contrato fkfk9glk51vwijqr25bx45u8evq; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.contrato
    ADD CONSTRAINT fkfk9glk51vwijqr25bx45u8evq FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 4160 (class 2606 OID 100764)
-- Name: requisito fkg5po26fwfct2ys09u2lyox8f2; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.requisito
    ADD CONSTRAINT fkg5po26fwfct2ys09u2lyox8f2 FOREIGN KEY (id_parametrica) REFERENCES rrhh.parametricas(id_parametrica);


--
-- TOC entry 4165 (class 2606 OID 100769)
-- Name: titulo fkgwty2im8ttoe6i8wblgn9jvv4; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.titulo
    ADD CONSTRAINT fkgwty2im8ttoe6i8wblgn9jvv4 FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4133 (class 2606 OID 100774)
-- Name: condicion_laboral fkhco63675m6j90kswmp4ip7n5f; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.condicion_laboral
    ADD CONSTRAINT fkhco63675m6j90kswmp4ip7n5f FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4156 (class 2606 OID 100779)
-- Name: permiso fkhn8yesb4ry1u86kmihnnr91oj; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.permiso
    ADD CONSTRAINT fkhn8yesb4ry1u86kmihnnr91oj FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 4153 (class 2606 OID 100784)
-- Name: memorandum fkhyc4yro7ari0963ec82tsfvk5; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT fkhyc4yro7ari0963ec82tsfvk5 FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 4142 (class 2606 OID 101048)
-- Name: feriado fkiquflnrfx1xduq99ao75khfhp; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.feriado
    ADD CONSTRAINT fkiquflnrfx1xduq99ao75khfhp FOREIGN KEY (id_gestion) REFERENCES nucleo.gestion(id_gestion);


--
-- TOC entry 4150 (class 2606 OID 100794)
-- Name: medico fkj4lwqnpa7hl4xxro8j9b94spo; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.medico
    ADD CONSTRAINT fkj4lwqnpa7hl4xxro8j9b94spo FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 4157 (class 2606 OID 100799)
-- Name: piso fkj7ourfgwdhmrxd77gxat35veh; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.piso
    ADD CONSTRAINT fkj7ourfgwdhmrxd77gxat35veh FOREIGN KEY (id_infraestructura) REFERENCES rrhh.infraestructura(id_infraestructura);


--
-- TOC entry 4136 (class 2606 OID 100804)
-- Name: curso fkjumen624lcvrkj47dm3fh1jmb; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.curso
    ADD CONSTRAINT fkjumen624lcvrkj47dm3fh1jmb FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4137 (class 2606 OID 100809)
-- Name: curso fkkmgr997xronjcvm5yjw6vrbm1; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.curso
    ADD CONSTRAINT fkkmgr997xronjcvm5yjw6vrbm1 FOREIGN KEY (id_institucion) REFERENCES rrhh.institucion(id_institucion);


--
-- TOC entry 4141 (class 2606 OID 100814)
-- Name: empleado fkkocvb9aln86rhuu6le2eo2ie1; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT fkkocvb9aln86rhuu6le2eo2ie1 FOREIGN KEY (idpersona) REFERENCES nucleo.persona(idpersona);


--
-- TOC entry 4140 (class 2606 OID 100819)
-- Name: documento fkldmosd18xucdvckn88bcu69gg; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.documento
    ADD CONSTRAINT fkldmosd18xucdvckn88bcu69gg FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 4149 (class 2606 OID 100824)
-- Name: licencia fkmc9p0rh26ko5rnaajlnf0n9th; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.licencia
    ADD CONSTRAINT fkmc9p0rh26ko5rnaajlnf0n9th FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 4154 (class 2606 OID 100829)
-- Name: memorandum fkn7yhganavgtjdoqidsdkeo3v5; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT fkn7yhganavgtjdoqidsdkeo3v5 FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 4197 (class 2606 OID 101065)
-- Name: detalle_requisito fkns6n8ay5w3njbsihafamnnpj9; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_requisito
    ADD CONSTRAINT fkns6n8ay5w3njbsihafamnnpj9 FOREIGN KEY (id_parametrica) REFERENCES rrhh.requisito(id_parametrica);


--
-- TOC entry 4162 (class 2606 OID 100834)
-- Name: tipo_horario fko36bvw8yakd7c0vc3976qjgjj; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_horario
    ADD CONSTRAINT fko36bvw8yakd7c0vc3976qjgjj FOREIGN KEY (id_tipo_tolerancia) REFERENCES rrhh.tipo_tolerancia(id_tipo_tolerancia);


--
-- TOC entry 4138 (class 2606 OID 100844)
-- Name: detalle_hora fkp4ydgjp95fx1nrfird3c20237; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.detalle_hora
    ADD CONSTRAINT fkp4ydgjp95fx1nrfird3c20237 FOREIGN KEY (id_tipo_horario) REFERENCES rrhh.tipo_horario(id_tipo_horario);


--
-- TOC entry 4151 (class 2606 OID 101043)
-- Name: medico fkqlergdv09mwb344uwi5o7b0o5; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.medico
    ADD CONSTRAINT fkqlergdv09mwb344uwi5o7b0o5 FOREIGN KEY (id_municipio) REFERENCES nucleo.municipio(id_municipio);


--
-- TOC entry 4163 (class 2606 OID 100849)
-- Name: tipo_infraccion fkr0njmlevi78skj13yg86eesub; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.tipo_infraccion
    ADD CONSTRAINT fkr0njmlevi78skj13yg86eesub FOREIGN KEY (id_tipo_sancion) REFERENCES rrhh.tipo_sancion(id_tipo_sancion);


--
-- TOC entry 4131 (class 2606 OID 100854)
-- Name: comision_estudio fkrl8xxrqgjb1ns568gtsgpenwc; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.comision_estudio
    ADD CONSTRAINT fkrl8xxrqgjb1ns568gtsgpenwc FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 4158 (class 2606 OID 100864)
-- Name: planta fkthxyq9hh9m343nxs9nk93295t; Type: FK CONSTRAINT; Schema: rrhh; Owner: desarrollo
--

ALTER TABLE ONLY rrhh.planta
    ADD CONSTRAINT fkthxyq9hh9m343nxs9nk93295t FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 4167 (class 2606 OID 100869)
-- Name: menu fk28uvjdwu92etkc704w00l9db8; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.menu
    ADD CONSTRAINT fk28uvjdwu92etkc704w00l9db8 FOREIGN KEY (idsistema) REFERENCES seguridad.sistema(idsistema);


--
-- TOC entry 4175 (class 2606 OID 100874)
-- Name: usuariopermiso fk9r1k4rjus374f6rxxusac103j; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuariopermiso
    ADD CONSTRAINT fk9r1k4rjus374f6rxxusac103j FOREIGN KEY (idusuario) REFERENCES seguridad.usuario(idusuario);


--
-- TOC entry 4171 (class 2606 OID 100879)
-- Name: rolsubmenu fkbtli8ba9y77q8hlg7dvwe546f; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.rolsubmenu
    ADD CONSTRAINT fkbtli8ba9y77q8hlg7dvwe546f FOREIGN KEY (idsubmenu) REFERENCES seguridad.submenu(idsubmenu);


--
-- TOC entry 4176 (class 2606 OID 100884)
-- Name: usuariopermiso fkdax1rnqjqra0xhp2jf8j28bhm; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuariopermiso
    ADD CONSTRAINT fkdax1rnqjqra0xhp2jf8j28bhm FOREIGN KEY (idpermiso) REFERENCES seguridad.permiso(idpermiso);


--
-- TOC entry 4168 (class 2606 OID 100889)
-- Name: permisorol fkfpq30mvv5ci2lw9pbqdw4hvba; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.permisorol
    ADD CONSTRAINT fkfpq30mvv5ci2lw9pbqdw4hvba FOREIGN KEY (idpermiso) REFERENCES seguridad.permiso(idpermiso);


--
-- TOC entry 4173 (class 2606 OID 100894)
-- Name: submenu fkhkyr4plw33naxmpmvewj377al; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.submenu
    ADD CONSTRAINT fkhkyr4plw33naxmpmvewj377al FOREIGN KEY (idmenu) REFERENCES seguridad.menu(idmenu);


--
-- TOC entry 4172 (class 2606 OID 100899)
-- Name: rolsubmenu fkk1btf5erifch5f2gr6u46tu1u; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.rolsubmenu
    ADD CONSTRAINT fkk1btf5erifch5f2gr6u46tu1u FOREIGN KEY (idrol) REFERENCES seguridad.rol(idrol);


--
-- TOC entry 4174 (class 2606 OID 100904)
-- Name: usuario fkljksow7wxxf7ci137cx7so8pj; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.usuario
    ADD CONSTRAINT fkljksow7wxxf7ci137cx7so8pj FOREIGN KEY (idpersona) REFERENCES nucleo.persona(idpersona);


--
-- TOC entry 4169 (class 2606 OID 100909)
-- Name: permisorol fkqrp3irfdmpa20b6mufh6mn4dd; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.permisorol
    ADD CONSTRAINT fkqrp3irfdmpa20b6mufh6mn4dd FOREIGN KEY (idrol) REFERENCES seguridad.rol(idrol);


--
-- TOC entry 4170 (class 2606 OID 100914)
-- Name: rol fktp2x7491loft4ujk1uodjg7l9; Type: FK CONSTRAINT; Schema: seguridad; Owner: desarrollo
--

ALTER TABLE ONLY seguridad.rol
    ADD CONSTRAINT fktp2x7491loft4ujk1uodjg7l9 FOREIGN KEY (idsistema) REFERENCES seguridad.sistema(idsistema);


--
-- TOC entry 4194 (class 2606 OID 100919)
-- Name: subsidio fk12i0wv7wvi7wiqoynuyqixwhy; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.subsidio
    ADD CONSTRAINT fk12i0wv7wvi7wiqoynuyqixwhy FOREIGN KEY (idcorresponsabilidad) REFERENCES nucleo_bono.corresponsabilidad_madre(id_corresponsabilidad);


--
-- TOC entry 4188 (class 2606 OID 100924)
-- Name: paquete_departamento fk3mf9g9ekqe43nvd2n7qqhvera; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete_departamento
    ADD CONSTRAINT fk3mf9g9ekqe43nvd2n7qqhvera FOREIGN KEY (iddepartamento) REFERENCES nucleo.departamento(id_departamento);


--
-- TOC entry 4189 (class 2606 OID 100929)
-- Name: paquete_departamento fk3n6up2u7mpqqeyedup9rttpl5; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete_departamento
    ADD CONSTRAINT fk3n6up2u7mpqqeyedup9rttpl5 FOREIGN KEY (idpaquete) REFERENCES subsidio.paquete(id_paquete);


--
-- TOC entry 4186 (class 2606 OID 100934)
-- Name: paquete fk49wjela4md98jnu4e37svvmo6; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete
    ADD CONSTRAINT fk49wjela4md98jnu4e37svvmo6 FOREIGN KEY (idtipopaquete) REFERENCES subsidio.tipo_paquete(id_tipo_paquete);


--
-- TOC entry 4192 (class 2606 OID 100939)
-- Name: punto_distribucion_sedem fk6iqnrk4almeokd4tq8aw6eyxh; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.punto_distribucion_sedem
    ADD CONSTRAINT fk6iqnrk4almeokd4tq8aw6eyxh FOREIGN KEY (idlocalidad) REFERENCES nucleo.localidad(id_localidad);


--
-- TOC entry 4179 (class 2606 OID 100944)
-- Name: detalle_causa fk73tal7iy9pdpm013aj6okunqd; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_causa
    ADD CONSTRAINT fk73tal7iy9pdpm013aj6okunqd FOREIGN KEY (idcausa) REFERENCES subsidio.causa(id_causa);


--
-- TOC entry 4184 (class 2606 OID 100949)
-- Name: entrega_paquete fk7syxn0a4g28l5uea1hrh4eg0n; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.entrega_paquete
    ADD CONSTRAINT fk7syxn0a4g28l5uea1hrh4eg0n FOREIGN KEY (idpuntodistribucionsedem) REFERENCES subsidio.punto_distribucion_sedem(id_punto_distribucion_sedem);


--
-- TOC entry 4190 (class 2606 OID 100954)
-- Name: paquete_habilitado fk9k0ujtfhb8qw5qdq08b3jdmdf; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete_habilitado
    ADD CONSTRAINT fk9k0ujtfhb8qw5qdq08b3jdmdf FOREIGN KEY (idcontrolsubsidio) REFERENCES subsidio.control_subsidio(id_control_subsidio);


--
-- TOC entry 4180 (class 2606 OID 100959)
-- Name: detalle_causa fkdcr00o9ax0m6k9i3ireaddtcn; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_causa
    ADD CONSTRAINT fkdcr00o9ax0m6k9i3ireaddtcn FOREIGN KEY (idsuspencionsubsidio) REFERENCES subsidio.suspencion_subsidio(id_suspencion_subsidio);


--
-- TOC entry 4187 (class 2606 OID 100964)
-- Name: paquete fkg7jtbahjkd9m8a3calv3t0dwo; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete
    ADD CONSTRAINT fkg7jtbahjkd9m8a3calv3t0dwo FOREIGN KEY (idconveniosedem) REFERENCES subsidio.convenio_sedem(id_conveni_sedem);


--
-- TOC entry 4182 (class 2606 OID 100969)
-- Name: detalle_paquete fkgciljfvnd61rp4vvtkojtvgbj; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_paquete
    ADD CONSTRAINT fkgciljfvnd61rp4vvtkojtvgbj FOREIGN KEY (idpaquete) REFERENCES subsidio.paquete(id_paquete);


--
-- TOC entry 4181 (class 2606 OID 100974)
-- Name: detalle_causa fkgpv13eaas8c3dtmo5vne3xeup; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_causa
    ADD CONSTRAINT fkgpv13eaas8c3dtmo5vne3xeup FOREIGN KEY (idprovincia) REFERENCES nucleo.provincia(id_provincia);


--
-- TOC entry 4185 (class 2606 OID 100979)
-- Name: entrega_paquete fkjc13b4tiycwewp3wjvy6bra4a; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.entrega_paquete
    ADD CONSTRAINT fkjc13b4tiycwewp3wjvy6bra4a FOREIGN KEY (idpaquetehabilitado) REFERENCES subsidio.paquete_habilitado(id_paquete_habilitado);


--
-- TOC entry 4193 (class 2606 OID 100984)
-- Name: punto_distribucion_sedem fkljlkl44mi4jl35yxqttr9tvlo; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.punto_distribucion_sedem
    ADD CONSTRAINT fkljlkl44mi4jl35yxqttr9tvlo FOREIGN KEY (idtipopuntodistribucion) REFERENCES subsidio.tipo_punto_distribucion(id_tipo_punto_distribucion);


--
-- TOC entry 4177 (class 2606 OID 100989)
-- Name: control_subsidio fkmepkwun6surn17eh8wwcix6l2; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.control_subsidio
    ADD CONSTRAINT fkmepkwun6surn17eh8wwcix6l2 FOREIGN KEY (idsubsidio) REFERENCES subsidio.subsidio(id_subsidio);


--
-- TOC entry 4195 (class 2606 OID 100994)
-- Name: suspencion_subsidio fkmr8rla8me579mta9wej9js1hu; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.suspencion_subsidio
    ADD CONSTRAINT fkmr8rla8me579mta9wej9js1hu FOREIGN KEY (idsubsidio) REFERENCES subsidio.subsidio(id_subsidio);


--
-- TOC entry 4191 (class 2606 OID 100999)
-- Name: paquete_habilitado fkn3kbbaaewpk084racavcclyas; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.paquete_habilitado
    ADD CONSTRAINT fkn3kbbaaewpk084racavcclyas FOREIGN KEY (idpaquete) REFERENCES subsidio.paquete(id_paquete);


--
-- TOC entry 4183 (class 2606 OID 101004)
-- Name: detalle_paquete fksf1lfhe318m8m5pil6cqyyd61; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.detalle_paquete
    ADD CONSTRAINT fksf1lfhe318m8m5pil6cqyyd61 FOREIGN KEY (idproducto) REFERENCES subsidio.producto(id_producto);


--
-- TOC entry 4178 (class 2606 OID 101009)
-- Name: control_subsidio fkt2j1t6x579vwrxg1v0o85perl; Type: FK CONSTRAINT; Schema: subsidio; Owner: desarrollo
--

ALTER TABLE ONLY subsidio.control_subsidio
    ADD CONSTRAINT fkt2j1t6x579vwrxg1v0o85perl FOREIGN KEY (idcontrol) REFERENCES nucleo_bono.control_madre(id_control);


-- Completed on 2022-06-08 17:28:38

--
-- PostgreSQL database dump complete
--

