export class ParametrosReporteFilePersonal {
  tipo: string;
  idFilePersonal: number;
  usuario: string;
  imguser: string;

  constructor(_tipo: string, _idFilePersonal: number, _usuario: string, _imguser: string) {
    this.tipo = _tipo;
    this.idFilePersonal = _idFilePersonal;
    this.usuario = _usuario;
    this.imguser = _imguser;
  }
}
