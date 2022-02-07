--1
insert into rrhh.tipo_documento (tipo_documento) values ('CEDULA DE IDENTIDAD');

--1
insert into rrhh.parametricas (abreviatura,descripcion,estado) values ('F', 'FEMENINO', true);
insert into rrhh.genero (id_parametrica) values (1);

--2
insert into rrhh.parametricas (abreviatura,descripcion,estado) values ('M', 'MASCULINO', true);
insert into rrhh.genero (id_parametrica) values (2);

--1
insert into nucleo.persona (complemento,correo_electronico,genero,nombres,nro_documento,primer_apellido,segundo_apellido,id_tipo_documento,id_genero) values
('OR','dcondori@presidencia.gob.bo',1,'DEYBES RICHARD',8643549,'CONDORI','CONDORI',1,1);
insert into rrhh.empleado (celular, codigo, direccion, "extension", fecha_nacimiento, telefono, tipo_sangre, idpersona) values
(72359982,8643549,'AVENIDA DIAZ VILLAMIL','Pt','1990-11-08',52347,'ORH+',1);

insert into rrhh.file_personal (fecha_creacion,idpersona) values ('2020-10-28', 1);

--1 (Registrar Sistema)
INSERT INTO seguridad.sistema (access_token_validity_seconds,activo,authorities,authorized_grant_types,auto_approve,client_id,client_secret,creado_por,descripcion,fecharegistro,icono,ip_creacion,nombre,refresh_token_validity_seconds,registered_redirect_uri,resource_ids,"scope",scoped,secret_required,sigla) 
values ( 3600, true, NULL, 'password,refresh_token', true, 'ssoadmin', 'insanedevil', 'alima', 'modulo que administra la configuracion sso', '2020-09-21', 'fa-check-circle', '192.168.12.12', 'MODULO DE ADMINISTRACION SSO ', 3600, 'localhost:4300', 'oauth2-resource', 'read,write', false, true, 'registrarSistema');
--2 (Reloj)
INSERT INTO seguridad.sistema (access_token_validity_seconds,activo,authorities,authorized_grant_types,auto_approve,client_id,client_secret,creado_por,descripcion,fecharegistro,icono,ip_creacion,nombre,refresh_token_validity_seconds,registered_redirect_uri,resource_ids,"scope",scoped,secret_required,sigla) 
values ( 3600, true, ' ', 'password,refresh_token', true, '630e5cc5-fd07-4151-8dfe-c3406b9d8b45appReloj', 'acb7ad71-5a1e-47a5-b940-c144713b0082', 'admin', 'Administración de los Marcadores Biométricos', '2020-09-28', 'fas fa-cog', '0:0:0:0:0:0:0:1', 'Modulo Marcadores Biométricos', 3600, 'localhost:4700', 'oauth2-resource', 'read,write', false, true, 'appReloj');
--3 (RRHH)
INSERT INTO seguridad.sistema (access_token_validity_seconds,activo,authorities,authorized_grant_types,auto_approve,client_id,client_secret,creado_por,descripcion,fecharegistro,icono,ip_creacion,nombre,refresh_token_validity_seconds,registered_redirect_uri,resource_ids,"scope",scoped,secret_required,sigla) 
values ( 3600, true, ' ', 'password,refresh_token', true, '850c0ad5-4936-4701-a315-aec7eb9cd5a6appRRHH', 'f6e872ec-befa-40e7-8cca-b4d16260e7a4', 'admin', 'Administracion y Control de Recursos Humanos', '2020-10-21', 'fas fa-newspaper', '192.168.12.10', 'Modulo Recursos Humanos', 3600, 'localhost:4800', 'oauth2-resource', 'read,write', false, true, 'appRRHH');
--4 (Estructura Organizacional)
INSERT INTO seguridad.sistema (access_token_validity_seconds,activo,authorities,authorized_grant_types,auto_approve,client_id,client_secret,creado_por,descripcion,fecharegistro,icono,ip_creacion,nombre,refresh_token_validity_seconds,registered_redirect_uri,resource_ids,"scope",scoped,secret_required,sigla) 
values ( 3600, true, ' ', 'password,refresh_token', true, 'dc139ac1-d10f-468f-a954-e93fe6a3957dappeo', 'b4ecf674-1779-46b6-b7cc-4452cdd58b04', 'admin', 'Administra la Estructura Organica del Ministerio de la presidencia', '2020-09-28', 'fas fa-cog', '0:0:0:0:0:0:0:1', 'Modulo Estructura Organizacional', 3600, 'localhost:4500', 'oauth2-resource', 'read,write', false, true, 'appeo');



--1
insert into seguridad.usuario (activo,clave,fecharegistro,usuario,idpersona) values (true,'$2a$08$sixuq8siFEk0CBpzpwzGNOFtdN4gxq3rFPB8ssGcY7oLe7djtnzjC','2020-10-27','deybes.condori1',1);


--1 (Permiso)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Creación de Sistemas, Roles y Permisos',true,'2020-10-28','fas fa-cog','PERMISO',1);
--2 (Menu)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Administración de Menus y Sub-Menus',true,'2020-10-28','fas fa-cogs','MENU',1);
--3 (Persona)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Registro de Usuarios',true,'2020-10-28','fas fa-user','PERSONA',1);
--4 (Marcadores)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Administración de Marcadores Biometricos',true,'2020-10-28','fas fa-hdd','MARCADORES',2);
--5 (Lecturas Registradas)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Lista de todos los marcados del biometrico',true,'2020-10-28','fas fa-address-card','LECTURAS REGISTRADAS',2);
--6 (Estructura Organizacional)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Se define la Estructura Organizacional',true,'2020-10-28','fas fa-dot-circle','ESTRUCTURA ORGANIZACIONAL',4);
--7 (Gestion Personal)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Gestión de Personal en Recursos Humanos',true,'2020-10-28','fas fa-users','GESTION PERSONAL',3);
--8 (Kardex Asistencia)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Administracion de licencias, vacaciones, permisos y asistencia del personal',true,'2020-10-28','fas fa-university','KARDEX ASISTENCIA',3);
--9 (Funcionario)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Informacion y solicitudes necesarias',true,'2020-10-28','fas fa-neuter','FUNCIONARIO',3);
--10 (Administracion)
insert into seguridad.menu (caret,descripcion,estado,fecharegistro,icon,title,idsistema) values (true,'Administración de diferentes opciones en el Sistema',true,'2020-10-28','fas fa-unlock','ADMINISTRACION',3);

---Permisos
--1
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Roles','rol',1);
--2
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Permisos','permiso',1);
--3
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Sistemas','sistema',1);

---Menu 
--4
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Menu','menu',2);
--5
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Sub-Menu','submenu',2);

---Persona 
--6
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Personas','persona',3);

---Marcadores 
--7
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Marcadores','marcadores',4);

---Lecturas Registradas
--8
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Marcados','marcados',5);

---Estructura Organizacional
--9
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Cargo','cargo',6);
--10
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Entidad','entidad',6);
--11
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Puesto','puesto',6);
--12
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Organigrama','organigrama',6);
--13
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Categorias','categoria',6);
--14
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Unidad Organizacional','unidad_organizacional',6);
--15
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Clase','clase',6);
--16
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Nivel Organizacional','nivelorganizacional',6);
--17
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Dirección Administrativas','direcciones_administrativas',6);

---Gestion Personal
--18
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Funcionarios','empleado',7);
--19
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Reporte Funcionario','reportefuncionario',7);
--20
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'File Personal','filepersonal',7);
--Kardex Asistencia
--21
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Vacaciones Funcionario','vacaciones_funcionarios',8);
--22
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Permisos Funcionarios','permisos_funcionarios',8);
--23
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Comision Estudio','Comisiones_estudios',8);
--24
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Horarios Asistencia','horarios_asistencia',8);
--25
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Asistencia General','kardexpersonal',8);
--Funcionario
--26
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Kardex Licencias','kardex_licencia',9);
--27
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Kardex Permisos','kpermisos',9);
--28
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Kardex Vacación','vacacion',9);
--29
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Ver Asistencia','kardesfuncionario',9);
--30
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Solicitud Comisión Estudio','comisionestudio',9);
--Adiministracion
--31
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Infraestructura','infraestructura',10);
--32
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Pisos','piso',10);
--33
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Tipo Documento','tipodocumento',10);
--34
insert into seguridad.submenu (fecharegistro,icono,title,url,idmenu) values ('2020-10-28',null,'Genero','genero',10);

--1
insert into seguridad.rol (descripcion,estado,fecharegistro,rol,idsistema) values ('Administrador del sistema',true,'2020-10-28','ROL_REGISTRARSISTEMA_ADMIN',1);
--2
insert into seguridad.rol (descripcion,estado,fecharegistro,rol,idsistema) values ('Administrador del sistema',true,'2020-10-28','ROL_APPRELOJ_ADMIN',2);
--3
insert into seguridad.rol (descripcion,estado,fecharegistro,rol,idsistema) values ('Administrador del sistema',true,'2020-10-28','ROL_APPRRHH_ADMIN',3);
--4
insert into seguridad.rol (descripcion,estado,fecharegistro,rol,idsistema) values ('Administrador del sistema',true,'2020-10-28','ROL_APPEO_ADMIN',4);

--Registrar Sistema
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (1,1);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (1,2);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (1,3);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (1,4);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (1,5);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (1,6);

--Marcador Biometrico
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (2,7);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (2,8);

--Estructura Organizacional
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,9);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,10);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,11);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,12);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,13);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,14);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,15);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,16);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (4,17);

--Recursos Humanos
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,18);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,19);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,20);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,21);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,22);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,23);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,24);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,25);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,26);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,27);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,28);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,29);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,30);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,31);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,32);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,33);
insert into seguridad.rolsubmenu (idrol, idsubmenu) values (3,34);

--1
insert into seguridad.permiso (descripcion,nombre,observacion) values ('Administrador de Sistemas','ADMIN','s/o');

insert into seguridad.permisorol (idpermiso,idrol) values (1,1);
insert into seguridad.permisorol (idpermiso,idrol) values (1,2);
insert into seguridad.permisorol (idpermiso,idrol) values (1,3);
insert into seguridad.permisorol (idpermiso,idrol) values (1,4);

insert into seguridad.usuariopermiso (idusuario,idpermiso) values (1,1);



























