--
-- PostgreSQL database dump
--

-- Dumped from database version 9.5.19
-- Dumped by pg_dump version 10.12

-- Started on 2022-01-28 09:32:34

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
-- TOC entry 8 (class 2615 OID 276214)
-- Name: estructura_organizacional; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA estructura_organizacional;


--
-- TOC entry 9 (class 2615 OID 276215)
-- Name: nucleo; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA nucleo;


--
-- TOC entry 10 (class 2615 OID 276216)
-- Name: reloj; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA reloj;


--
-- TOC entry 11 (class 2615 OID 276217)
-- Name: rrhh; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA rrhh;


--
-- TOC entry 12 (class 2615 OID 276218)
-- Name: seguridad; Type: SCHEMA; Schema: -; Owner: -
--

CREATE SCHEMA seguridad;


--
-- TOC entry 306 (class 1255 OID 276219)
-- Name: actualizar_biometria(integer, integer, integer, boolean, integer, character varying); Type: FUNCTION; Schema: reloj; Owner: -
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


--
-- TOC entry 319 (class 1255 OID 276220)
-- Name: adicion_kardex_funcionario(integer, date, time without time zone, character varying, bigint, bigint); Type: FUNCTION; Schema: reloj; Owner: -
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


--
-- TOC entry 320 (class 1255 OID 276221)
-- Name: insertar_datos_biometrico_empleado(); Type: FUNCTION; Schema: rrhh; Owner: -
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


SET default_tablespace = '';

SET default_with_oids = false;

--
-- TOC entry 186 (class 1259 OID 276222)
-- Name: cargos; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 187 (class 1259 OID 276226)
-- Name: cargos_idcargo_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.cargos_idcargo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2887 (class 0 OID 0)
-- Dependencies: 187
-- Name: cargos_idcargo_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.cargos_idcargo_seq OWNED BY estructura_organizacional.cargos.idcargo;


--
-- TOC entry 188 (class 1259 OID 276228)
-- Name: categorias; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 189 (class 1259 OID 276232)
-- Name: categorias_idcategoria_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.categorias_idcategoria_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2888 (class 0 OID 0)
-- Dependencies: 189
-- Name: categorias_idcategoria_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.categorias_idcategoria_seq OWNED BY estructura_organizacional.categorias.idcategoria;


--
-- TOC entry 190 (class 1259 OID 276234)
-- Name: detalle_escala_salarial; Type: TABLE; Schema: estructura_organizacional; Owner: -
--

CREATE TABLE estructura_organizacional.detalle_escala_salarial (
    id_detalle_escala_salarial bigint NOT NULL,
    cantidad_item integer,
    estado character varying(10),
    haber_basico numeric(19,2),
    nivel_escala_salarial integer,
    idcategoria bigint,
    id_escala_salarial bigint
);


--
-- TOC entry 191 (class 1259 OID 276237)
-- Name: detalle_escala_salarial_id_detalle_escala_salarial_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2889 (class 0 OID 0)
-- Dependencies: 191
-- Name: detalle_escala_salarial_id_detalle_escala_salarial_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq OWNED BY estructura_organizacional.detalle_escala_salarial.id_detalle_escala_salarial;


--
-- TOC entry 192 (class 1259 OID 276239)
-- Name: direccion_administrativa; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 193 (class 1259 OID 276243)
-- Name: direccion_administrativa_idda_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.direccion_administrativa_idda_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2890 (class 0 OID 0)
-- Dependencies: 193
-- Name: direccion_administrativa_idda_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.direccion_administrativa_idda_seq OWNED BY estructura_organizacional.direccion_administrativa.idda;


--
-- TOC entry 194 (class 1259 OID 276245)
-- Name: entidad; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 195 (class 1259 OID 276249)
-- Name: entidad_identidad_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.entidad_identidad_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2891 (class 0 OID 0)
-- Dependencies: 195
-- Name: entidad_identidad_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.entidad_identidad_seq OWNED BY estructura_organizacional.entidad.identidad;


--
-- TOC entry 196 (class 1259 OID 276251)
-- Name: escala_salarial; Type: TABLE; Schema: estructura_organizacional; Owner: -
--

CREATE TABLE estructura_organizacional.escala_salarial (
    id_escala_salarial bigint NOT NULL,
    denominacion character varying(150),
    estado character varying(10),
    fecha_fin date,
    fecha_inicio date,
    id_gestion bigint,
    id_organo_financiador bigint
);


--
-- TOC entry 197 (class 1259 OID 276254)
-- Name: escala_salarial_id_escala_salarial_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.escala_salarial_id_escala_salarial_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2892 (class 0 OID 0)
-- Dependencies: 197
-- Name: escala_salarial_id_escala_salarial_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.escala_salarial_id_escala_salarial_seq OWNED BY estructura_organizacional.escala_salarial.id_escala_salarial;


--
-- TOC entry 198 (class 1259 OID 276256)
-- Name: fuente_financiamiento; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 199 (class 1259 OID 276260)
-- Name: fuente_financiamiento_id_fuente_financiamiento_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2893 (class 0 OID 0)
-- Dependencies: 199
-- Name: fuente_financiamiento_id_fuente_financiamiento_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq OWNED BY estructura_organizacional.fuente_financiamiento.id_fuente_financiamiento;


--
-- TOC entry 200 (class 1259 OID 276262)
-- Name: organigrama; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 201 (class 1259 OID 276266)
-- Name: organigrama_detalle; Type: TABLE; Schema: estructura_organizacional; Owner: -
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
    usuario_creacion character varying(25) NOT NULL,
    usuario_modificacion character varying(25),
    idcargo bigint NOT NULL,
    idorganigrama bigint NOT NULL,
    idpuesto bigint NOT NULL,
    iduo bigint NOT NULL,
    item character varying(10),
    permitir_consultoria boolean,
    id_detalle_escala_salarial bigint
);


--
-- TOC entry 202 (class 1259 OID 276270)
-- Name: organigrama_detalle_idorganigramadetalle_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2894 (class 0 OID 0)
-- Dependencies: 202
-- Name: organigrama_detalle_idorganigramadetalle_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq OWNED BY estructura_organizacional.organigrama_detalle.idorganigramadetalle;


--
-- TOC entry 203 (class 1259 OID 276272)
-- Name: organigrama_idorganigrama_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.organigrama_idorganigrama_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2895 (class 0 OID 0)
-- Dependencies: 203
-- Name: organigrama_idorganigrama_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.organigrama_idorganigrama_seq OWNED BY estructura_organizacional.organigrama.idorganigrama;


--
-- TOC entry 204 (class 1259 OID 276274)
-- Name: organo_financiador; Type: TABLE; Schema: estructura_organizacional; Owner: -
--

CREATE TABLE estructura_organizacional.organo_financiador (
    id_organo_financiador bigint NOT NULL,
    codigo character varying(255),
    descripcion character varying(255),
    id_fuente_financiamiento bigint
);


--
-- TOC entry 205 (class 1259 OID 276280)
-- Name: organo_financiador_id_organo_financiador_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.organo_financiador_id_organo_financiador_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2896 (class 0 OID 0)
-- Dependencies: 205
-- Name: organo_financiador_id_organo_financiador_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.organo_financiador_id_organo_financiador_seq OWNED BY estructura_organizacional.organo_financiador.id_organo_financiador;


--
-- TOC entry 206 (class 1259 OID 276282)
-- Name: puestos; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 207 (class 1259 OID 276286)
-- Name: puestos_idpuesto_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.puestos_idpuesto_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2897 (class 0 OID 0)
-- Dependencies: 207
-- Name: puestos_idpuesto_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.puestos_idpuesto_seq OWNED BY estructura_organizacional.puestos.idpuesto;


--
-- TOC entry 208 (class 1259 OID 276288)
-- Name: unidad_organizacional; Type: TABLE; Schema: estructura_organizacional; Owner: -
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


--
-- TOC entry 209 (class 1259 OID 276295)
-- Name: unidad_organizacional_iduo_seq; Type: SEQUENCE; Schema: estructura_organizacional; Owner: -
--

CREATE SEQUENCE estructura_organizacional.unidad_organizacional_iduo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2898 (class 0 OID 0)
-- Dependencies: 209
-- Name: unidad_organizacional_iduo_seq; Type: SEQUENCE OWNED BY; Schema: estructura_organizacional; Owner: -
--

ALTER SEQUENCE estructura_organizacional.unidad_organizacional_iduo_seq OWNED BY estructura_organizacional.unidad_organizacional.iduo;


--
-- TOC entry 210 (class 1259 OID 276297)
-- Name: gestion; Type: TABLE; Schema: nucleo; Owner: -
--

CREATE TABLE nucleo.gestion (
    id_gestion bigint NOT NULL,
    estado character varying(255),
    gestion character varying(255)
);


--
-- TOC entry 211 (class 1259 OID 276303)
-- Name: gestion_id_gestion_seq; Type: SEQUENCE; Schema: nucleo; Owner: -
--

CREATE SEQUENCE nucleo.gestion_id_gestion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2899 (class 0 OID 0)
-- Dependencies: 211
-- Name: gestion_id_gestion_seq; Type: SEQUENCE OWNED BY; Schema: nucleo; Owner: -
--

ALTER SEQUENCE nucleo.gestion_id_gestion_seq OWNED BY nucleo.gestion.id_gestion;


--
-- TOC entry 212 (class 1259 OID 276305)
-- Name: persona; Type: TABLE; Schema: nucleo; Owner: -
--

CREATE TABLE nucleo.persona (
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


--
-- TOC entry 213 (class 1259 OID 276311)
-- Name: persona_idpersona_seq; Type: SEQUENCE; Schema: nucleo; Owner: -
--

CREATE SEQUENCE nucleo.persona_idpersona_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2900 (class 0 OID 0)
-- Dependencies: 213
-- Name: persona_idpersona_seq; Type: SEQUENCE OWNED BY; Schema: nucleo; Owner: -
--

ALTER SEQUENCE nucleo.persona_idpersona_seq OWNED BY nucleo.persona.idpersona;


--
-- TOC entry 214 (class 1259 OID 276313)
-- Name: biometrica_empleado; Type: TABLE; Schema: reloj; Owner: -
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


--
-- TOC entry 215 (class 1259 OID 276316)
-- Name: biometrica_empleado_id_biometrica_empleado_seq; Type: SEQUENCE; Schema: reloj; Owner: -
--

CREATE SEQUENCE reloj.biometrica_empleado_id_biometrica_empleado_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2901 (class 0 OID 0)
-- Dependencies: 215
-- Name: biometrica_empleado_id_biometrica_empleado_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: -
--

ALTER SEQUENCE reloj.biometrica_empleado_id_biometrica_empleado_seq OWNED BY reloj.biometrica_empleado.id_biometrica_empleado;


--
-- TOC entry 216 (class 1259 OID 276318)
-- Name: marcador_biometrico; Type: TABLE; Schema: reloj; Owner: -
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


--
-- TOC entry 217 (class 1259 OID 276325)
-- Name: marcador_biometrico_idmarcador_seq; Type: SEQUENCE; Schema: reloj; Owner: -
--

CREATE SEQUENCE reloj.marcador_biometrico_idmarcador_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2902 (class 0 OID 0)
-- Dependencies: 217
-- Name: marcador_biometrico_idmarcador_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: -
--

ALTER SEQUENCE reloj.marcador_biometrico_idmarcador_seq OWNED BY reloj.marcador_biometrico.idmarcador;


--
-- TOC entry 218 (class 1259 OID 276327)
-- Name: marcados; Type: TABLE; Schema: reloj; Owner: -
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


--
-- TOC entry 219 (class 1259 OID 276331)
-- Name: marcados_id_marcados_seq; Type: SEQUENCE; Schema: reloj; Owner: -
--

CREATE SEQUENCE reloj.marcados_id_marcados_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2903 (class 0 OID 0)
-- Dependencies: 219
-- Name: marcados_id_marcados_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: -
--

ALTER SEQUENCE reloj.marcados_id_marcados_seq OWNED BY reloj.marcados.id_marcados;


--
-- TOC entry 220 (class 1259 OID 276333)
-- Name: registro_facial_biometrica; Type: TABLE; Schema: reloj; Owner: -
--

CREATE TABLE reloj.registro_facial_biometrica (
    id_registro_facial_bio_long bigint NOT NULL,
    face text NOT NULL,
    longitud_face integer NOT NULL,
    id_biometrica_empleado bigint
);


--
-- TOC entry 221 (class 1259 OID 276339)
-- Name: registro_facial_biometrica_id_registro_facial_bio_long_seq; Type: SEQUENCE; Schema: reloj; Owner: -
--

CREATE SEQUENCE reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2904 (class 0 OID 0)
-- Dependencies: 221
-- Name: registro_facial_biometrica_id_registro_facial_bio_long_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: -
--

ALTER SEQUENCE reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq OWNED BY reloj.registro_facial_biometrica.id_registro_facial_bio_long;


--
-- TOC entry 222 (class 1259 OID 276341)
-- Name: registro_huella_biometrica; Type: TABLE; Schema: reloj; Owner: -
--

CREATE TABLE reloj.registro_huella_biometrica (
    id_registro_huella_biometrica bigint NOT NULL,
    huella text NOT NULL,
    indice smallint NOT NULL,
    lingitud_huella integer NOT NULL,
    id_biometrica_empleado bigint
);


--
-- TOC entry 223 (class 1259 OID 276347)
-- Name: registro_huella_biometrica_id_registro_huella_biometrica_seq; Type: SEQUENCE; Schema: reloj; Owner: -
--

CREATE SEQUENCE reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2905 (class 0 OID 0)
-- Dependencies: 223
-- Name: registro_huella_biometrica_id_registro_huella_biometrica_seq; Type: SEQUENCE OWNED BY; Schema: reloj; Owner: -
--

ALTER SEQUENCE reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq OWNED BY reloj.registro_huella_biometrica.id_registro_huella_biometrica;


--
-- TOC entry 224 (class 1259 OID 276349)
-- Name: cas; Type: TABLE; Schema: rrhh; Owner: -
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


--
-- TOC entry 225 (class 1259 OID 276352)
-- Name: cas_id_cas_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.cas_id_cas_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2906 (class 0 OID 0)
-- Dependencies: 225
-- Name: cas_id_cas_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.cas_id_cas_seq OWNED BY rrhh.cas.id_cas;


--
-- TOC entry 226 (class 1259 OID 276354)
-- Name: centro_formacion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.centro_formacion (
    id_centro_formacion bigint NOT NULL,
    centro_formacion character varying(255),
    ciudad character varying(255),
    pais character varying(255)
);


--
-- TOC entry 227 (class 1259 OID 276360)
-- Name: centro_formacion_id_centro_formacion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.centro_formacion_id_centro_formacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2907 (class 0 OID 0)
-- Dependencies: 227
-- Name: centro_formacion_id_centro_formacion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.centro_formacion_id_centro_formacion_seq OWNED BY rrhh.centro_formacion.id_centro_formacion;


--
-- TOC entry 228 (class 1259 OID 276362)
-- Name: comision_estudio; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.comision_estudio (
    adjunto character varying(255),
    cite character varying(255),
    institucion character varying(50) NOT NULL,
    invitacion character varying(255),
    pais character varying(50) NOT NULL,
    id_justificacion bigint NOT NULL
);


--
-- TOC entry 229 (class 1259 OID 276368)
-- Name: condicion_laboral; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.condicion_laboral (
    id_condicion_laboral bigint NOT NULL,
    estado boolean,
    tipo character varying(20) NOT NULL,
    id_file_personal bigint,
    idorganigramadetalle bigint
);


--
-- TOC entry 230 (class 1259 OID 276371)
-- Name: condicion_laboral_id_condicion_laboral_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.condicion_laboral_id_condicion_laboral_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2908 (class 0 OID 0)
-- Dependencies: 230
-- Name: condicion_laboral_id_condicion_laboral_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.condicion_laboral_id_condicion_laboral_seq OWNED BY rrhh.condicion_laboral.id_condicion_laboral;


--
-- TOC entry 231 (class 1259 OID 276373)
-- Name: contrato; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.contrato (
    fecha_creacion date NOT NULL,
    fecha_fin date NOT NULL,
    fecha_inicio date NOT NULL,
    nro_contrato character varying(255) NOT NULL,
    id_condicion_laboral bigint NOT NULL,
    id_tipo_contrato bigint
);


--
-- TOC entry 232 (class 1259 OID 276376)
-- Name: curso; Type: TABLE; Schema: rrhh; Owner: -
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


--
-- TOC entry 233 (class 1259 OID 276382)
-- Name: curso_id_curso_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.curso_id_curso_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2909 (class 0 OID 0)
-- Dependencies: 233
-- Name: curso_id_curso_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.curso_id_curso_seq OWNED BY rrhh.curso.id_curso;


--
-- TOC entry 234 (class 1259 OID 276384)
-- Name: dependiente; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.dependiente (
    id_dependiente bigint NOT NULL,
    apellidos character varying(200) NOT NULL,
    fecha_nacimiento date NOT NULL,
    nombres character varying(200) NOT NULL,
    parentesco character varying(30) NOT NULL
);


--
-- TOC entry 235 (class 1259 OID 276387)
-- Name: dependiente_id_dependiente_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.dependiente_id_dependiente_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2910 (class 0 OID 0)
-- Dependencies: 235
-- Name: dependiente_id_dependiente_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.dependiente_id_dependiente_seq OWNED BY rrhh.dependiente.id_dependiente;


--
-- TOC entry 236 (class 1259 OID 276389)
-- Name: detalle_hora; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.detalle_hora (
    id_detalle_hora bigint NOT NULL,
    hora_entrada time without time zone,
    hora_salida time without time zone,
    id_tipo_horario bigint
);


--
-- TOC entry 237 (class 1259 OID 276392)
-- Name: detalle_hora_id_detalle_hora_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.detalle_hora_id_detalle_hora_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2911 (class 0 OID 0)
-- Dependencies: 237
-- Name: detalle_hora_id_detalle_hora_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.detalle_hora_id_detalle_hora_seq OWNED BY rrhh.detalle_hora.id_detalle_hora;


--
-- TOC entry 238 (class 1259 OID 276394)
-- Name: documento; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.documento (
    id_documento bigint NOT NULL,
    estado character varying(255),
    fecha_registro date,
    observacion character varying(255),
    id_file_personal bigint,
    id_parametrica bigint
);


--
-- TOC entry 239 (class 1259 OID 276400)
-- Name: documento_id_documento_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.documento_id_documento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2912 (class 0 OID 0)
-- Dependencies: 239
-- Name: documento_id_documento_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.documento_id_documento_seq OWNED BY rrhh.documento.id_documento;


--
-- TOC entry 240 (class 1259 OID 276402)
-- Name: empleado; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.empleado (
    celular integer,
    codigo integer NOT NULL,
    direccion character varying(150),
    extension character varying(4) NOT NULL,
    fecha_nacimiento date NOT NULL,
    telefono integer,
    tipo_sangre character varying(10) NOT NULL,
    idpersona bigint NOT NULL,
    id_oficina bigint
);


--
-- TOC entry 241 (class 1259 OID 276405)
-- Name: feriado; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.feriado (
    id_feriado bigint NOT NULL,
    descripcion character varying(100) NOT NULL,
    fecha date NOT NULL,
    id_gestion bigint
);


--
-- TOC entry 242 (class 1259 OID 276408)
-- Name: feriado_id_feriado_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.feriado_id_feriado_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2913 (class 0 OID 0)
-- Dependencies: 242
-- Name: feriado_id_feriado_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.feriado_id_feriado_seq OWNED BY rrhh.feriado.id_feriado;


--
-- TOC entry 243 (class 1259 OID 276410)
-- Name: file_personal; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.file_personal (
    id_file_personal bigint NOT NULL,
    fecha_creacion date,
    idpersona bigint
);


--
-- TOC entry 244 (class 1259 OID 276413)
-- Name: file_personal_id_file_personal_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.file_personal_id_file_personal_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2914 (class 0 OID 0)
-- Dependencies: 244
-- Name: file_personal_id_file_personal_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.file_personal_id_file_personal_seq OWNED BY rrhh.file_personal.id_file_personal;


--
-- TOC entry 245 (class 1259 OID 276415)
-- Name: genero; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.genero (
    id_parametrica bigint NOT NULL
);


--
-- TOC entry 246 (class 1259 OID 276418)
-- Name: gestion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.gestion (
    id_gestion bigint NOT NULL,
    descripcion_gestion character varying(100) NOT NULL
);


--
-- TOC entry 247 (class 1259 OID 276421)
-- Name: gestion_id_gestion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.gestion_id_gestion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2915 (class 0 OID 0)
-- Dependencies: 247
-- Name: gestion_id_gestion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.gestion_id_gestion_seq OWNED BY rrhh.gestion.id_gestion;


--
-- TOC entry 248 (class 1259 OID 276423)
-- Name: infraccion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.infraccion (
    id_infraccion bigint NOT NULL,
    duracion integer NOT NULL,
    fecha date NOT NULL,
    unidad character varying(100) NOT NULL,
    id_kardex_asistencia bigint,
    id_tipo_infraccion bigint
);


--
-- TOC entry 249 (class 1259 OID 276426)
-- Name: infraccion_id_infraccion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.infraccion_id_infraccion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2916 (class 0 OID 0)
-- Dependencies: 249
-- Name: infraccion_id_infraccion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.infraccion_id_infraccion_seq OWNED BY rrhh.infraccion.id_infraccion;


--
-- TOC entry 250 (class 1259 OID 276428)
-- Name: infraestructura; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.infraestructura (
    id_infraestructura bigint NOT NULL,
    descripcion character varying(100) NOT NULL,
    latitud character varying(20),
    longitud character varying(20)
);


--
-- TOC entry 251 (class 1259 OID 276431)
-- Name: infraestructura_id_infraestructura_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.infraestructura_id_infraestructura_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2917 (class 0 OID 0)
-- Dependencies: 251
-- Name: infraestructura_id_infraestructura_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.infraestructura_id_infraestructura_seq OWNED BY rrhh.infraestructura.id_infraestructura;


--
-- TOC entry 252 (class 1259 OID 276433)
-- Name: institucion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.institucion (
    id_institucion bigint NOT NULL,
    ciudad character varying(50) NOT NULL,
    institucion character varying(50) NOT NULL,
    pais character varying(255)
);


--
-- TOC entry 253 (class 1259 OID 276436)
-- Name: institucion_id_institucion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.institucion_id_institucion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2918 (class 0 OID 0)
-- Dependencies: 253
-- Name: institucion_id_institucion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.institucion_id_institucion_seq OWNED BY rrhh.institucion.id_institucion;


--
-- TOC entry 254 (class 1259 OID 276438)
-- Name: justificacion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.justificacion (
    id_justificacion bigint NOT NULL,
    estado_justificacion character varying(20) NOT NULL,
    fecha_inicio date NOT NULL,
    fecha_solicitud date NOT NULL,
    fecha_termino date NOT NULL,
    id_file_personal bigint
);


--
-- TOC entry 255 (class 1259 OID 276441)
-- Name: justificacion_id_justificacion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.justificacion_id_justificacion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2919 (class 0 OID 0)
-- Dependencies: 255
-- Name: justificacion_id_justificacion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.justificacion_id_justificacion_seq OWNED BY rrhh.justificacion.id_justificacion;


--
-- TOC entry 256 (class 1259 OID 276443)
-- Name: kardex_asistencia; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.kardex_asistencia (
    id_kardex_asistencia bigint NOT NULL,
    estado_registro boolean NOT NULL,
    fecha date NOT NULL,
    hora time without time zone NOT NULL,
    idpersona bigint
);


--
-- TOC entry 257 (class 1259 OID 276446)
-- Name: kardex_asistencia_id_kardex_asistencia_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.kardex_asistencia_id_kardex_asistencia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2920 (class 0 OID 0)
-- Dependencies: 257
-- Name: kardex_asistencia_id_kardex_asistencia_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.kardex_asistencia_id_kardex_asistencia_seq OWNED BY rrhh.kardex_asistencia.id_kardex_asistencia;


--
-- TOC entry 258 (class 1259 OID 276448)
-- Name: licencia; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.licencia (
    adjunto character varying(255),
    concepto character varying(50) NOT NULL,
    hora_inicio time without time zone NOT NULL,
    hora_termino time without time zone NOT NULL,
    mimetype_adjunto character varying(100),
    id_justificacion bigint NOT NULL
);


--
-- TOC entry 259 (class 1259 OID 276451)
-- Name: limite_permitido; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.limite_permitido (
    id_limite_permitido bigint NOT NULL,
    cantidad_maxima integer,
    descripcion character varying(50) NOT NULL,
    dias_para_solicitud integer,
    estado boolean,
    periodo character varying(50) NOT NULL
);


--
-- TOC entry 260 (class 1259 OID 276454)
-- Name: limite_permitido_id_limite_permitido_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.limite_permitido_id_limite_permitido_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2921 (class 0 OID 0)
-- Dependencies: 260
-- Name: limite_permitido_id_limite_permitido_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.limite_permitido_id_limite_permitido_seq OWNED BY rrhh.limite_permitido.id_limite_permitido;


--
-- TOC entry 261 (class 1259 OID 276456)
-- Name: memorandum; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.memorandum (
    id_memorandu bigint NOT NULL,
    fecha_recepcion date,
    fecha_registro date,
    nombre_archivo character varying(255),
    nro_memorandum character varying(100) NOT NULL,
    id_condicion_laboral bigint,
    idpersona bigint,
    id_tipo_memorandum bigint
);


--
-- TOC entry 262 (class 1259 OID 276459)
-- Name: memorandum_id_memorandu_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.memorandum_id_memorandu_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2922 (class 0 OID 0)
-- Dependencies: 262
-- Name: memorandum_id_memorandu_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.memorandum_id_memorandu_seq OWNED BY rrhh.memorandum.id_memorandu;


--
-- TOC entry 263 (class 1259 OID 276461)
-- Name: oficina; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.oficina (
    id_oficina bigint NOT NULL,
    descripcion character varying(150) NOT NULL,
    estado boolean,
    id_piso bigint
);


--
-- TOC entry 264 (class 1259 OID 276464)
-- Name: oficina_id_oficina_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.oficina_id_oficina_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2923 (class 0 OID 0)
-- Dependencies: 264
-- Name: oficina_id_oficina_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.oficina_id_oficina_seq OWNED BY rrhh.oficina.id_oficina;


--
-- TOC entry 265 (class 1259 OID 276466)
-- Name: parametricas; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.parametricas (
    id_parametrica bigint NOT NULL,
    abreviatura character varying(5) NOT NULL,
    descripcion character varying(50) NOT NULL,
    estado boolean
);


--
-- TOC entry 266 (class 1259 OID 276469)
-- Name: parametricas_id_parametrica_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.parametricas_id_parametrica_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2924 (class 0 OID 0)
-- Dependencies: 266
-- Name: parametricas_id_parametrica_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.parametricas_id_parametrica_seq OWNED BY rrhh.parametricas.id_parametrica;


--
-- TOC entry 267 (class 1259 OID 276471)
-- Name: permiso; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.permiso (
    concepto character varying(50) NOT NULL,
    hora_inicio time without time zone NOT NULL,
    hora_termino time without time zone NOT NULL,
    motivo character varying(100),
    id_justificacion bigint NOT NULL
);


--
-- TOC entry 268 (class 1259 OID 276474)
-- Name: piso; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.piso (
    id_piso bigint NOT NULL,
    nombre character varying(50) NOT NULL,
    id_infraestructura bigint
);


--
-- TOC entry 269 (class 1259 OID 276477)
-- Name: piso_id_piso_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.piso_id_piso_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2925 (class 0 OID 0)
-- Dependencies: 269
-- Name: piso_id_piso_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.piso_id_piso_seq OWNED BY rrhh.piso.id_piso;


--
-- TOC entry 270 (class 1259 OID 276479)
-- Name: planta; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.planta (
    fecha_finalizacion date,
    id_condicion_laboral bigint NOT NULL
);


--
-- TOC entry 271 (class 1259 OID 276482)
-- Name: recindir_condicion_laboral; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.recindir_condicion_laboral (
    id_recindir_condicion_laboral bigint NOT NULL,
    motivo character varying(255),
    id_condicion_laboral bigint
);


--
-- TOC entry 272 (class 1259 OID 276485)
-- Name: recindir_condicion_laboral_id_recindir_condicion_laboral_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2926 (class 0 OID 0)
-- Dependencies: 272
-- Name: recindir_condicion_laboral_id_recindir_condicion_laboral_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq OWNED BY rrhh.recindir_condicion_laboral.id_recindir_condicion_laboral;


--
-- TOC entry 273 (class 1259 OID 276487)
-- Name: requisito; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.requisito (
    id_parametrica bigint NOT NULL
);


--
-- TOC entry 274 (class 1259 OID 276490)
-- Name: tipo_contrato; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.tipo_contrato (
    id_tipo_contrato bigint NOT NULL,
    estado boolean,
    tipo_contrato character varying(50) NOT NULL
);


--
-- TOC entry 275 (class 1259 OID 276493)
-- Name: tipo_contrato_id_tipo_contrato_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_contrato_id_tipo_contrato_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2927 (class 0 OID 0)
-- Dependencies: 275
-- Name: tipo_contrato_id_tipo_contrato_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_contrato_id_tipo_contrato_seq OWNED BY rrhh.tipo_contrato.id_tipo_contrato;


--
-- TOC entry 276 (class 1259 OID 276495)
-- Name: tipo_documento; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.tipo_documento (
    id_tipo_documento bigint NOT NULL,
    tipo_documento character varying(100) NOT NULL,
    sigla_documento character varying(10)
);


--
-- TOC entry 277 (class 1259 OID 276498)
-- Name: tipo_documento_id_tipo_documento_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_documento_id_tipo_documento_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2928 (class 0 OID 0)
-- Dependencies: 277
-- Name: tipo_documento_id_tipo_documento_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_documento_id_tipo_documento_seq OWNED BY rrhh.tipo_documento.id_tipo_documento;


--
-- TOC entry 278 (class 1259 OID 276500)
-- Name: tipo_horario; Type: TABLE; Schema: rrhh; Owner: -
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


--
-- TOC entry 279 (class 1259 OID 276503)
-- Name: tipo_horario_id_tipo_horario_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_horario_id_tipo_horario_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2929 (class 0 OID 0)
-- Dependencies: 279
-- Name: tipo_horario_id_tipo_horario_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_horario_id_tipo_horario_seq OWNED BY rrhh.tipo_horario.id_tipo_horario;


--
-- TOC entry 280 (class 1259 OID 276505)
-- Name: tipo_infraccion; Type: TABLE; Schema: rrhh; Owner: -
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


--
-- TOC entry 281 (class 1259 OID 276508)
-- Name: tipo_infraccion_id_tipo_infraccion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_infraccion_id_tipo_infraccion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2930 (class 0 OID 0)
-- Dependencies: 281
-- Name: tipo_infraccion_id_tipo_infraccion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_infraccion_id_tipo_infraccion_seq OWNED BY rrhh.tipo_infraccion.id_tipo_infraccion;


--
-- TOC entry 282 (class 1259 OID 276510)
-- Name: tipo_memorandum; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.tipo_memorandum (
    id_tipo_memorandum bigint NOT NULL,
    descripcion character varying(255)
);


--
-- TOC entry 283 (class 1259 OID 276513)
-- Name: tipo_memorandum_id_tipo_memorandum_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_memorandum_id_tipo_memorandum_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2931 (class 0 OID 0)
-- Dependencies: 283
-- Name: tipo_memorandum_id_tipo_memorandum_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_memorandum_id_tipo_memorandum_seq OWNED BY rrhh.tipo_memorandum.id_tipo_memorandum;


--
-- TOC entry 284 (class 1259 OID 276515)
-- Name: tipo_sancion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.tipo_sancion (
    id_tipo_sancion bigint NOT NULL,
    descripcion character varying(50) NOT NULL,
    dias_haber double precision NOT NULL,
    estado boolean
);


--
-- TOC entry 285 (class 1259 OID 276518)
-- Name: tipo_sancion_id_tipo_sancion_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_sancion_id_tipo_sancion_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2932 (class 0 OID 0)
-- Dependencies: 285
-- Name: tipo_sancion_id_tipo_sancion_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_sancion_id_tipo_sancion_seq OWNED BY rrhh.tipo_sancion.id_tipo_sancion;


--
-- TOC entry 286 (class 1259 OID 276520)
-- Name: tipo_tolerancia; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.tipo_tolerancia (
    id_tipo_tolerancia bigint NOT NULL,
    descripcion character varying(50) NOT NULL,
    duracion_minutos integer NOT NULL,
    estado boolean
);


--
-- TOC entry 287 (class 1259 OID 276523)
-- Name: tipo_tolerancia_id_tipo_tolerancia_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.tipo_tolerancia_id_tipo_tolerancia_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2933 (class 0 OID 0)
-- Dependencies: 287
-- Name: tipo_tolerancia_id_tipo_tolerancia_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.tipo_tolerancia_id_tipo_tolerancia_seq OWNED BY rrhh.tipo_tolerancia.id_tipo_tolerancia;


--
-- TOC entry 288 (class 1259 OID 276525)
-- Name: titulo; Type: TABLE; Schema: rrhh; Owner: -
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


--
-- TOC entry 289 (class 1259 OID 276531)
-- Name: titulo_id_titulo_seq; Type: SEQUENCE; Schema: rrhh; Owner: -
--

CREATE SEQUENCE rrhh.titulo_id_titulo_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2934 (class 0 OID 0)
-- Dependencies: 289
-- Name: titulo_id_titulo_seq; Type: SEQUENCE OWNED BY; Schema: rrhh; Owner: -
--

ALTER SEQUENCE rrhh.titulo_id_titulo_seq OWNED BY rrhh.titulo.id_titulo;


--
-- TOC entry 290 (class 1259 OID 276533)
-- Name: vacacion; Type: TABLE; Schema: rrhh; Owner: -
--

CREATE TABLE rrhh.vacacion (
    saldo_actual integer NOT NULL,
    saldo_anterior integer NOT NULL,
    id_justificacion bigint NOT NULL
);


--
-- TOC entry 291 (class 1259 OID 276536)
-- Name: menu; Type: TABLE; Schema: seguridad; Owner: -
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


--
-- TOC entry 292 (class 1259 OID 276539)
-- Name: menu_idmenu_seq; Type: SEQUENCE; Schema: seguridad; Owner: -
--

CREATE SEQUENCE seguridad.menu_idmenu_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2935 (class 0 OID 0)
-- Dependencies: 292
-- Name: menu_idmenu_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: -
--

ALTER SEQUENCE seguridad.menu_idmenu_seq OWNED BY seguridad.menu.idmenu;


--
-- TOC entry 293 (class 1259 OID 276541)
-- Name: permiso; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.permiso (
    idpermiso bigint NOT NULL,
    descripcion character varying(255),
    nombre character varying(255),
    observacion character varying(255)
);


--
-- TOC entry 294 (class 1259 OID 276547)
-- Name: permiso_idpermiso_seq; Type: SEQUENCE; Schema: seguridad; Owner: -
--

CREATE SEQUENCE seguridad.permiso_idpermiso_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2936 (class 0 OID 0)
-- Dependencies: 294
-- Name: permiso_idpermiso_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: -
--

ALTER SEQUENCE seguridad.permiso_idpermiso_seq OWNED BY seguridad.permiso.idpermiso;


--
-- TOC entry 295 (class 1259 OID 276549)
-- Name: permisorol; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.permisorol (
    idpermiso bigint NOT NULL,
    idrol bigint NOT NULL
);


--
-- TOC entry 296 (class 1259 OID 276552)
-- Name: rol; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.rol (
    idrol bigint NOT NULL,
    descripcion character varying(225),
    estado boolean,
    fecharegistro date,
    rol character varying(100),
    idsistema bigint
);


--
-- TOC entry 297 (class 1259 OID 276555)
-- Name: rol_idrol_seq; Type: SEQUENCE; Schema: seguridad; Owner: -
--

CREATE SEQUENCE seguridad.rol_idrol_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2937 (class 0 OID 0)
-- Dependencies: 297
-- Name: rol_idrol_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: -
--

ALTER SEQUENCE seguridad.rol_idrol_seq OWNED BY seguridad.rol.idrol;


--
-- TOC entry 298 (class 1259 OID 276557)
-- Name: rolsubmenu; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.rolsubmenu (
    idrol bigint NOT NULL,
    idsubmenu bigint NOT NULL
);


--
-- TOC entry 299 (class 1259 OID 276560)
-- Name: sistema; Type: TABLE; Schema: seguridad; Owner: -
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


--
-- TOC entry 300 (class 1259 OID 276566)
-- Name: sistema_idsistema_seq; Type: SEQUENCE; Schema: seguridad; Owner: -
--

CREATE SEQUENCE seguridad.sistema_idsistema_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2938 (class 0 OID 0)
-- Dependencies: 300
-- Name: sistema_idsistema_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: -
--

ALTER SEQUENCE seguridad.sistema_idsistema_seq OWNED BY seguridad.sistema.idsistema;


--
-- TOC entry 301 (class 1259 OID 276568)
-- Name: submenu; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.submenu (
    idsubmenu bigint NOT NULL,
    estado boolean,
    fecharegistro timestamp without time zone,
    title character varying(255),
    url character varying(255),
    idmenu bigint
);


--
-- TOC entry 302 (class 1259 OID 276574)
-- Name: submenu_idsubmenu_seq; Type: SEQUENCE; Schema: seguridad; Owner: -
--

CREATE SEQUENCE seguridad.submenu_idsubmenu_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2939 (class 0 OID 0)
-- Dependencies: 302
-- Name: submenu_idsubmenu_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: -
--

ALTER SEQUENCE seguridad.submenu_idsubmenu_seq OWNED BY seguridad.submenu.idsubmenu;


--
-- TOC entry 303 (class 1259 OID 276576)
-- Name: usuario; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.usuario (
    idusuario bigint NOT NULL,
    activo boolean,
    clave character varying(70),
    fecharegistro date,
    usuario character varying(40),
    idpersona bigint
);


--
-- TOC entry 304 (class 1259 OID 276579)
-- Name: usuario_idusuario_seq; Type: SEQUENCE; Schema: seguridad; Owner: -
--

CREATE SEQUENCE seguridad.usuario_idusuario_seq
    START WITH 1
    INCREMENT BY 1
    NO MINVALUE
    NO MAXVALUE
    CACHE 1;


--
-- TOC entry 2940 (class 0 OID 0)
-- Dependencies: 304
-- Name: usuario_idusuario_seq; Type: SEQUENCE OWNED BY; Schema: seguridad; Owner: -
--

ALTER SEQUENCE seguridad.usuario_idusuario_seq OWNED BY seguridad.usuario.idusuario;


--
-- TOC entry 305 (class 1259 OID 276581)
-- Name: usuariopermiso; Type: TABLE; Schema: seguridad; Owner: -
--

CREATE TABLE seguridad.usuariopermiso (
    idusuario bigint NOT NULL,
    idpermiso bigint NOT NULL
);


--
-- TOC entry 2371 (class 2604 OID 276584)
-- Name: cargos idcargo; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.cargos ALTER COLUMN idcargo SET DEFAULT nextval('estructura_organizacional.cargos_idcargo_seq'::regclass);


--
-- TOC entry 2373 (class 2604 OID 276585)
-- Name: categorias idcategoria; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.categorias ALTER COLUMN idcategoria SET DEFAULT nextval('estructura_organizacional.categorias_idcategoria_seq'::regclass);


--
-- TOC entry 2374 (class 2604 OID 276586)
-- Name: detalle_escala_salarial id_detalle_escala_salarial; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial ALTER COLUMN id_detalle_escala_salarial SET DEFAULT nextval('estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq'::regclass);


--
-- TOC entry 2376 (class 2604 OID 276587)
-- Name: direccion_administrativa idda; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.direccion_administrativa ALTER COLUMN idda SET DEFAULT nextval('estructura_organizacional.direccion_administrativa_idda_seq'::regclass);


--
-- TOC entry 2378 (class 2604 OID 276588)
-- Name: entidad identidad; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.entidad ALTER COLUMN identidad SET DEFAULT nextval('estructura_organizacional.entidad_identidad_seq'::regclass);


--
-- TOC entry 2379 (class 2604 OID 276589)
-- Name: escala_salarial id_escala_salarial; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial ALTER COLUMN id_escala_salarial SET DEFAULT nextval('estructura_organizacional.escala_salarial_id_escala_salarial_seq'::regclass);


--
-- TOC entry 2381 (class 2604 OID 276590)
-- Name: fuente_financiamiento id_fuente_financiamiento; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.fuente_financiamiento ALTER COLUMN id_fuente_financiamiento SET DEFAULT nextval('estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq'::regclass);


--
-- TOC entry 2383 (class 2604 OID 276591)
-- Name: organigrama idorganigrama; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama ALTER COLUMN idorganigrama SET DEFAULT nextval('estructura_organizacional.organigrama_idorganigrama_seq'::regclass);


--
-- TOC entry 2385 (class 2604 OID 276592)
-- Name: organigrama_detalle idorganigramadetalle; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle ALTER COLUMN idorganigramadetalle SET DEFAULT nextval('estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq'::regclass);


--
-- TOC entry 2386 (class 2604 OID 276593)
-- Name: organo_financiador id_organo_financiador; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organo_financiador ALTER COLUMN id_organo_financiador SET DEFAULT nextval('estructura_organizacional.organo_financiador_id_organo_financiador_seq'::regclass);


--
-- TOC entry 2388 (class 2604 OID 276594)
-- Name: puestos idpuesto; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.puestos ALTER COLUMN idpuesto SET DEFAULT nextval('estructura_organizacional.puestos_idpuesto_seq'::regclass);


--
-- TOC entry 2390 (class 2604 OID 276595)
-- Name: unidad_organizacional iduo; Type: DEFAULT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.unidad_organizacional ALTER COLUMN iduo SET DEFAULT nextval('estructura_organizacional.unidad_organizacional_iduo_seq'::regclass);


--
-- TOC entry 2391 (class 2604 OID 276596)
-- Name: gestion id_gestion; Type: DEFAULT; Schema: nucleo; Owner: -
--

ALTER TABLE ONLY nucleo.gestion ALTER COLUMN id_gestion SET DEFAULT nextval('nucleo.gestion_id_gestion_seq'::regclass);


--
-- TOC entry 2392 (class 2604 OID 276597)
-- Name: persona idpersona; Type: DEFAULT; Schema: nucleo; Owner: -
--

ALTER TABLE ONLY nucleo.persona ALTER COLUMN idpersona SET DEFAULT nextval('nucleo.persona_idpersona_seq'::regclass);


--
-- TOC entry 2393 (class 2604 OID 276598)
-- Name: biometrica_empleado id_biometrica_empleado; Type: DEFAULT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.biometrica_empleado ALTER COLUMN id_biometrica_empleado SET DEFAULT nextval('reloj.biometrica_empleado_id_biometrica_empleado_seq'::regclass);


--
-- TOC entry 2395 (class 2604 OID 276599)
-- Name: marcador_biometrico idmarcador; Type: DEFAULT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.marcador_biometrico ALTER COLUMN idmarcador SET DEFAULT nextval('reloj.marcador_biometrico_idmarcador_seq'::regclass);


--
-- TOC entry 2397 (class 2604 OID 276600)
-- Name: marcados id_marcados; Type: DEFAULT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.marcados ALTER COLUMN id_marcados SET DEFAULT nextval('reloj.marcados_id_marcados_seq'::regclass);


--
-- TOC entry 2398 (class 2604 OID 276601)
-- Name: registro_facial_biometrica id_registro_facial_bio_long; Type: DEFAULT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.registro_facial_biometrica ALTER COLUMN id_registro_facial_bio_long SET DEFAULT nextval('reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq'::regclass);


--
-- TOC entry 2399 (class 2604 OID 276602)
-- Name: registro_huella_biometrica id_registro_huella_biometrica; Type: DEFAULT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.registro_huella_biometrica ALTER COLUMN id_registro_huella_biometrica SET DEFAULT nextval('reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq'::regclass);


--
-- TOC entry 2400 (class 2604 OID 276603)
-- Name: cas id_cas; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.cas ALTER COLUMN id_cas SET DEFAULT nextval('rrhh.cas_id_cas_seq'::regclass);


--
-- TOC entry 2401 (class 2604 OID 276604)
-- Name: centro_formacion id_centro_formacion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.centro_formacion ALTER COLUMN id_centro_formacion SET DEFAULT nextval('rrhh.centro_formacion_id_centro_formacion_seq'::regclass);


--
-- TOC entry 2402 (class 2604 OID 276605)
-- Name: condicion_laboral id_condicion_laboral; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.condicion_laboral ALTER COLUMN id_condicion_laboral SET DEFAULT nextval('rrhh.condicion_laboral_id_condicion_laboral_seq'::regclass);


--
-- TOC entry 2403 (class 2604 OID 276606)
-- Name: curso id_curso; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.curso ALTER COLUMN id_curso SET DEFAULT nextval('rrhh.curso_id_curso_seq'::regclass);


--
-- TOC entry 2404 (class 2604 OID 276607)
-- Name: dependiente id_dependiente; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.dependiente ALTER COLUMN id_dependiente SET DEFAULT nextval('rrhh.dependiente_id_dependiente_seq'::regclass);


--
-- TOC entry 2405 (class 2604 OID 276608)
-- Name: detalle_hora id_detalle_hora; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.detalle_hora ALTER COLUMN id_detalle_hora SET DEFAULT nextval('rrhh.detalle_hora_id_detalle_hora_seq'::regclass);


--
-- TOC entry 2406 (class 2604 OID 276609)
-- Name: documento id_documento; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.documento ALTER COLUMN id_documento SET DEFAULT nextval('rrhh.documento_id_documento_seq'::regclass);


--
-- TOC entry 2407 (class 2604 OID 276610)
-- Name: feriado id_feriado; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.feriado ALTER COLUMN id_feriado SET DEFAULT nextval('rrhh.feriado_id_feriado_seq'::regclass);


--
-- TOC entry 2408 (class 2604 OID 276611)
-- Name: file_personal id_file_personal; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.file_personal ALTER COLUMN id_file_personal SET DEFAULT nextval('rrhh.file_personal_id_file_personal_seq'::regclass);


--
-- TOC entry 2409 (class 2604 OID 276612)
-- Name: gestion id_gestion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.gestion ALTER COLUMN id_gestion SET DEFAULT nextval('rrhh.gestion_id_gestion_seq'::regclass);


--
-- TOC entry 2410 (class 2604 OID 276613)
-- Name: infraccion id_infraccion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.infraccion ALTER COLUMN id_infraccion SET DEFAULT nextval('rrhh.infraccion_id_infraccion_seq'::regclass);


--
-- TOC entry 2411 (class 2604 OID 276614)
-- Name: infraestructura id_infraestructura; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.infraestructura ALTER COLUMN id_infraestructura SET DEFAULT nextval('rrhh.infraestructura_id_infraestructura_seq'::regclass);


--
-- TOC entry 2412 (class 2604 OID 276615)
-- Name: institucion id_institucion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.institucion ALTER COLUMN id_institucion SET DEFAULT nextval('rrhh.institucion_id_institucion_seq'::regclass);


--
-- TOC entry 2413 (class 2604 OID 276616)
-- Name: justificacion id_justificacion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.justificacion ALTER COLUMN id_justificacion SET DEFAULT nextval('rrhh.justificacion_id_justificacion_seq'::regclass);


--
-- TOC entry 2414 (class 2604 OID 276617)
-- Name: kardex_asistencia id_kardex_asistencia; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.kardex_asistencia ALTER COLUMN id_kardex_asistencia SET DEFAULT nextval('rrhh.kardex_asistencia_id_kardex_asistencia_seq'::regclass);


--
-- TOC entry 2415 (class 2604 OID 276618)
-- Name: limite_permitido id_limite_permitido; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.limite_permitido ALTER COLUMN id_limite_permitido SET DEFAULT nextval('rrhh.limite_permitido_id_limite_permitido_seq'::regclass);


--
-- TOC entry 2416 (class 2604 OID 276619)
-- Name: memorandum id_memorandu; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.memorandum ALTER COLUMN id_memorandu SET DEFAULT nextval('rrhh.memorandum_id_memorandu_seq'::regclass);


--
-- TOC entry 2417 (class 2604 OID 276620)
-- Name: oficina id_oficina; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.oficina ALTER COLUMN id_oficina SET DEFAULT nextval('rrhh.oficina_id_oficina_seq'::regclass);


--
-- TOC entry 2418 (class 2604 OID 276621)
-- Name: parametricas id_parametrica; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.parametricas ALTER COLUMN id_parametrica SET DEFAULT nextval('rrhh.parametricas_id_parametrica_seq'::regclass);


--
-- TOC entry 2419 (class 2604 OID 276622)
-- Name: piso id_piso; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.piso ALTER COLUMN id_piso SET DEFAULT nextval('rrhh.piso_id_piso_seq'::regclass);


--
-- TOC entry 2420 (class 2604 OID 276623)
-- Name: recindir_condicion_laboral id_recindir_condicion_laboral; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.recindir_condicion_laboral ALTER COLUMN id_recindir_condicion_laboral SET DEFAULT nextval('rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq'::regclass);


--
-- TOC entry 2421 (class 2604 OID 276624)
-- Name: tipo_contrato id_tipo_contrato; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_contrato ALTER COLUMN id_tipo_contrato SET DEFAULT nextval('rrhh.tipo_contrato_id_tipo_contrato_seq'::regclass);


--
-- TOC entry 2422 (class 2604 OID 276625)
-- Name: tipo_documento id_tipo_documento; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_documento ALTER COLUMN id_tipo_documento SET DEFAULT nextval('rrhh.tipo_documento_id_tipo_documento_seq'::regclass);


--
-- TOC entry 2423 (class 2604 OID 276626)
-- Name: tipo_horario id_tipo_horario; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_horario ALTER COLUMN id_tipo_horario SET DEFAULT nextval('rrhh.tipo_horario_id_tipo_horario_seq'::regclass);


--
-- TOC entry 2424 (class 2604 OID 276627)
-- Name: tipo_infraccion id_tipo_infraccion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_infraccion ALTER COLUMN id_tipo_infraccion SET DEFAULT nextval('rrhh.tipo_infraccion_id_tipo_infraccion_seq'::regclass);


--
-- TOC entry 2425 (class 2604 OID 276628)
-- Name: tipo_memorandum id_tipo_memorandum; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_memorandum ALTER COLUMN id_tipo_memorandum SET DEFAULT nextval('rrhh.tipo_memorandum_id_tipo_memorandum_seq'::regclass);


--
-- TOC entry 2426 (class 2604 OID 276629)
-- Name: tipo_sancion id_tipo_sancion; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_sancion ALTER COLUMN id_tipo_sancion SET DEFAULT nextval('rrhh.tipo_sancion_id_tipo_sancion_seq'::regclass);


--
-- TOC entry 2427 (class 2604 OID 276630)
-- Name: tipo_tolerancia id_tipo_tolerancia; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_tolerancia ALTER COLUMN id_tipo_tolerancia SET DEFAULT nextval('rrhh.tipo_tolerancia_id_tipo_tolerancia_seq'::regclass);


--
-- TOC entry 2428 (class 2604 OID 276631)
-- Name: titulo id_titulo; Type: DEFAULT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.titulo ALTER COLUMN id_titulo SET DEFAULT nextval('rrhh.titulo_id_titulo_seq'::regclass);


--
-- TOC entry 2429 (class 2604 OID 276632)
-- Name: menu idmenu; Type: DEFAULT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.menu ALTER COLUMN idmenu SET DEFAULT nextval('seguridad.menu_idmenu_seq'::regclass);


--
-- TOC entry 2430 (class 2604 OID 276633)
-- Name: permiso idpermiso; Type: DEFAULT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.permiso ALTER COLUMN idpermiso SET DEFAULT nextval('seguridad.permiso_idpermiso_seq'::regclass);


--
-- TOC entry 2431 (class 2604 OID 276634)
-- Name: rol idrol; Type: DEFAULT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.rol ALTER COLUMN idrol SET DEFAULT nextval('seguridad.rol_idrol_seq'::regclass);


--
-- TOC entry 2432 (class 2604 OID 276635)
-- Name: sistema idsistema; Type: DEFAULT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.sistema ALTER COLUMN idsistema SET DEFAULT nextval('seguridad.sistema_idsistema_seq'::regclass);


--
-- TOC entry 2433 (class 2604 OID 276636)
-- Name: submenu idsubmenu; Type: DEFAULT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.submenu ALTER COLUMN idsubmenu SET DEFAULT nextval('seguridad.submenu_idsubmenu_seq'::regclass);


--
-- TOC entry 2434 (class 2604 OID 276637)
-- Name: usuario idusuario; Type: DEFAULT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuario ALTER COLUMN idusuario SET DEFAULT nextval('seguridad.usuario_idusuario_seq'::regclass);


--
-- TOC entry 2761 (class 0 OID 276222)
-- Dependencies: 186
-- Data for Name: cargos; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.cargos VALUES (1, '01', 'RESPONSABLE ADMINISTRADOR DE SISTEMAS', 'BORRADOR', true, '2021-03-01 19:15:06.783763', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL);
INSERT INTO estructura_organizacional.cargos VALUES (2, '02', 'DESARROLLADOR BACKEND ', 'BORRADOR', true, '2021-03-01 19:15:37.923541', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL);
INSERT INTO estructura_organizacional.cargos VALUES (3, '03', 'DESARROLLADOR FRONT END', 'BORRADOR', true, '2021-03-01 19:15:58.964026', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL);


--
-- TOC entry 2763 (class 0 OID 276228)
-- Dependencies: 188
-- Data for Name: categorias; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.categorias VALUES (1, 'EJECUTIVO', 'VIGENTE', true, '2021-03-01 19:47:52.906475', '2021-03-01 19:48:37.474123', '0:0:0:0:0:0:0:1', '0:0:0:0:0:0:0:1', 'alejandro.lima1', 'alejandro.lima1');
INSERT INTO estructura_organizacional.categorias VALUES (2, 'OPERATIVO', 'VIGENTE', true, '2021-03-01 19:48:01.045211', '2021-03-01 19:48:41.46806', '0:0:0:0:0:0:0:1', '0:0:0:0:0:0:0:1', 'alejandro.lima1', 'alejandro.lima1');
INSERT INTO estructura_organizacional.categorias VALUES (3, 'ADMINISTRATIVO', 'VIGENTE', true, '2021-03-01 19:48:15.539781', '2021-03-01 19:48:44.360556', '0:0:0:0:0:0:0:1', '0:0:0:0:0:0:0:1', 'alejandro.lima1', 'alejandro.lima1');


--
-- TOC entry 2765 (class 0 OID 276234)
-- Dependencies: 190
-- Data for Name: detalle_escala_salarial; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.detalle_escala_salarial VALUES (1, 5, 'VIGENTE', 7500.00, 2, 2, 1);
INSERT INTO estructura_organizacional.detalle_escala_salarial VALUES (2, 2, 'VIGENTE', 10000.00, 1, 1, 1);


--
-- TOC entry 2767 (class 0 OID 276239)
-- Dependencies: 192
-- Data for Name: direccion_administrativa; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.direccion_administrativa VALUES (1, '01', 'DIRECCION GENERAL DE ASUNTOS ADMINISTRATIVOS', 1, true, '2021-03-01 19:05:06.77604', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL, 1, 'DGGA');
INSERT INTO estructura_organizacional.direccion_administrativa VALUES (2, '02', 'DIRECCION GENERAL DE PLANIFICACION', 1, true, '2021-03-01 19:12:26.959082', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL, 1, 'DGPP');


--
-- TOC entry 2769 (class 0 OID 276245)
-- Dependencies: 194
-- Data for Name: entidad; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.entidad VALUES (1, '1', 'MINISTERIO DE LA PRESIDENCIA', true, '2021-03-01 19:04:23.984888', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL, 'MP');
INSERT INTO estructura_organizacional.entidad VALUES (2, '2', 'VICEMINISTERIO DE AUTONOMIAS', true, '2021-03-01 19:59:29.506133', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL, 'VMC');


--
-- TOC entry 2771 (class 0 OID 276251)
-- Dependencies: 196
-- Data for Name: escala_salarial; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.escala_salarial VALUES (2, 'ESCALA SECUNDARIA', 'BORRADOR', NULL, '2021-03-01', 1, 2);
INSERT INTO estructura_organizacional.escala_salarial VALUES (1, 'ESCALA SALARIAL OFICIAL', 'VIGENTE', NULL, '2021-03-01', 1, 1);


--
-- TOC entry 2773 (class 0 OID 276256)
-- Dependencies: 198
-- Data for Name: fuente_financiamiento; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.fuente_financiamiento VALUES (1, 'TGN', 'VIGENTE', true, '2021-03-01 19:40:40.118827', '2021-03-01 19:44:08.036893', '01 TESORO GENERAL DE LA NACION', '0:0:0:0:0:0:0:1', '0:0:0:0:0:0:0:1', 'alejandro.lima1', 'alejandro.lima1');
INSERT INTO estructura_organizacional.fuente_financiamiento VALUES (2, 'OTR', 'VIGENTE', true, '2021-03-01 19:43:24.013108', '2021-03-01 19:44:12.077708', 'OTROS RECURSO', '0:0:0:0:0:0:0:1', '0:0:0:0:0:0:0:1', 'alejandro.lima1', 'alejandro.lima1');


--
-- TOC entry 2775 (class 0 OID 276262)
-- Dependencies: 200
-- Data for Name: organigrama; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--



--
-- TOC entry 2776 (class 0 OID 276266)
-- Dependencies: 201
-- Data for Name: organigrama_detalle; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--



--
-- TOC entry 2779 (class 0 OID 276274)
-- Dependencies: 204
-- Data for Name: organo_financiador; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.organo_financiador VALUES (1, '001', 'TESORO GENERAL DE LA NACION', 1);
INSERT INTO estructura_organizacional.organo_financiador VALUES (2, '02', 'OTROS INGRESOS', 2);


--
-- TOC entry 2781 (class 0 OID 276282)
-- Dependencies: 206
-- Data for Name: puestos; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.puestos VALUES (1, '01', 'RESPONSABLE', 'BORRADOR', true, '2021-03-01 19:17:03.511697', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL);
INSERT INTO estructura_organizacional.puestos VALUES (2, '01', 'ADMINISTRADOR II', 'BORRADOR', true, '2021-03-01 19:17:55.093233', NULL, '2021-03-01', NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL);


--
-- TOC entry 2783 (class 0 OID 276288)
-- Dependencies: 208
-- Data for Name: unidad_organizacional; Type: TABLE DATA; Schema: estructura_organizacional; Owner: -
--

INSERT INTO estructura_organizacional.unidad_organizacional VALUES (1, 'UNIDAD DE TECNOLOGIA DE LA INFORMACION Y COMUNICACION', 1, true, '2021-03-01 19:13:55.849874', NULL, '2021-03-01', NULL, NULL, '0:0:0:0:0:0:0:1', NULL, 'alejandro.lima1', NULL, 1, 'UTIC');


--
-- TOC entry 2785 (class 0 OID 276297)
-- Dependencies: 210
-- Data for Name: gestion; Type: TABLE DATA; Schema: nucleo; Owner: -
--

INSERT INTO nucleo.gestion VALUES (1, 'VIGENTE', '2021');


--
-- TOC entry 2787 (class 0 OID 276305)
-- Dependencies: 212
-- Data for Name: persona; Type: TABLE DATA; Schema: nucleo; Owner: -
--

INSERT INTO nucleo.persona VALUES (1, 'OR', 'alima@presidencia.gob.bo', NULL, 'ALEJANDRO', '3119362', 'LIMA', 'MALDONADO', 1, 2);
INSERT INTO nucleo.persona VALUES (2, 'CB', 'shac11790@gmail.com', NULL, 'ADOLFO CESAR', '3779318', 'SILVESTRE', 'HURTADO', 1, 2);


--
-- TOC entry 2789 (class 0 OID 276313)
-- Dependencies: 214
-- Data for Name: biometrica_empleado; Type: TABLE DATA; Schema: reloj; Owner: -
--

INSERT INTO reloj.biometrica_empleado VALUES (1, NULL, 3779318, NULL, true, NULL, NULL, 2);
INSERT INTO reloj.biometrica_empleado VALUES (2, NULL, 3119362, NULL, true, NULL, NULL, 1);


--
-- TOC entry 2791 (class 0 OID 276318)
-- Dependencies: 216
-- Data for Name: marcador_biometrico; Type: TABLE DATA; Schema: reloj; Owner: -
--

INSERT INTO reloj.marcador_biometrico VALUES (1, true, '2020-09-29 09:00:00', NULL, 'Ninguno', NULL, '192.168.1.10', 'ZKTeco', 'MB160', false, NULL, true, 4370, true, true, 'CULTURA', 'aalvarez', NULL, NULL);


--
-- TOC entry 2793 (class 0 OID 276327)
-- Dependencies: 218
-- Data for Name: marcados; Type: TABLE DATA; Schema: reloj; Owner: -
--

INSERT INTO reloj.marcados VALUES (1, 1, true, '2021-04-12', '22:41:09', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (2, 1, true, '2021-04-12', '22:53:17', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (3, 1, true, '2021-04-12', '22:53:25', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (4, 1, true, '2021-04-12', '22:53:39', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (5, 3779318, true, '2021-04-13', '12:27:29', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (6, 3779318, true, '2021-04-13', '12:38:11', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (7, 3779318, true, '2021-04-13', '14:06:34', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (8, 3779318, true, '2021-04-13', '14:06:47', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (9, 3779318, true, '2021-04-13', '14:07:11', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (10, 3779318, true, '2021-04-13', '14:07:37', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (11, 3779318, true, '2021-04-13', '14:08:23', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (12, 3119362, true, '2021-04-13', '14:12:01', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (13, 7345398, true, '2021-05-25', '12:52:16', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (14, 7345398, true, '2021-05-25', '12:55:43', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (15, 7345398, true, '2021-05-25', '13:03:15', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (16, 7345398, true, '2021-05-25', '13:06:46', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (17, 7345398, true, '2021-05-25', '13:09:32', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (18, 7345398, true, '2021-05-25', '13:17:04', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (19, 7345398, true, '2021-05-25', '13:19:43', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (20, 3513476, true, '2021-05-25', '13:23:01', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (21, 7345398, true, '2021-05-25', '13:40:09', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (22, 7345398, true, '2021-05-25', '13:41:26', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (23, 7345398, true, '2021-05-25', '13:43:19', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (24, 3513476, true, '2021-05-25', '13:45:42', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (25, 3513476, true, '2021-05-25', '13:46:57', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (26, 7345398, true, '2021-05-25', '14:24:26', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (27, 4074434, true, '2021-05-25', '14:32:22', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (28, 4074434, true, '2021-05-25', '14:36:35', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (29, 7345398, true, '2021-05-25', '16:18:33', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (30, 7345398, true, '2021-05-25', '16:26:53', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (31, 7345398, true, '2021-05-25', '16:36:14', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (32, 7345398, true, '2021-05-26', '08:39:06', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (33, 7345398, true, '2021-05-26', '10:31:29', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (34, 7345398, true, '2021-05-26', '13:58:19', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (35, 7345398, true, '2021-05-26', '14:06:10', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (36, 7345398, true, '2021-05-26', '16:30:26', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (37, 7345398, true, '2021-05-27', '08:33:14', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (38, 7345398, true, '2021-05-27', '16:13:00', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (39, 7345398, true, '2021-05-28', '14:01:46', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (40, 7345398, true, '2021-05-28', '14:04:15', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (41, 7345398, true, '2021-05-28', '14:09:57', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (42, 4074434, true, '2021-05-28', '14:14:41', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (43, 3513476, true, '2021-05-28', '16:13:44', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (44, 7345398, true, '2021-05-29', '19:15:29', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (45, 3119362, true, '2021-05-29', '19:21:21', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (46, 3119362, true, '2021-05-29', '19:21:42', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (47, 3119362, true, '2021-05-29', '19:24:14', '192.168.1.10', 1);
INSERT INTO reloj.marcados VALUES (48, 3119362, true, '2021-05-29', '19:29:06', '192.168.1.10', 1);


--
-- TOC entry 2795 (class 0 OID 276333)
-- Dependencies: 220
-- Data for Name: registro_facial_biometrica; Type: TABLE DATA; Schema: reloj; Owner: -
--



--
-- TOC entry 2797 (class 0 OID 276341)
-- Dependencies: 222
-- Data for Name: registro_huella_biometrica; Type: TABLE DATA; Schema: reloj; Owner: -
--



--
-- TOC entry 2799 (class 0 OID 276349)
-- Dependencies: 224
-- Data for Name: cas; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2801 (class 0 OID 276354)
-- Dependencies: 226
-- Data for Name: centro_formacion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2803 (class 0 OID 276362)
-- Dependencies: 228
-- Data for Name: comision_estudio; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2804 (class 0 OID 276368)
-- Dependencies: 229
-- Data for Name: condicion_laboral; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2806 (class 0 OID 276373)
-- Dependencies: 231
-- Data for Name: contrato; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2807 (class 0 OID 276376)
-- Dependencies: 232
-- Data for Name: curso; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2809 (class 0 OID 276384)
-- Dependencies: 234
-- Data for Name: dependiente; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2811 (class 0 OID 276389)
-- Dependencies: 236
-- Data for Name: detalle_hora; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2813 (class 0 OID 276394)
-- Dependencies: 238
-- Data for Name: documento; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2815 (class 0 OID 276402)
-- Dependencies: 240
-- Data for Name: empleado; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.empleado VALUES (71109586, 8643549, 'CIUDAD DE LA PAZ EL ALTO', 'OR', '1969-12-13', 52347, 'ORH+', 1, 1);
INSERT INTO rrhh.empleado VALUES (79362568, 3779318, 'SUCRE TACNA ARICA', 'CB', '1969-05-20', NULL, 'ORH(+)', 2, 1);


--
-- TOC entry 2816 (class 0 OID 276405)
-- Dependencies: 241
-- Data for Name: feriado; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2818 (class 0 OID 276410)
-- Dependencies: 243
-- Data for Name: file_personal; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.file_personal VALUES (1, '2020-12-16', 1);
INSERT INTO rrhh.file_personal VALUES (2, '2021-04-13', 2);


--
-- TOC entry 2820 (class 0 OID 276415)
-- Dependencies: 245
-- Data for Name: genero; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.genero VALUES (1);
INSERT INTO rrhh.genero VALUES (2);


--
-- TOC entry 2821 (class 0 OID 276418)
-- Dependencies: 246
-- Data for Name: gestion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2823 (class 0 OID 276423)
-- Dependencies: 248
-- Data for Name: infraccion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2825 (class 0 OID 276428)
-- Dependencies: 250
-- Data for Name: infraestructura; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.infraestructura VALUES (1, 'MINISTERIO DE LA PRESIDENCIA', '-16.505563883660482', '-68.123517036438');


--
-- TOC entry 2827 (class 0 OID 276433)
-- Dependencies: 252
-- Data for Name: institucion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2829 (class 0 OID 276438)
-- Dependencies: 254
-- Data for Name: justificacion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2831 (class 0 OID 276443)
-- Dependencies: 256
-- Data for Name: kardex_asistencia; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.kardex_asistencia VALUES (1, true, '2021-04-13', '12:27:29', 2);
INSERT INTO rrhh.kardex_asistencia VALUES (2, true, '2021-04-13', '12:38:11', 2);
INSERT INTO rrhh.kardex_asistencia VALUES (3, true, '2021-04-13', '14:06:34', 2);
INSERT INTO rrhh.kardex_asistencia VALUES (4, true, '2021-04-13', '14:12:01', 1);
INSERT INTO rrhh.kardex_asistencia VALUES (5, true, '2021-05-29', '19:21:21', 1);
INSERT INTO rrhh.kardex_asistencia VALUES (6, true, '2021-05-29', '19:24:14', 1);
INSERT INTO rrhh.kardex_asistencia VALUES (7, true, '2021-05-29', '19:29:06', 1);


--
-- TOC entry 2833 (class 0 OID 276448)
-- Dependencies: 258
-- Data for Name: licencia; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2834 (class 0 OID 276451)
-- Dependencies: 259
-- Data for Name: limite_permitido; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2836 (class 0 OID 276456)
-- Dependencies: 261
-- Data for Name: memorandum; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2838 (class 0 OID 276461)
-- Dependencies: 263
-- Data for Name: oficina; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.oficina VALUES (1, 'DESARROLLO', true, 1);


--
-- TOC entry 2840 (class 0 OID 276466)
-- Dependencies: 265
-- Data for Name: parametricas; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.parametricas VALUES (1, 'F', 'FEMENINO', true);
INSERT INTO rrhh.parametricas VALUES (2, 'M', 'MASCULINO', true);


--
-- TOC entry 2842 (class 0 OID 276471)
-- Dependencies: 267
-- Data for Name: permiso; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2843 (class 0 OID 276474)
-- Dependencies: 268
-- Data for Name: piso; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.piso VALUES (1, 'Piso 7', 1);


--
-- TOC entry 2845 (class 0 OID 276479)
-- Dependencies: 270
-- Data for Name: planta; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2846 (class 0 OID 276482)
-- Dependencies: 271
-- Data for Name: recindir_condicion_laboral; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2848 (class 0 OID 276487)
-- Dependencies: 273
-- Data for Name: requisito; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2849 (class 0 OID 276490)
-- Dependencies: 274
-- Data for Name: tipo_contrato; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2851 (class 0 OID 276495)
-- Dependencies: 276
-- Data for Name: tipo_documento; Type: TABLE DATA; Schema: rrhh; Owner: -
--

INSERT INTO rrhh.tipo_documento VALUES (1, 'CEDULA DE IDENTIDAD', NULL);


--
-- TOC entry 2853 (class 0 OID 276500)
-- Dependencies: 278
-- Data for Name: tipo_horario; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2855 (class 0 OID 276505)
-- Dependencies: 280
-- Data for Name: tipo_infraccion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2857 (class 0 OID 276510)
-- Dependencies: 282
-- Data for Name: tipo_memorandum; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2859 (class 0 OID 276515)
-- Dependencies: 284
-- Data for Name: tipo_sancion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2861 (class 0 OID 276520)
-- Dependencies: 286
-- Data for Name: tipo_tolerancia; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2863 (class 0 OID 276525)
-- Dependencies: 288
-- Data for Name: titulo; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2865 (class 0 OID 276533)
-- Dependencies: 290
-- Data for Name: vacacion; Type: TABLE DATA; Schema: rrhh; Owner: -
--



--
-- TOC entry 2866 (class 0 OID 276536)
-- Dependencies: 291
-- Data for Name: menu; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.menu VALUES (1, true, 'Creación de Sistemas, Roles y Permisos', true, '2020-10-28 00:00:00', 'fas fa-cog', 'PERMISO', 1);
INSERT INTO seguridad.menu VALUES (2, true, 'Administración de Menus y Sub-Menus', true, '2020-10-28 00:00:00', 'fas fa-cogs', 'MENU', 1);
INSERT INTO seguridad.menu VALUES (3, true, 'Registro de Usuarios', true, '2020-10-28 00:00:00', 'fas fa-user', 'PERSONA', 1);
INSERT INTO seguridad.menu VALUES (4, true, 'Registro de Parametros', true, '2020-10-28 00:00:00', 'fas fa-cog', 'PARAMETROS', 1);
INSERT INTO seguridad.menu VALUES (5, true, 'Administración de Marcadores Biometricos', true, '2020-10-28 00:00:00', 'fas fa-hdd', 'MARCADORES', 2);
INSERT INTO seguridad.menu VALUES (6, true, 'Lista de todos los marcados del biometrico', true, '2020-10-28 00:00:00', 'fas fa-address-card', 'LECTURAS REGISTRADAS', 2);
INSERT INTO seguridad.menu VALUES (7, true, 'Se define la Estructura Organizacional', true, '2020-10-28 00:00:00', 'fas fa-dot-circle', 'ESTRUCTURA ORGANIZACIONAL', 4);
INSERT INTO seguridad.menu VALUES (8, true, 'Se define la Escala Salarial', true, '2020-10-28 00:00:00', 'fas fa-dot-circle', 'Escala Salarial', 4);
INSERT INTO seguridad.menu VALUES (9, true, 'Registrar al Personal en Recursos Humanos', true, '2020-10-28 00:00:00', 'fas fa-users', 'REGISTRO DE PERSONAL', 3);
INSERT INTO seguridad.menu VALUES (10, true, 'Administracion de licencias, vacaciones, permisos y asistencia del personal', true, '2020-10-28 00:00:00', 'fas fa-university', 'CONTROL PERSONAL', 3);
INSERT INTO seguridad.menu VALUES (11, true, 'Informacion y solicitudes necesarias', true, '2020-10-28 00:00:00', 'fas fa-neuter', 'FUNCIONARIO', 3);
INSERT INTO seguridad.menu VALUES (12, true, 'Administración de diferentes opciones en el Sistema', true, '2020-10-28 00:00:00', 'fas fa-unlock', 'ADMINISTRACION', 3);
INSERT INTO seguridad.menu VALUES (13, true, 'Administración de Organigrama', true, '2020-10-28 00:00:00', 'fas fa-unlock', 'ORGANIGRAMA', 4);


--
-- TOC entry 2868 (class 0 OID 276541)
-- Dependencies: 293
-- Data for Name: permiso; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.permiso VALUES (1, 'Administrador de Sistemas', 'ADMIN', 's/o');


--
-- TOC entry 2870 (class 0 OID 276549)
-- Dependencies: 295
-- Data for Name: permisorol; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.permisorol VALUES (1, 1);
INSERT INTO seguridad.permisorol VALUES (1, 2);
INSERT INTO seguridad.permisorol VALUES (1, 3);
INSERT INTO seguridad.permisorol VALUES (1, 4);


--
-- TOC entry 2871 (class 0 OID 276552)
-- Dependencies: 296
-- Data for Name: rol; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.rol VALUES (1, 'Administrador del sistema', true, '2020-10-28', 'ROL_REGISTRARSISTEMA_ADMIN', 1);
INSERT INTO seguridad.rol VALUES (2, 'Administrador del sistema', true, '2020-10-28', 'ROL_APPRELOJ_ADMIN', 2);
INSERT INTO seguridad.rol VALUES (3, 'Administrador del sistema', true, '2020-10-28', 'ROL_APPRRHH_ADMIN', 3);
INSERT INTO seguridad.rol VALUES (4, 'Administrador del sistema', true, '2020-10-28', 'ROL_APPEO_ADMIN', 4);


--
-- TOC entry 2873 (class 0 OID 276557)
-- Dependencies: 298
-- Data for Name: rolsubmenu; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.rolsubmenu VALUES (1, 1);
INSERT INTO seguridad.rolsubmenu VALUES (1, 2);
INSERT INTO seguridad.rolsubmenu VALUES (1, 3);
INSERT INTO seguridad.rolsubmenu VALUES (1, 4);
INSERT INTO seguridad.rolsubmenu VALUES (1, 5);
INSERT INTO seguridad.rolsubmenu VALUES (1, 6);
INSERT INTO seguridad.rolsubmenu VALUES (1, 7);
INSERT INTO seguridad.rolsubmenu VALUES (2, 8);
INSERT INTO seguridad.rolsubmenu VALUES (2, 9);
INSERT INTO seguridad.rolsubmenu VALUES (4, 10);
INSERT INTO seguridad.rolsubmenu VALUES (4, 11);
INSERT INTO seguridad.rolsubmenu VALUES (4, 12);
INSERT INTO seguridad.rolsubmenu VALUES (4, 13);
INSERT INTO seguridad.rolsubmenu VALUES (4, 14);
INSERT INTO seguridad.rolsubmenu VALUES (4, 15);
INSERT INTO seguridad.rolsubmenu VALUES (4, 16);
INSERT INTO seguridad.rolsubmenu VALUES (4, 17);
INSERT INTO seguridad.rolsubmenu VALUES (4, 18);
INSERT INTO seguridad.rolsubmenu VALUES (4, 19);
INSERT INTO seguridad.rolsubmenu VALUES (4, 37);
INSERT INTO seguridad.rolsubmenu VALUES (4, 38);
INSERT INTO seguridad.rolsubmenu VALUES (3, 20);
INSERT INTO seguridad.rolsubmenu VALUES (3, 21);
INSERT INTO seguridad.rolsubmenu VALUES (3, 22);
INSERT INTO seguridad.rolsubmenu VALUES (3, 23);
INSERT INTO seguridad.rolsubmenu VALUES (3, 24);
INSERT INTO seguridad.rolsubmenu VALUES (3, 25);
INSERT INTO seguridad.rolsubmenu VALUES (3, 26);
INSERT INTO seguridad.rolsubmenu VALUES (3, 27);
INSERT INTO seguridad.rolsubmenu VALUES (3, 28);
INSERT INTO seguridad.rolsubmenu VALUES (3, 29);
INSERT INTO seguridad.rolsubmenu VALUES (3, 30);
INSERT INTO seguridad.rolsubmenu VALUES (3, 31);
INSERT INTO seguridad.rolsubmenu VALUES (3, 32);
INSERT INTO seguridad.rolsubmenu VALUES (3, 33);
INSERT INTO seguridad.rolsubmenu VALUES (3, 34);
INSERT INTO seguridad.rolsubmenu VALUES (3, 35);
INSERT INTO seguridad.rolsubmenu VALUES (3, 36);
INSERT INTO seguridad.rolsubmenu VALUES (3, 39);


--
-- TOC entry 2874 (class 0 OID 276560)
-- Dependencies: 299
-- Data for Name: sistema; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.sistema VALUES (1, 3600, true, NULL, 'password,refresh_token', true, 'ssoadmin', 'insanedevil', 'alima', 'modulo que administra la configuracion sso', '2020-09-21', 'fas fa-desktop', '192.168.12.12', 'MODULO DE ADMINISTRACION SSO ', 3600, 'localhost:4300', 'oauth2-resource', 'read,write', false, true, 'registrarSistema');
INSERT INTO seguridad.sistema VALUES (2, 3600, true, ' ', 'password,refresh_token', true, '630e5cc5-fd07-4151-8dfe-c3406b9d8b45appReloj', 'acb7ad71-5a1e-47a5-b940-c144713b0082', 'admin', 'Administración de los Marcadores Biométricos', '2020-09-28', 'fas fa-cog', '0:0:0:0:0:0:0:1', 'Modulo Marcadores Biométricos', 3600, 'localhost:4700', 'oauth2-resource', 'read,write', false, true, 'appReloj');
INSERT INTO seguridad.sistema VALUES (4, 3600, true, ' ', 'password,refresh_token', true, 'dc139ac1-d10f-468f-a954-e93fe6a3957dappeo', 'b4ecf674-1779-46b6-b7cc-4452cdd58b04', 'admin', 'Administra la Estructura Organica del Ministerio de la presidencia', '2020-09-28', 'fas fa-cog', '0:0:0:0:0:0:0:1', 'Modulo Estructura Organizacional', 3600, 'localhost:4500', 'oauth2-resource', 'read,write', false, true, 'appeo');
INSERT INTO seguridad.sistema VALUES (3, 3600, true, ' ', 'password,refresh_token', true, '850c0ad5-4936-4701-a315-aec7eb9cd5a6appRRHH', 'f6e872ec-befa-40e7-8cca-b4d16260e7a4', 'admin', 'Administracion y Control de Recursos Humanos', '2020-10-21', 'fas fa-newspaper', '192.168.12.10', 'Modulo Recursos Humanos', 3600, 'localhost:4800', 'oauth2-resource', 'read,write', false, true, 'appRRHH');


--
-- TOC entry 2876 (class 0 OID 276568)
-- Dependencies: 301
-- Data for Name: submenu; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.submenu VALUES (1, true, '2020-10-28 00:00:00', 'Roles', 'rol', 1);
INSERT INTO seguridad.submenu VALUES (2, true, '2020-10-28 00:00:00', 'Permisos', 'permiso', 1);
INSERT INTO seguridad.submenu VALUES (3, true, '2020-10-28 00:00:00', 'Sistemas', 'sistema', 1);
INSERT INTO seguridad.submenu VALUES (4, true, '2020-10-28 00:00:00', 'Menu', 'menu', 2);
INSERT INTO seguridad.submenu VALUES (5, true, '2020-10-28 00:00:00', 'Sub-Menu', 'submenu', 2);
INSERT INTO seguridad.submenu VALUES (6, true, '2020-10-28 00:00:00', 'Personas', 'persona', 3);
INSERT INTO seguridad.submenu VALUES (7, true, '2020-10-28 00:00:00', 'Gestión', 'gestion', 4);
INSERT INTO seguridad.submenu VALUES (8, true, '2020-10-28 00:00:00', 'Marcadores', 'marcadores', 5);
INSERT INTO seguridad.submenu VALUES (9, true, '2020-10-28 00:00:00', 'Marcados', 'marcados', 6);
INSERT INTO seguridad.submenu VALUES (10, true, '2020-10-28 00:00:00', 'Entidad', 'entidad', 7);
INSERT INTO seguridad.submenu VALUES (11, true, '2020-10-28 00:00:00', 'Dirección Administrativas', 'direcciones_administrativas', 7);
INSERT INTO seguridad.submenu VALUES (12, true, '2020-10-28 00:00:00', 'Unidad Organizacional', 'unidad_organizacional', 7);
INSERT INTO seguridad.submenu VALUES (13, true, '2020-10-28 00:00:00', 'Cargo', 'cargo', 7);
INSERT INTO seguridad.submenu VALUES (14, true, '2020-10-28 00:00:00', 'Puesto', 'puesto', 7);
INSERT INTO seguridad.submenu VALUES (15, true, '2020-10-28 00:00:00', 'Categorias', 'categoria', 8);
INSERT INTO seguridad.submenu VALUES (16, true, '2020-10-28 00:00:00', 'Fuente Financiamiento', 'fuentefinanciamiento', 8);
INSERT INTO seguridad.submenu VALUES (17, true, '2020-10-28 00:00:00', 'Organo Financiador', 'organofinanciador', 8);
INSERT INTO seguridad.submenu VALUES (18, true, '2020-10-28 00:00:00', 'Escala Salarial', 'escalasalarial', 8);
INSERT INTO seguridad.submenu VALUES (19, true, '2020-10-28 00:00:00', 'Detalle Escala Salarial', 'detalleescalasalarial', 8);
INSERT INTO seguridad.submenu VALUES (20, true, '2020-10-28 00:00:00', 'Funcionarios', 'empleado', 9);
INSERT INTO seguridad.submenu VALUES (21, true, '2020-10-28 00:00:00', 'File Personal', 'filepersonal', 9);
INSERT INTO seguridad.submenu VALUES (22, true, '2020-10-28 00:00:00', 'Asistencia General', 'kardexpersonal', 10);
INSERT INTO seguridad.submenu VALUES (23, true, '2020-10-28 00:00:00', 'Kardex Licencias', 'kardexlicencias', 11);
INSERT INTO seguridad.submenu VALUES (24, true, '2020-10-28 00:00:00', 'Kardex Permisos', 'kpermisos', 11);
INSERT INTO seguridad.submenu VALUES (25, true, '2020-10-28 00:00:00', 'Kardex Vacación', 'vacacion', 11);
INSERT INTO seguridad.submenu VALUES (26, true, '2020-10-28 00:00:00', 'Solicitud Comisión Estudio', 'comisionestudio', 11);
INSERT INTO seguridad.submenu VALUES (27, true, '2020-10-28 00:00:00', 'Ver Asistencia', 'kardexfuncionario', 11);
INSERT INTO seguridad.submenu VALUES (28, true, '2020-10-28 00:00:00', 'Infraestructura', 'infraestructura', 12);
INSERT INTO seguridad.submenu VALUES (29, true, '2020-10-28 00:00:00', 'Pisos', 'piso', 12);
INSERT INTO seguridad.submenu VALUES (30, true, '2020-10-28 00:00:00', 'Tipo Documento', 'tipodocumento', 12);
INSERT INTO seguridad.submenu VALUES (31, true, '2020-10-28 00:00:00', 'Tipo Memorandum', 'tipomemorandum', 12);
INSERT INTO seguridad.submenu VALUES (32, true, '2020-10-28 00:00:00', 'Tipo Contrato', 'tipocontrato', 12);
INSERT INTO seguridad.submenu VALUES (33, true, '2020-10-28 00:00:00', 'Centro Formación', 'centroformacion', 12);
INSERT INTO seguridad.submenu VALUES (34, true, '2020-10-28 00:00:00', 'Institución', 'institucion', 12);
INSERT INTO seguridad.submenu VALUES (35, true, '2020-10-28 00:00:00', 'Requisitos', 'requisito', 12);
INSERT INTO seguridad.submenu VALUES (36, true, '2020-10-28 00:00:00', 'Género', 'genero', 12);
INSERT INTO seguridad.submenu VALUES (37, true, '2020-10-28 00:00:00', 'Oficina', 'oficina', 12);
INSERT INTO seguridad.submenu VALUES (38, true, '2020-10-28 00:00:00', 'Organigrama', 'organigrama', 13);
INSERT INTO seguridad.submenu VALUES (39, true, '2020-10-28 00:00:00', 'Detalle Organigrama', 'organigrama_detalle', 13);


--
-- TOC entry 2878 (class 0 OID 276576)
-- Dependencies: 303
-- Data for Name: usuario; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.usuario VALUES (1, true, '$2a$08$sixuq8siFEk0CBpzpwzGNOFtdN4gxq3rFPB8ssGcY7oLe7djtnzjC', '2020-10-27', 'alejandro.lima1', 1);
INSERT INTO seguridad.usuario VALUES (2, true, '$2a$10$YwAj1fYlcELApJeinldRzeZvovWrBiPmheknNrsF8Cw4B2HIvswwC', '2021-04-13', 'adolfo.silvestre2', 2);


--
-- TOC entry 2880 (class 0 OID 276581)
-- Dependencies: 305
-- Data for Name: usuariopermiso; Type: TABLE DATA; Schema: seguridad; Owner: -
--

INSERT INTO seguridad.usuariopermiso VALUES (1, 1);
INSERT INTO seguridad.usuariopermiso VALUES (2, 1);


--
-- TOC entry 2941 (class 0 OID 0)
-- Dependencies: 187
-- Name: cargos_idcargo_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.cargos_idcargo_seq', 3, true);


--
-- TOC entry 2942 (class 0 OID 0)
-- Dependencies: 189
-- Name: categorias_idcategoria_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.categorias_idcategoria_seq', 3, true);


--
-- TOC entry 2943 (class 0 OID 0)
-- Dependencies: 191
-- Name: detalle_escala_salarial_id_detalle_escala_salarial_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.detalle_escala_salarial_id_detalle_escala_salarial_seq', 2, true);


--
-- TOC entry 2944 (class 0 OID 0)
-- Dependencies: 193
-- Name: direccion_administrativa_idda_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.direccion_administrativa_idda_seq', 2, true);


--
-- TOC entry 2945 (class 0 OID 0)
-- Dependencies: 195
-- Name: entidad_identidad_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.entidad_identidad_seq', 2, true);


--
-- TOC entry 2946 (class 0 OID 0)
-- Dependencies: 197
-- Name: escala_salarial_id_escala_salarial_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.escala_salarial_id_escala_salarial_seq', 2, true);


--
-- TOC entry 2947 (class 0 OID 0)
-- Dependencies: 199
-- Name: fuente_financiamiento_id_fuente_financiamiento_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.fuente_financiamiento_id_fuente_financiamiento_seq', 2, true);


--
-- TOC entry 2948 (class 0 OID 0)
-- Dependencies: 202
-- Name: organigrama_detalle_idorganigramadetalle_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.organigrama_detalle_idorganigramadetalle_seq', 1, false);


--
-- TOC entry 2949 (class 0 OID 0)
-- Dependencies: 203
-- Name: organigrama_idorganigrama_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.organigrama_idorganigrama_seq', 1, false);


--
-- TOC entry 2950 (class 0 OID 0)
-- Dependencies: 205
-- Name: organo_financiador_id_organo_financiador_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.organo_financiador_id_organo_financiador_seq', 2, true);


--
-- TOC entry 2951 (class 0 OID 0)
-- Dependencies: 207
-- Name: puestos_idpuesto_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.puestos_idpuesto_seq', 2, true);


--
-- TOC entry 2952 (class 0 OID 0)
-- Dependencies: 209
-- Name: unidad_organizacional_iduo_seq; Type: SEQUENCE SET; Schema: estructura_organizacional; Owner: -
--

SELECT pg_catalog.setval('estructura_organizacional.unidad_organizacional_iduo_seq', 1, true);


--
-- TOC entry 2953 (class 0 OID 0)
-- Dependencies: 211
-- Name: gestion_id_gestion_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: -
--

SELECT pg_catalog.setval('nucleo.gestion_id_gestion_seq', 1, true);


--
-- TOC entry 2954 (class 0 OID 0)
-- Dependencies: 213
-- Name: persona_idpersona_seq; Type: SEQUENCE SET; Schema: nucleo; Owner: -
--

SELECT pg_catalog.setval('nucleo.persona_idpersona_seq', 2, true);


--
-- TOC entry 2955 (class 0 OID 0)
-- Dependencies: 215
-- Name: biometrica_empleado_id_biometrica_empleado_seq; Type: SEQUENCE SET; Schema: reloj; Owner: -
--

SELECT pg_catalog.setval('reloj.biometrica_empleado_id_biometrica_empleado_seq', 2, true);


--
-- TOC entry 2956 (class 0 OID 0)
-- Dependencies: 217
-- Name: marcador_biometrico_idmarcador_seq; Type: SEQUENCE SET; Schema: reloj; Owner: -
--

SELECT pg_catalog.setval('reloj.marcador_biometrico_idmarcador_seq', 1, true);


--
-- TOC entry 2957 (class 0 OID 0)
-- Dependencies: 219
-- Name: marcados_id_marcados_seq; Type: SEQUENCE SET; Schema: reloj; Owner: -
--

SELECT pg_catalog.setval('reloj.marcados_id_marcados_seq', 48, true);


--
-- TOC entry 2958 (class 0 OID 0)
-- Dependencies: 221
-- Name: registro_facial_biometrica_id_registro_facial_bio_long_seq; Type: SEQUENCE SET; Schema: reloj; Owner: -
--

SELECT pg_catalog.setval('reloj.registro_facial_biometrica_id_registro_facial_bio_long_seq', 1, false);


--
-- TOC entry 2959 (class 0 OID 0)
-- Dependencies: 223
-- Name: registro_huella_biometrica_id_registro_huella_biometrica_seq; Type: SEQUENCE SET; Schema: reloj; Owner: -
--

SELECT pg_catalog.setval('reloj.registro_huella_biometrica_id_registro_huella_biometrica_seq', 1, false);


--
-- TOC entry 2960 (class 0 OID 0)
-- Dependencies: 225
-- Name: cas_id_cas_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.cas_id_cas_seq', 1, false);


--
-- TOC entry 2961 (class 0 OID 0)
-- Dependencies: 227
-- Name: centro_formacion_id_centro_formacion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.centro_formacion_id_centro_formacion_seq', 1, false);


--
-- TOC entry 2962 (class 0 OID 0)
-- Dependencies: 230
-- Name: condicion_laboral_id_condicion_laboral_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.condicion_laboral_id_condicion_laboral_seq', 1, false);


--
-- TOC entry 2963 (class 0 OID 0)
-- Dependencies: 233
-- Name: curso_id_curso_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.curso_id_curso_seq', 1, false);


--
-- TOC entry 2964 (class 0 OID 0)
-- Dependencies: 235
-- Name: dependiente_id_dependiente_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.dependiente_id_dependiente_seq', 1, false);


--
-- TOC entry 2965 (class 0 OID 0)
-- Dependencies: 237
-- Name: detalle_hora_id_detalle_hora_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.detalle_hora_id_detalle_hora_seq', 1, false);


--
-- TOC entry 2966 (class 0 OID 0)
-- Dependencies: 239
-- Name: documento_id_documento_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.documento_id_documento_seq', 1, false);


--
-- TOC entry 2967 (class 0 OID 0)
-- Dependencies: 242
-- Name: feriado_id_feriado_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.feriado_id_feriado_seq', 1, false);


--
-- TOC entry 2968 (class 0 OID 0)
-- Dependencies: 244
-- Name: file_personal_id_file_personal_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.file_personal_id_file_personal_seq', 2, true);


--
-- TOC entry 2969 (class 0 OID 0)
-- Dependencies: 247
-- Name: gestion_id_gestion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.gestion_id_gestion_seq', 1, false);


--
-- TOC entry 2970 (class 0 OID 0)
-- Dependencies: 249
-- Name: infraccion_id_infraccion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.infraccion_id_infraccion_seq', 1, false);


--
-- TOC entry 2971 (class 0 OID 0)
-- Dependencies: 251
-- Name: infraestructura_id_infraestructura_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.infraestructura_id_infraestructura_seq', 1, true);


--
-- TOC entry 2972 (class 0 OID 0)
-- Dependencies: 253
-- Name: institucion_id_institucion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.institucion_id_institucion_seq', 1, false);


--
-- TOC entry 2973 (class 0 OID 0)
-- Dependencies: 255
-- Name: justificacion_id_justificacion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.justificacion_id_justificacion_seq', 1, false);


--
-- TOC entry 2974 (class 0 OID 0)
-- Dependencies: 257
-- Name: kardex_asistencia_id_kardex_asistencia_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.kardex_asistencia_id_kardex_asistencia_seq', 7, true);


--
-- TOC entry 2975 (class 0 OID 0)
-- Dependencies: 260
-- Name: limite_permitido_id_limite_permitido_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.limite_permitido_id_limite_permitido_seq', 1, false);


--
-- TOC entry 2976 (class 0 OID 0)
-- Dependencies: 262
-- Name: memorandum_id_memorandu_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.memorandum_id_memorandu_seq', 1, false);


--
-- TOC entry 2977 (class 0 OID 0)
-- Dependencies: 264
-- Name: oficina_id_oficina_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.oficina_id_oficina_seq', 1, true);


--
-- TOC entry 2978 (class 0 OID 0)
-- Dependencies: 266
-- Name: parametricas_id_parametrica_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.parametricas_id_parametrica_seq', 2, true);


--
-- TOC entry 2979 (class 0 OID 0)
-- Dependencies: 269
-- Name: piso_id_piso_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.piso_id_piso_seq', 1, true);


--
-- TOC entry 2980 (class 0 OID 0)
-- Dependencies: 272
-- Name: recindir_condicion_laboral_id_recindir_condicion_laboral_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.recindir_condicion_laboral_id_recindir_condicion_laboral_seq', 1, false);


--
-- TOC entry 2981 (class 0 OID 0)
-- Dependencies: 275
-- Name: tipo_contrato_id_tipo_contrato_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_contrato_id_tipo_contrato_seq', 1, false);


--
-- TOC entry 2982 (class 0 OID 0)
-- Dependencies: 277
-- Name: tipo_documento_id_tipo_documento_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_documento_id_tipo_documento_seq', 1, true);


--
-- TOC entry 2983 (class 0 OID 0)
-- Dependencies: 279
-- Name: tipo_horario_id_tipo_horario_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_horario_id_tipo_horario_seq', 1, false);


--
-- TOC entry 2984 (class 0 OID 0)
-- Dependencies: 281
-- Name: tipo_infraccion_id_tipo_infraccion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_infraccion_id_tipo_infraccion_seq', 1, false);


--
-- TOC entry 2985 (class 0 OID 0)
-- Dependencies: 283
-- Name: tipo_memorandum_id_tipo_memorandum_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_memorandum_id_tipo_memorandum_seq', 1, false);


--
-- TOC entry 2986 (class 0 OID 0)
-- Dependencies: 285
-- Name: tipo_sancion_id_tipo_sancion_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_sancion_id_tipo_sancion_seq', 1, false);


--
-- TOC entry 2987 (class 0 OID 0)
-- Dependencies: 287
-- Name: tipo_tolerancia_id_tipo_tolerancia_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.tipo_tolerancia_id_tipo_tolerancia_seq', 1, false);


--
-- TOC entry 2988 (class 0 OID 0)
-- Dependencies: 289
-- Name: titulo_id_titulo_seq; Type: SEQUENCE SET; Schema: rrhh; Owner: -
--

SELECT pg_catalog.setval('rrhh.titulo_id_titulo_seq', 1, false);


--
-- TOC entry 2989 (class 0 OID 0)
-- Dependencies: 292
-- Name: menu_idmenu_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: -
--

SELECT pg_catalog.setval('seguridad.menu_idmenu_seq', 13, true);


--
-- TOC entry 2990 (class 0 OID 0)
-- Dependencies: 294
-- Name: permiso_idpermiso_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: -
--

SELECT pg_catalog.setval('seguridad.permiso_idpermiso_seq', 1, true);


--
-- TOC entry 2991 (class 0 OID 0)
-- Dependencies: 297
-- Name: rol_idrol_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: -
--

SELECT pg_catalog.setval('seguridad.rol_idrol_seq', 4, true);


--
-- TOC entry 2992 (class 0 OID 0)
-- Dependencies: 300
-- Name: sistema_idsistema_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: -
--

SELECT pg_catalog.setval('seguridad.sistema_idsistema_seq', 4, true);


--
-- TOC entry 2993 (class 0 OID 0)
-- Dependencies: 302
-- Name: submenu_idsubmenu_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: -
--

SELECT pg_catalog.setval('seguridad.submenu_idsubmenu_seq', 39, true);


--
-- TOC entry 2994 (class 0 OID 0)
-- Dependencies: 304
-- Name: usuario_idusuario_seq; Type: SEQUENCE SET; Schema: seguridad; Owner: -
--

SELECT pg_catalog.setval('seguridad.usuario_idusuario_seq', 2, true);


--
-- TOC entry 2436 (class 2606 OID 276639)
-- Name: cargos cargos_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.cargos
    ADD CONSTRAINT cargos_pkey PRIMARY KEY (idcargo);


--
-- TOC entry 2438 (class 2606 OID 276641)
-- Name: categorias categorias_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.categorias
    ADD CONSTRAINT categorias_pkey PRIMARY KEY (idcategoria);


--
-- TOC entry 2440 (class 2606 OID 276643)
-- Name: detalle_escala_salarial detalle_escala_salarial_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT detalle_escala_salarial_pkey PRIMARY KEY (id_detalle_escala_salarial);


--
-- TOC entry 2442 (class 2606 OID 276645)
-- Name: direccion_administrativa direccion_administrativa_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.direccion_administrativa
    ADD CONSTRAINT direccion_administrativa_pkey PRIMARY KEY (idda);


--
-- TOC entry 2444 (class 2606 OID 276647)
-- Name: entidad entidad_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.entidad
    ADD CONSTRAINT entidad_pkey PRIMARY KEY (identidad);


--
-- TOC entry 2446 (class 2606 OID 276649)
-- Name: escala_salarial escala_salarial_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial
    ADD CONSTRAINT escala_salarial_pkey PRIMARY KEY (id_escala_salarial);


--
-- TOC entry 2448 (class 2606 OID 276651)
-- Name: fuente_financiamiento fuente_financiamiento_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.fuente_financiamiento
    ADD CONSTRAINT fuente_financiamiento_pkey PRIMARY KEY (id_fuente_financiamiento);


--
-- TOC entry 2452 (class 2606 OID 276653)
-- Name: organigrama_detalle organigrama_detalle_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT organigrama_detalle_pkey PRIMARY KEY (idorganigramadetalle);


--
-- TOC entry 2450 (class 2606 OID 276655)
-- Name: organigrama organigrama_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama
    ADD CONSTRAINT organigrama_pkey PRIMARY KEY (idorganigrama);


--
-- TOC entry 2454 (class 2606 OID 276657)
-- Name: organo_financiador organo_financiador_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organo_financiador
    ADD CONSTRAINT organo_financiador_pkey PRIMARY KEY (id_organo_financiador);


--
-- TOC entry 2456 (class 2606 OID 276659)
-- Name: puestos puestos_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.puestos
    ADD CONSTRAINT puestos_pkey PRIMARY KEY (idpuesto);


--
-- TOC entry 2458 (class 2606 OID 276661)
-- Name: unidad_organizacional unidad_organizacional_pkey; Type: CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.unidad_organizacional
    ADD CONSTRAINT unidad_organizacional_pkey PRIMARY KEY (iduo);


--
-- TOC entry 2460 (class 2606 OID 276663)
-- Name: gestion gestion_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: -
--

ALTER TABLE ONLY nucleo.gestion
    ADD CONSTRAINT gestion_pkey PRIMARY KEY (id_gestion);


--
-- TOC entry 2462 (class 2606 OID 276665)
-- Name: persona persona_pkey; Type: CONSTRAINT; Schema: nucleo; Owner: -
--

ALTER TABLE ONLY nucleo.persona
    ADD CONSTRAINT persona_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 2464 (class 2606 OID 276667)
-- Name: biometrica_empleado biometrica_empleado_pkey; Type: CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.biometrica_empleado
    ADD CONSTRAINT biometrica_empleado_pkey PRIMARY KEY (id_biometrica_empleado);


--
-- TOC entry 2468 (class 2606 OID 276669)
-- Name: marcador_biometrico marcador_biometrico_pkey; Type: CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.marcador_biometrico
    ADD CONSTRAINT marcador_biometrico_pkey PRIMARY KEY (idmarcador);


--
-- TOC entry 2470 (class 2606 OID 276671)
-- Name: marcados marcados_pkey; Type: CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.marcados
    ADD CONSTRAINT marcados_pkey PRIMARY KEY (id_marcados);


--
-- TOC entry 2472 (class 2606 OID 276673)
-- Name: registro_facial_biometrica registro_facial_biometrica_pkey; Type: CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.registro_facial_biometrica
    ADD CONSTRAINT registro_facial_biometrica_pkey PRIMARY KEY (id_registro_facial_bio_long);


--
-- TOC entry 2474 (class 2606 OID 276675)
-- Name: registro_huella_biometrica registro_huella_biometrica_pkey; Type: CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.registro_huella_biometrica
    ADD CONSTRAINT registro_huella_biometrica_pkey PRIMARY KEY (id_registro_huella_biometrica);


--
-- TOC entry 2466 (class 2606 OID 276677)
-- Name: biometrica_empleado uk_idnbwnyqw6o68q1x4vf4gcmhh; Type: CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.biometrica_empleado
    ADD CONSTRAINT uk_idnbwnyqw6o68q1x4vf4gcmhh UNIQUE (codigo);


--
-- TOC entry 2476 (class 2606 OID 276679)
-- Name: cas cas_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.cas
    ADD CONSTRAINT cas_pkey PRIMARY KEY (id_cas);


--
-- TOC entry 2478 (class 2606 OID 276681)
-- Name: centro_formacion centro_formacion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.centro_formacion
    ADD CONSTRAINT centro_formacion_pkey PRIMARY KEY (id_centro_formacion);


--
-- TOC entry 2480 (class 2606 OID 276683)
-- Name: comision_estudio comision_estudio_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.comision_estudio
    ADD CONSTRAINT comision_estudio_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 2482 (class 2606 OID 276685)
-- Name: condicion_laboral condicion_laboral_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.condicion_laboral
    ADD CONSTRAINT condicion_laboral_pkey PRIMARY KEY (id_condicion_laboral);


--
-- TOC entry 2484 (class 2606 OID 276687)
-- Name: contrato contrato_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.contrato
    ADD CONSTRAINT contrato_pkey PRIMARY KEY (id_condicion_laboral);


--
-- TOC entry 2486 (class 2606 OID 276689)
-- Name: curso curso_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.curso
    ADD CONSTRAINT curso_pkey PRIMARY KEY (id_curso);


--
-- TOC entry 2488 (class 2606 OID 276691)
-- Name: dependiente dependiente_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.dependiente
    ADD CONSTRAINT dependiente_pkey PRIMARY KEY (id_dependiente);


--
-- TOC entry 2490 (class 2606 OID 276693)
-- Name: detalle_hora detalle_hora_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.detalle_hora
    ADD CONSTRAINT detalle_hora_pkey PRIMARY KEY (id_detalle_hora);


--
-- TOC entry 2492 (class 2606 OID 276695)
-- Name: documento documento_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.documento
    ADD CONSTRAINT documento_pkey PRIMARY KEY (id_documento);


--
-- TOC entry 2494 (class 2606 OID 276697)
-- Name: empleado empleado_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT empleado_pkey PRIMARY KEY (idpersona);


--
-- TOC entry 2498 (class 2606 OID 276699)
-- Name: feriado feriado_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.feriado
    ADD CONSTRAINT feriado_pkey PRIMARY KEY (id_feriado);


--
-- TOC entry 2500 (class 2606 OID 276701)
-- Name: file_personal file_personal_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.file_personal
    ADD CONSTRAINT file_personal_pkey PRIMARY KEY (id_file_personal);


--
-- TOC entry 2502 (class 2606 OID 276703)
-- Name: genero genero_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.genero
    ADD CONSTRAINT genero_pkey PRIMARY KEY (id_parametrica);


--
-- TOC entry 2504 (class 2606 OID 276705)
-- Name: gestion gestion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.gestion
    ADD CONSTRAINT gestion_pkey PRIMARY KEY (id_gestion);


--
-- TOC entry 2506 (class 2606 OID 276707)
-- Name: infraccion infraccion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.infraccion
    ADD CONSTRAINT infraccion_pkey PRIMARY KEY (id_infraccion);


--
-- TOC entry 2508 (class 2606 OID 276709)
-- Name: infraestructura infraestructura_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.infraestructura
    ADD CONSTRAINT infraestructura_pkey PRIMARY KEY (id_infraestructura);


--
-- TOC entry 2510 (class 2606 OID 276711)
-- Name: institucion institucion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.institucion
    ADD CONSTRAINT institucion_pkey PRIMARY KEY (id_institucion);


--
-- TOC entry 2512 (class 2606 OID 276713)
-- Name: justificacion justificacion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.justificacion
    ADD CONSTRAINT justificacion_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 2514 (class 2606 OID 276715)
-- Name: kardex_asistencia kardex_asistencia_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.kardex_asistencia
    ADD CONSTRAINT kardex_asistencia_pkey PRIMARY KEY (id_kardex_asistencia);


--
-- TOC entry 2516 (class 2606 OID 276717)
-- Name: licencia licencia_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.licencia
    ADD CONSTRAINT licencia_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 2518 (class 2606 OID 276719)
-- Name: limite_permitido limite_permitido_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.limite_permitido
    ADD CONSTRAINT limite_permitido_pkey PRIMARY KEY (id_limite_permitido);


--
-- TOC entry 2520 (class 2606 OID 276721)
-- Name: memorandum memorandum_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT memorandum_pkey PRIMARY KEY (id_memorandu);


--
-- TOC entry 2522 (class 2606 OID 276723)
-- Name: oficina oficina_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.oficina
    ADD CONSTRAINT oficina_pkey PRIMARY KEY (id_oficina);


--
-- TOC entry 2524 (class 2606 OID 276725)
-- Name: parametricas parametricas_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.parametricas
    ADD CONSTRAINT parametricas_pkey PRIMARY KEY (id_parametrica);


--
-- TOC entry 2526 (class 2606 OID 276727)
-- Name: permiso permiso_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.permiso
    ADD CONSTRAINT permiso_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 2528 (class 2606 OID 276729)
-- Name: piso piso_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.piso
    ADD CONSTRAINT piso_pkey PRIMARY KEY (id_piso);


--
-- TOC entry 2530 (class 2606 OID 276731)
-- Name: planta planta_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.planta
    ADD CONSTRAINT planta_pkey PRIMARY KEY (id_condicion_laboral);


--
-- TOC entry 2532 (class 2606 OID 276733)
-- Name: recindir_condicion_laboral recindir_condicion_laboral_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.recindir_condicion_laboral
    ADD CONSTRAINT recindir_condicion_laboral_pkey PRIMARY KEY (id_recindir_condicion_laboral);


--
-- TOC entry 2534 (class 2606 OID 276735)
-- Name: requisito requisito_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.requisito
    ADD CONSTRAINT requisito_pkey PRIMARY KEY (id_parametrica);


--
-- TOC entry 2536 (class 2606 OID 276737)
-- Name: tipo_contrato tipo_contrato_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_contrato
    ADD CONSTRAINT tipo_contrato_pkey PRIMARY KEY (id_tipo_contrato);


--
-- TOC entry 2538 (class 2606 OID 276739)
-- Name: tipo_documento tipo_documento_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_documento
    ADD CONSTRAINT tipo_documento_pkey PRIMARY KEY (id_tipo_documento);


--
-- TOC entry 2540 (class 2606 OID 276741)
-- Name: tipo_horario tipo_horario_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_horario
    ADD CONSTRAINT tipo_horario_pkey PRIMARY KEY (id_tipo_horario);


--
-- TOC entry 2542 (class 2606 OID 276743)
-- Name: tipo_infraccion tipo_infraccion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_infraccion
    ADD CONSTRAINT tipo_infraccion_pkey PRIMARY KEY (id_tipo_infraccion);


--
-- TOC entry 2544 (class 2606 OID 276745)
-- Name: tipo_memorandum tipo_memorandum_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_memorandum
    ADD CONSTRAINT tipo_memorandum_pkey PRIMARY KEY (id_tipo_memorandum);


--
-- TOC entry 2546 (class 2606 OID 276747)
-- Name: tipo_sancion tipo_sancion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_sancion
    ADD CONSTRAINT tipo_sancion_pkey PRIMARY KEY (id_tipo_sancion);


--
-- TOC entry 2548 (class 2606 OID 276749)
-- Name: tipo_tolerancia tipo_tolerancia_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_tolerancia
    ADD CONSTRAINT tipo_tolerancia_pkey PRIMARY KEY (id_tipo_tolerancia);


--
-- TOC entry 2550 (class 2606 OID 276751)
-- Name: titulo titulo_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.titulo
    ADD CONSTRAINT titulo_pkey PRIMARY KEY (id_titulo);


--
-- TOC entry 2496 (class 2606 OID 276753)
-- Name: empleado uk_fing7v2pjf9e4u0x5aio8whdb; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT uk_fing7v2pjf9e4u0x5aio8whdb UNIQUE (codigo);


--
-- TOC entry 2552 (class 2606 OID 276755)
-- Name: vacacion vacacion_pkey; Type: CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.vacacion
    ADD CONSTRAINT vacacion_pkey PRIMARY KEY (id_justificacion);


--
-- TOC entry 2554 (class 2606 OID 276757)
-- Name: menu menu_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.menu
    ADD CONSTRAINT menu_pkey PRIMARY KEY (idmenu);


--
-- TOC entry 2556 (class 2606 OID 276759)
-- Name: permiso permiso_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.permiso
    ADD CONSTRAINT permiso_pkey PRIMARY KEY (idpermiso);


--
-- TOC entry 2560 (class 2606 OID 276761)
-- Name: rol rol_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.rol
    ADD CONSTRAINT rol_pkey PRIMARY KEY (idrol);


--
-- TOC entry 2564 (class 2606 OID 276763)
-- Name: sistema sistema_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT sistema_pkey PRIMARY KEY (idsistema);


--
-- TOC entry 2574 (class 2606 OID 276765)
-- Name: submenu submenu_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.submenu
    ADD CONSTRAINT submenu_pkey PRIMARY KEY (idsubmenu);


--
-- TOC entry 2558 (class 2606 OID 276767)
-- Name: permisorol uk2dovo3emrn4slwl6gl3pgs9it; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.permisorol
    ADD CONSTRAINT uk2dovo3emrn4slwl6gl3pgs9it UNIQUE (idpermiso, idrol);


--
-- TOC entry 2580 (class 2606 OID 276769)
-- Name: usuariopermiso uk5ij69b9ahx65dv6c2ctdgs15m; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuariopermiso
    ADD CONSTRAINT uk5ij69b9ahx65dv6c2ctdgs15m UNIQUE (idusuario, idpermiso);


--
-- TOC entry 2566 (class 2606 OID 276771)
-- Name: sistema uk_18nkm043oc1s20um3ohhy8sxi; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_18nkm043oc1s20um3ohhy8sxi UNIQUE (client_id);


--
-- TOC entry 2568 (class 2606 OID 276773)
-- Name: sistema uk_4ji81s4bu1dgply4a4ayme7dj; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_4ji81s4bu1dgply4a4ayme7dj UNIQUE (nombre);


--
-- TOC entry 2570 (class 2606 OID 276775)
-- Name: sistema uk_6iqqbwtu4ecd6kjd3xxf7elh4; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_6iqqbwtu4ecd6kjd3xxf7elh4 UNIQUE (sigla);


--
-- TOC entry 2576 (class 2606 OID 276777)
-- Name: usuario uk_i02kr8ui5pqddyd7pkm3v4jbt; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuario
    ADD CONSTRAINT uk_i02kr8ui5pqddyd7pkm3v4jbt UNIQUE (usuario);


--
-- TOC entry 2572 (class 2606 OID 276779)
-- Name: sistema uk_iafilp7tamkd2v1p8rjdqwjl1; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.sistema
    ADD CONSTRAINT uk_iafilp7tamkd2v1p8rjdqwjl1 UNIQUE (client_secret);


--
-- TOC entry 2562 (class 2606 OID 276781)
-- Name: rolsubmenu ukgwtxf752lrpoltropp6ixy2gp; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.rolsubmenu
    ADD CONSTRAINT ukgwtxf752lrpoltropp6ixy2gp UNIQUE (idrol, idsubmenu);


--
-- TOC entry 2578 (class 2606 OID 276783)
-- Name: usuario usuario_pkey; Type: CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuario
    ADD CONSTRAINT usuario_pkey PRIMARY KEY (idusuario);


--
-- TOC entry 2587 (class 2606 OID 276784)
-- Name: organigrama_detalle fk7564j7l591rsu71nh8d0ghn30; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fk7564j7l591rsu71nh8d0ghn30 FOREIGN KEY (idorganigrama) REFERENCES estructura_organizacional.organigrama(idorganigrama);


--
-- TOC entry 2593 (class 2606 OID 276789)
-- Name: unidad_organizacional fka12idapa7e1aebplucxa3tu8a; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.unidad_organizacional
    ADD CONSTRAINT fka12idapa7e1aebplucxa3tu8a FOREIGN KEY (idda) REFERENCES estructura_organizacional.direccion_administrativa(idda);


--
-- TOC entry 2584 (class 2606 OID 276794)
-- Name: escala_salarial fkavw0tpcndtaqk0h9cdeauw25v; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial
    ADD CONSTRAINT fkavw0tpcndtaqk0h9cdeauw25v FOREIGN KEY (id_gestion) REFERENCES nucleo.gestion(id_gestion);


--
-- TOC entry 2588 (class 2606 OID 276799)
-- Name: organigrama_detalle fkdrxjmiusvqesio49xe33gle5s; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkdrxjmiusvqesio49xe33gle5s FOREIGN KEY (idpuesto) REFERENCES estructura_organizacional.puestos(idpuesto);


--
-- TOC entry 2589 (class 2606 OID 276804)
-- Name: organigrama_detalle fkikkbqn3rjbn991bfenxcri3qg; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkikkbqn3rjbn991bfenxcri3qg FOREIGN KEY (idcargo) REFERENCES estructura_organizacional.cargos(idcargo);


--
-- TOC entry 2581 (class 2606 OID 276809)
-- Name: detalle_escala_salarial fkjia4x7c9j89qvipfqkc32hktq; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT fkjia4x7c9j89qvipfqkc32hktq FOREIGN KEY (id_escala_salarial) REFERENCES estructura_organizacional.escala_salarial(id_escala_salarial);


--
-- TOC entry 2592 (class 2606 OID 276814)
-- Name: organo_financiador fklea1qg3k9h2h9dgl6pxgnhdbo; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organo_financiador
    ADD CONSTRAINT fklea1qg3k9h2h9dgl6pxgnhdbo FOREIGN KEY (id_fuente_financiamiento) REFERENCES estructura_organizacional.fuente_financiamiento(id_fuente_financiamiento);


--
-- TOC entry 2585 (class 2606 OID 276819)
-- Name: escala_salarial fkliyor6sge5hr1i8xla8vo7ja6; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.escala_salarial
    ADD CONSTRAINT fkliyor6sge5hr1i8xla8vo7ja6 FOREIGN KEY (id_organo_financiador) REFERENCES estructura_organizacional.organo_financiador(id_organo_financiador);


--
-- TOC entry 2582 (class 2606 OID 276824)
-- Name: detalle_escala_salarial fklunlp6hxy8f6c1j1x9y9qk8b8; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.detalle_escala_salarial
    ADD CONSTRAINT fklunlp6hxy8f6c1j1x9y9qk8b8 FOREIGN KEY (idcategoria) REFERENCES estructura_organizacional.categorias(idcategoria);


--
-- TOC entry 2590 (class 2606 OID 276829)
-- Name: organigrama_detalle fkmpmb6qeayna8ag55i0xxnq400; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkmpmb6qeayna8ag55i0xxnq400 FOREIGN KEY (iduo) REFERENCES estructura_organizacional.unidad_organizacional(iduo);


--
-- TOC entry 2591 (class 2606 OID 276834)
-- Name: organigrama_detalle fkntutrk4asndiwmk1tinl93b80; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama_detalle
    ADD CONSTRAINT fkntutrk4asndiwmk1tinl93b80 FOREIGN KEY (id_detalle_escala_salarial) REFERENCES estructura_organizacional.detalle_escala_salarial(id_detalle_escala_salarial);


--
-- TOC entry 2586 (class 2606 OID 276839)
-- Name: organigrama fkp799h1m5eydrldmgv3mubq330; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.organigrama
    ADD CONSTRAINT fkp799h1m5eydrldmgv3mubq330 FOREIGN KEY (identidad) REFERENCES estructura_organizacional.entidad(identidad);


--
-- TOC entry 2583 (class 2606 OID 276844)
-- Name: direccion_administrativa fkqsgn8i4u3fbodok1ipqhsw7fq; Type: FK CONSTRAINT; Schema: estructura_organizacional; Owner: -
--

ALTER TABLE ONLY estructura_organizacional.direccion_administrativa
    ADD CONSTRAINT fkqsgn8i4u3fbodok1ipqhsw7fq FOREIGN KEY (identidad) REFERENCES estructura_organizacional.entidad(identidad);


--
-- TOC entry 2594 (class 2606 OID 276849)
-- Name: persona fki1djd3oysnrlgn00kho3gdlfj; Type: FK CONSTRAINT; Schema: nucleo; Owner: -
--

ALTER TABLE ONLY nucleo.persona
    ADD CONSTRAINT fki1djd3oysnrlgn00kho3gdlfj FOREIGN KEY (id_tipo_documento) REFERENCES rrhh.tipo_documento(id_tipo_documento);


--
-- TOC entry 2595 (class 2606 OID 276854)
-- Name: persona fkjvoavxc2w38q0hik5uk7km00i; Type: FK CONSTRAINT; Schema: nucleo; Owner: -
--

ALTER TABLE ONLY nucleo.persona
    ADD CONSTRAINT fkjvoavxc2w38q0hik5uk7km00i FOREIGN KEY (id_genero) REFERENCES rrhh.genero(id_parametrica);


--
-- TOC entry 2598 (class 2606 OID 276859)
-- Name: marcados fk1nucdrixnt5m7ad80trk18d4y; Type: FK CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.marcados
    ADD CONSTRAINT fk1nucdrixnt5m7ad80trk18d4y FOREIGN KEY (idmarcador) REFERENCES reloj.marcador_biometrico(idmarcador);


--
-- TOC entry 2600 (class 2606 OID 276864)
-- Name: registro_huella_biometrica fk4uejhwgi7959m5mayor77jpr5; Type: FK CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.registro_huella_biometrica
    ADD CONSTRAINT fk4uejhwgi7959m5mayor77jpr5 FOREIGN KEY (id_biometrica_empleado) REFERENCES reloj.biometrica_empleado(id_biometrica_empleado);


--
-- TOC entry 2596 (class 2606 OID 276869)
-- Name: biometrica_empleado fkg6m7v1xmnyn3ojtovxc2jac4f; Type: FK CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.biometrica_empleado
    ADD CONSTRAINT fkg6m7v1xmnyn3ojtovxc2jac4f FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 2599 (class 2606 OID 276874)
-- Name: registro_facial_biometrica fkinab61t1tdcprbxsssn33owev; Type: FK CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.registro_facial_biometrica
    ADD CONSTRAINT fkinab61t1tdcprbxsssn33owev FOREIGN KEY (id_biometrica_empleado) REFERENCES reloj.biometrica_empleado(id_biometrica_empleado);


--
-- TOC entry 2597 (class 2606 OID 276879)
-- Name: marcador_biometrico fkp07r3mgyhlpdwhodtiakpdwqg; Type: FK CONSTRAINT; Schema: reloj; Owner: -
--

ALTER TABLE ONLY reloj.marcador_biometrico
    ADD CONSTRAINT fkp07r3mgyhlpdwhodtiakpdwqg FOREIGN KEY (id_piso) REFERENCES rrhh.piso(id_piso);


--
-- TOC entry 2610 (class 2606 OID 276884)
-- Name: documento fk11f4exad44mn503lxsr0fafg2; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.documento
    ADD CONSTRAINT fk11f4exad44mn503lxsr0fafg2 FOREIGN KEY (id_parametrica) REFERENCES rrhh.requisito(id_parametrica);


--
-- TOC entry 2631 (class 2606 OID 276889)
-- Name: tipo_horario fk29rrebk89kk26jblc7v2w8s09; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_horario
    ADD CONSTRAINT fk29rrebk89kk26jblc7v2w8s09 FOREIGN KEY (id_tipo_horario) REFERENCES rrhh.tipo_horario(id_tipo_horario);


--
-- TOC entry 2601 (class 2606 OID 276894)
-- Name: cas fk2nw27jibvwswi1m83w54m0yyq; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.cas
    ADD CONSTRAINT fk2nw27jibvwswi1m83w54m0yyq FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 2605 (class 2606 OID 276899)
-- Name: contrato fk39kcipdsdxfggxtae0w0r8od7; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.contrato
    ADD CONSTRAINT fk39kcipdsdxfggxtae0w0r8od7 FOREIGN KEY (id_tipo_contrato) REFERENCES rrhh.tipo_contrato(id_tipo_contrato);


--
-- TOC entry 2634 (class 2606 OID 276904)
-- Name: titulo fk4lsru5pt03ty9wxt7fb8ak2gr; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.titulo
    ADD CONSTRAINT fk4lsru5pt03ty9wxt7fb8ak2gr FOREIGN KEY (id_centro_formacion) REFERENCES rrhh.centro_formacion(id_centro_formacion);


--
-- TOC entry 2629 (class 2606 OID 276909)
-- Name: recindir_condicion_laboral fk4mxhe3fclrjcu9te72owvcxf8; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.recindir_condicion_laboral
    ADD CONSTRAINT fk4mxhe3fclrjcu9te72owvcxf8 FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 2617 (class 2606 OID 276914)
-- Name: infraccion fk6ewedw0bpcodsgqla8rx0u042; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.infraccion
    ADD CONSTRAINT fk6ewedw0bpcodsgqla8rx0u042 FOREIGN KEY (id_tipo_infraccion) REFERENCES rrhh.tipo_infraccion(id_tipo_infraccion);


--
-- TOC entry 2625 (class 2606 OID 276919)
-- Name: oficina fk6nyt5001eko0g9w59s5oc1vdl; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.oficina
    ADD CONSTRAINT fk6nyt5001eko0g9w59s5oc1vdl FOREIGN KEY (id_piso) REFERENCES rrhh.piso(id_piso);


--
-- TOC entry 2616 (class 2606 OID 276924)
-- Name: genero fk89ppmbqu2yacex5807crnqnma; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.genero
    ADD CONSTRAINT fk89ppmbqu2yacex5807crnqnma FOREIGN KEY (id_parametrica) REFERENCES rrhh.parametricas(id_parametrica);


--
-- TOC entry 2636 (class 2606 OID 276929)
-- Name: vacacion fk9ltod4txvpy640fmuld27li6p; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.vacacion
    ADD CONSTRAINT fk9ltod4txvpy640fmuld27li6p FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 2615 (class 2606 OID 276934)
-- Name: file_personal fk9v5up7xtfqm39khkgpcajtsyr; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.file_personal
    ADD CONSTRAINT fk9v5up7xtfqm39khkgpcajtsyr FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 2603 (class 2606 OID 276939)
-- Name: condicion_laboral fkaekxrq6yus57ef44pvuf5r0v1; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.condicion_laboral
    ADD CONSTRAINT fkaekxrq6yus57ef44pvuf5r0v1 FOREIGN KEY (idorganigramadetalle) REFERENCES estructura_organizacional.organigrama_detalle(idorganigramadetalle);


--
-- TOC entry 2620 (class 2606 OID 276944)
-- Name: kardex_asistencia fkawgi4bhoj7v4mdalnasnct8xs; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.kardex_asistencia
    ADD CONSTRAINT fkawgi4bhoj7v4mdalnasnct8xs FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 2619 (class 2606 OID 276949)
-- Name: justificacion fkelju5on1u9jx2mctkhjmy2col; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.justificacion
    ADD CONSTRAINT fkelju5on1u9jx2mctkhjmy2col FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 2622 (class 2606 OID 276954)
-- Name: memorandum fkeukcl7yoih6njh3b63qo5dnub; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT fkeukcl7yoih6njh3b63qo5dnub FOREIGN KEY (id_tipo_memorandum) REFERENCES rrhh.tipo_memorandum(id_tipo_memorandum);


--
-- TOC entry 2618 (class 2606 OID 276959)
-- Name: infraccion fkew3lvhrl7hjcicpl0wtqrgr68; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.infraccion
    ADD CONSTRAINT fkew3lvhrl7hjcicpl0wtqrgr68 FOREIGN KEY (id_kardex_asistencia) REFERENCES rrhh.kardex_asistencia(id_kardex_asistencia);


--
-- TOC entry 2606 (class 2606 OID 276964)
-- Name: contrato fkfk9glk51vwijqr25bx45u8evq; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.contrato
    ADD CONSTRAINT fkfk9glk51vwijqr25bx45u8evq FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 2630 (class 2606 OID 276969)
-- Name: requisito fkg5po26fwfct2ys09u2lyox8f2; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.requisito
    ADD CONSTRAINT fkg5po26fwfct2ys09u2lyox8f2 FOREIGN KEY (id_parametrica) REFERENCES rrhh.parametricas(id_parametrica);


--
-- TOC entry 2635 (class 2606 OID 276974)
-- Name: titulo fkgwty2im8ttoe6i8wblgn9jvv4; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.titulo
    ADD CONSTRAINT fkgwty2im8ttoe6i8wblgn9jvv4 FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 2604 (class 2606 OID 276979)
-- Name: condicion_laboral fkhco63675m6j90kswmp4ip7n5f; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.condicion_laboral
    ADD CONSTRAINT fkhco63675m6j90kswmp4ip7n5f FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 2626 (class 2606 OID 276984)
-- Name: permiso fkhn8yesb4ry1u86kmihnnr91oj; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.permiso
    ADD CONSTRAINT fkhn8yesb4ry1u86kmihnnr91oj FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 2623 (class 2606 OID 276989)
-- Name: memorandum fkhyc4yro7ari0963ec82tsfvk5; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT fkhyc4yro7ari0963ec82tsfvk5 FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 2614 (class 2606 OID 276994)
-- Name: feriado fkiquflnrfx1xduq99ao75khfhp; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.feriado
    ADD CONSTRAINT fkiquflnrfx1xduq99ao75khfhp FOREIGN KEY (id_gestion) REFERENCES rrhh.gestion(id_gestion);


--
-- TOC entry 2627 (class 2606 OID 276999)
-- Name: piso fkj7ourfgwdhmrxd77gxat35veh; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.piso
    ADD CONSTRAINT fkj7ourfgwdhmrxd77gxat35veh FOREIGN KEY (id_infraestructura) REFERENCES rrhh.infraestructura(id_infraestructura);


--
-- TOC entry 2607 (class 2606 OID 277004)
-- Name: curso fkjumen624lcvrkj47dm3fh1jmb; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.curso
    ADD CONSTRAINT fkjumen624lcvrkj47dm3fh1jmb FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 2608 (class 2606 OID 277009)
-- Name: curso fkkmgr997xronjcvm5yjw6vrbm1; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.curso
    ADD CONSTRAINT fkkmgr997xronjcvm5yjw6vrbm1 FOREIGN KEY (id_institucion) REFERENCES rrhh.institucion(id_institucion);


--
-- TOC entry 2612 (class 2606 OID 277014)
-- Name: empleado fkkocvb9aln86rhuu6le2eo2ie1; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT fkkocvb9aln86rhuu6le2eo2ie1 FOREIGN KEY (idpersona) REFERENCES nucleo.persona(idpersona);


--
-- TOC entry 2611 (class 2606 OID 277019)
-- Name: documento fkldmosd18xucdvckn88bcu69gg; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.documento
    ADD CONSTRAINT fkldmosd18xucdvckn88bcu69gg FOREIGN KEY (id_file_personal) REFERENCES rrhh.file_personal(id_file_personal);


--
-- TOC entry 2621 (class 2606 OID 277024)
-- Name: licencia fkmc9p0rh26ko5rnaajlnf0n9th; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.licencia
    ADD CONSTRAINT fkmc9p0rh26ko5rnaajlnf0n9th FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 2624 (class 2606 OID 277029)
-- Name: memorandum fkn7yhganavgtjdoqidsdkeo3v5; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.memorandum
    ADD CONSTRAINT fkn7yhganavgtjdoqidsdkeo3v5 FOREIGN KEY (idpersona) REFERENCES rrhh.empleado(idpersona);


--
-- TOC entry 2632 (class 2606 OID 277034)
-- Name: tipo_horario fko36bvw8yakd7c0vc3976qjgjj; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_horario
    ADD CONSTRAINT fko36bvw8yakd7c0vc3976qjgjj FOREIGN KEY (id_tipo_tolerancia) REFERENCES rrhh.tipo_tolerancia(id_tipo_tolerancia);


--
-- TOC entry 2609 (class 2606 OID 277039)
-- Name: detalle_hora fkp4ydgjp95fx1nrfird3c20237; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.detalle_hora
    ADD CONSTRAINT fkp4ydgjp95fx1nrfird3c20237 FOREIGN KEY (id_tipo_horario) REFERENCES rrhh.tipo_horario(id_tipo_horario);


--
-- TOC entry 2633 (class 2606 OID 277044)
-- Name: tipo_infraccion fkr0njmlevi78skj13yg86eesub; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.tipo_infraccion
    ADD CONSTRAINT fkr0njmlevi78skj13yg86eesub FOREIGN KEY (id_tipo_sancion) REFERENCES rrhh.tipo_sancion(id_tipo_sancion);


--
-- TOC entry 2602 (class 2606 OID 277049)
-- Name: comision_estudio fkrl8xxrqgjb1ns568gtsgpenwc; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.comision_estudio
    ADD CONSTRAINT fkrl8xxrqgjb1ns568gtsgpenwc FOREIGN KEY (id_justificacion) REFERENCES rrhh.justificacion(id_justificacion);


--
-- TOC entry 2613 (class 2606 OID 277054)
-- Name: empleado fkrvuxtjdnfqf0t5fkcmw8rv5hs; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.empleado
    ADD CONSTRAINT fkrvuxtjdnfqf0t5fkcmw8rv5hs FOREIGN KEY (id_oficina) REFERENCES rrhh.oficina(id_oficina);


--
-- TOC entry 2628 (class 2606 OID 277059)
-- Name: planta fkthxyq9hh9m343nxs9nk93295t; Type: FK CONSTRAINT; Schema: rrhh; Owner: -
--

ALTER TABLE ONLY rrhh.planta
    ADD CONSTRAINT fkthxyq9hh9m343nxs9nk93295t FOREIGN KEY (id_condicion_laboral) REFERENCES rrhh.condicion_laboral(id_condicion_laboral);


--
-- TOC entry 2637 (class 2606 OID 277064)
-- Name: menu fk28uvjdwu92etkc704w00l9db8; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.menu
    ADD CONSTRAINT fk28uvjdwu92etkc704w00l9db8 FOREIGN KEY (idsistema) REFERENCES seguridad.sistema(idsistema);


--
-- TOC entry 2645 (class 2606 OID 277069)
-- Name: usuariopermiso fk9r1k4rjus374f6rxxusac103j; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuariopermiso
    ADD CONSTRAINT fk9r1k4rjus374f6rxxusac103j FOREIGN KEY (idusuario) REFERENCES seguridad.usuario(idusuario);


--
-- TOC entry 2641 (class 2606 OID 277074)
-- Name: rolsubmenu fkbtli8ba9y77q8hlg7dvwe546f; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.rolsubmenu
    ADD CONSTRAINT fkbtli8ba9y77q8hlg7dvwe546f FOREIGN KEY (idsubmenu) REFERENCES seguridad.submenu(idsubmenu);


--
-- TOC entry 2646 (class 2606 OID 277079)
-- Name: usuariopermiso fkdax1rnqjqra0xhp2jf8j28bhm; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuariopermiso
    ADD CONSTRAINT fkdax1rnqjqra0xhp2jf8j28bhm FOREIGN KEY (idpermiso) REFERENCES seguridad.permiso(idpermiso);


--
-- TOC entry 2638 (class 2606 OID 277084)
-- Name: permisorol fkfpq30mvv5ci2lw9pbqdw4hvba; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.permisorol
    ADD CONSTRAINT fkfpq30mvv5ci2lw9pbqdw4hvba FOREIGN KEY (idpermiso) REFERENCES seguridad.permiso(idpermiso);


--
-- TOC entry 2643 (class 2606 OID 277089)
-- Name: submenu fkhkyr4plw33naxmpmvewj377al; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.submenu
    ADD CONSTRAINT fkhkyr4plw33naxmpmvewj377al FOREIGN KEY (idmenu) REFERENCES seguridad.menu(idmenu);


--
-- TOC entry 2642 (class 2606 OID 277094)
-- Name: rolsubmenu fkk1btf5erifch5f2gr6u46tu1u; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.rolsubmenu
    ADD CONSTRAINT fkk1btf5erifch5f2gr6u46tu1u FOREIGN KEY (idrol) REFERENCES seguridad.rol(idrol);


--
-- TOC entry 2644 (class 2606 OID 277099)
-- Name: usuario fkljksow7wxxf7ci137cx7so8pj; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.usuario
    ADD CONSTRAINT fkljksow7wxxf7ci137cx7so8pj FOREIGN KEY (idpersona) REFERENCES nucleo.persona(idpersona);


--
-- TOC entry 2639 (class 2606 OID 277104)
-- Name: permisorol fkqrp3irfdmpa20b6mufh6mn4dd; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.permisorol
    ADD CONSTRAINT fkqrp3irfdmpa20b6mufh6mn4dd FOREIGN KEY (idrol) REFERENCES seguridad.rol(idrol);


--
-- TOC entry 2640 (class 2606 OID 277109)
-- Name: rol fktp2x7491loft4ujk1uodjg7l9; Type: FK CONSTRAINT; Schema: seguridad; Owner: -
--

ALTER TABLE ONLY seguridad.rol
    ADD CONSTRAINT fktp2x7491loft4ujk1uodjg7l9 FOREIGN KEY (idsistema) REFERENCES seguridad.sistema(idsistema);


-- Completed on 2022-01-28 09:32:35

--
-- PostgreSQL database dump complete
--

