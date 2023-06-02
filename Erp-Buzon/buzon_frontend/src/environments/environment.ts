// The file contents for the current environment will overwrite these during build.
// The build system defaults to the dev environment which uses `environment.ts`, but if you do
// `ng build --env=prod` then `environment.prod.ts` will be used instead.
// The list of which env maps to which file can be found in `.angular-cli.json`.

let serverHost = 'http://localhost';
export const environment = {
  production: false,
  host_login: `${serverHost}:4200`,
  host_rrhh: `${serverHost}:8784/app-rrhh`,
  host_registrarSistema: `${serverHost}:8781/app-registrarSistema`,
  host_pbja: `${serverHost}:8789/app-suppv`,
  //host_bancarizacion: `${serverHost}:8785/app-bancarizacion`,
  host_gerencial: `${serverHost}:8786/app-pbjaGerencial`,
  host: `${serverHost}:8788/app-buzon`,
  host_wara: `http://wara_dev.bja.gob.bo/menuPrincipal`,
  recurso: '../../../../assets/',
  entorno: 'dev'
};
