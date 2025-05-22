// The file contents for the current environment will overwrite these during build.
// The build system defaults to the dev environment which uses `environment.ts`, but if you do
// `ng build --env=prod` then `environment.prod.ts` will be used instead.
// The list of which env maps to which file can be found in `.angular-cli.json`.
let serverHost = 'http://localhost'
export const environment = {
  production: false,
  host: `${serverHost}:8780/app-seguridad`,
  hostGerencial: `${serverHost}:8786/app-pbjaGerencial`,
  recurso: '../../../../assets/',
  entorno: 'dev',
  recaptchaSiteKey: '6LfKNi0cAAAAACeYwFRY9_d_qjGhpiwYUo5gNW5-',
  
};