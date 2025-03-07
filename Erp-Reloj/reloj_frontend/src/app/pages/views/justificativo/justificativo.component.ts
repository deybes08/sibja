import { Component, OnInit } from '@angular/core';
import { PersonnelEmployee } from '../../../entities/PersonnelEmployee';
import { PersonnelEmployeeService } from '../personnel-employee/personnel-employee.service';
import { HoraIngresoService } from '../hora-ingreso/hora-ingreso.service';
import { HoraIngreso } from '../../../entities/HoraIngreso';
import { Justificativo } from '../../../entities/Justificativo';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoBoletasService } from '../tipo-boletas/tipo-boletas.service';
import { TipoBoleta } from '../../../entities/TipoBoleta';
import { JustificativoService } from './justificativo.service';
import swal from 'sweetalert2';
import { Compensacion } from '../../../entities/Compensacion';
import { CompensacionService } from '../compensacion/compensacion.service';

@Component({
  selector: 'app-justificativo',
  templateUrl: './justificativo.component.html',
  styleUrls: ['./justificativo.component.css']
})
export class JustificativoComponent implements OnInit {

  tituloPanel: string = 'Registro de justificativos';
  idBiometrico: number;
  titulo: String = 'JUSTIFICATIVO';
  nuevo: Boolean;
  verFecha: Boolean = true;
  verHora: Boolean = true;
  estadoBoton: boolean = true;
  verHistorial: Boolean = true;
  verDetalle: Boolean = false;

  personas: PersonnelEmployee[];
  tipoHorarios: HoraIngreso[];
  justificativo: Justificativo;
  justificativoSolicitados: Justificativo[];
  tipoBoletas: TipoBoleta [];
  tipoBoleta: TipoBoleta;
  compensacion: Compensacion = new Compensacion();
  detalles: Compensacion[];

  modalOptions: NgbModalOptions;

  constructor(
    private personnelEmployeeService: PersonnelEmployeeService,
    private horaIngresoService: HoraIngresoService,
    private ngModal:NgbModal,
    private tipoBoletasService: TipoBoletasService,
    private justificativoService: JustificativoService,
    private compensacionService: CompensacionService
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl',
      windowClass: 'custom-modal-size'
    };
  }

  ngOnInit() {
    this.getAllTipoHorariosActivos();
  }

  getAllPersonnelByBiometricos() {
    this.personnelEmployeeService.getAllPersonnelEmployeeByBiometrico(this.idBiometrico)
    .subscribe((response) => {
      this.personas = response;
    });
  }

  getAllTipoHorariosActivos() {
    this.horaIngresoService.getAllHoraIngreso()
    .subscribe((response) => {
      this.tipoHorarios = response;
    });
  }

  mJustificativo(persona, mJust){
    this.justificativo = new Justificativo();
    this.ngModal.open(mJust, this.modalOptions);
    this.getAllTipoBoletasActivos();
    this.justificativo.personnelEmployee = persona;

    if(this.idBiometrico == 1) {
      this.getJustificativosByPersonnel();
    }

    if(this.idBiometrico == 2) {
      this.getJustificativosByPersonnelSP();
    }

    if(this.idBiometrico == 3) {
      this.getJustificativosByPersonnelScP();
    }

    if(this.idBiometrico == 4) {
      this.getJustificativosByPersonnelCB();
    }

    if(this.idBiometrico == 5) {
      this.getJustificativosByPersonnelTO();
    }
    
  }

  getAllTipoBoletasActivos() {
    this.tipoBoletas = null;
    this.tipoBoletasService.getAllTipoBoletaActivos()
    .subscribe((response) => {
      this.tipoBoletas = response;
    });
  }

  getJustificativosByPersonnel() {
    this.justificativoService.getAllJustificativosSolicitados(this.justificativo.personnelEmployee.id)
    .subscribe((response) => {
      this.justificativoSolicitados = response;
    });
  }

  getJustificativosByPersonnelSP() {
    this.justificativoService.getAllJustificativosSolicitadosSP(this.justificativo.personnelEmployee.id)
    .subscribe((response) => {
      this.justificativoSolicitados = response;
    });
  }

  getJustificativosByPersonnelScP() {
    this.justificativoService.getAllJustificativosSolicitadosScP(this.justificativo.personnelEmployee.id)
    .subscribe((response) => {
      this.justificativoSolicitados = response;
    });
  }

  getJustificativosByPersonnelCB() {
    this.justificativoService.getAllJustificativosSolicitadosCB(this.justificativo.personnelEmployee.id)
    .subscribe((response) => {
      this.justificativoSolicitados = response;
    });
  }

  getJustificativosByPersonnelTO() {
    this.justificativoService.getAllJustificativosSolicitadosTO(this.justificativo.personnelEmployee.id)
    .subscribe((response) => {
      this.justificativoSolicitados = response;
    });
  }

  getDetalleCompensacion() {
    this.compensacionService.getDetalleById(this.justificativo.idJustificativo)
    .subscribe((response) => {
      this.detalles = response;
    });
  }

  getDetalleCompensacionSP() {
    this.compensacionService.getDetalleByIdSP(this.justificativo.idJustificativo)
    .subscribe((response) => {
      this.detalles = response;
    });
  }

  getDetalleCompensacionScP() {
    this.compensacionService.getDetalleByIdScP(this.justificativo.idJustificativo)
    .subscribe((response) => {
      this.detalles = response;
    });
  }

  getDetalleCompensacionCB() {
    this.compensacionService.getDetalleByIdCB(this.justificativo.idJustificativo)
    .subscribe((response) => {
      this.detalles = response;
    });
  }

  getDetalleCompensacionTO() {
    this.compensacionService.getDetalleByIdTO(this.justificativo.idJustificativo)
    .subscribe((response) => {
      this.detalles = response;
    });
  }

  verificar() {
    if(this.justificativo.tipoBoleta.dia) {
      this.verFecha = false;
      this.verHora = true;
    } else {
      this.verFecha = true;
      this.verHora = false;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      if(this.idBiometrico == 1) {
        this.justificativoService.createJustificativo(this.justificativo)
        .subscribe((response) => {
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.justificativo.tipoBoleta.descripcion}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
              this.getJustificativosByPersonnel();
            }
          });
        });
      }

      if(this.idBiometrico == 2) {
        this.justificativoService.createJustificativoSP(this.justificativo)
        .subscribe((response) => {
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.justificativo.tipoBoleta.descripcion}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
              this.getJustificativosByPersonnelSP();
            }
          });
        });
      }

      if(this.idBiometrico == 3) {
        this.justificativoService.createJustificativoScP(this.justificativo)
        .subscribe((response) => {
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.justificativo.tipoBoleta.descripcion}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
              this.getJustificativosByPersonnelScP();
            }
          });
        });
      }

      if(this.idBiometrico == 4) {
        this.justificativoService.createJustificativoCB(this.justificativo)
        .subscribe((response) => {
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.justificativo.tipoBoleta.descripcion}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
              this.getJustificativosByPersonnelCB();
            }
          });
        });
      }

      if(this.idBiometrico == 5) {
        this.justificativoService.createJustificativoTO(this.justificativo)
        .subscribe((response) => {
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.justificativo.tipoBoleta.descripcion}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
              this.getJustificativosByPersonnelTO();
            }
          });
        });
      }
    }
  }

  registroReposicion(justificativo) {
    this.verHistorial = false;
    this.verDetalle = true;
    this.justificativo = justificativo;
    if(this.idBiometrico == 1) {
      this.getDetalleCompensacion();
    }

    if(this.idBiometrico == 2) {
      this.getDetalleCompensacionSP();
    }

    if(this.idBiometrico == 3) {
      this.getDetalleCompensacionScP();
    }

    if(this.idBiometrico == 4) {
      this.getDetalleCompensacionCB();
    }

    if(this.idBiometrico == 5) {
      this.getDetalleCompensacionTO();
    }
  }

  createCompensacion(): void {
    this.compensacion.justificativo = this.justificativo;

    if(this.idBiometrico == 1) {
      this.compensacionService.createCompensacion(this.compensacion)
      .subscribe((response) => {
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>REGISTRO</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            //Cargar compensaciones registrados
            this.getDetalleCompensacion();
          }
        });
      });
    }

    if(this.idBiometrico == 2) {
      this.compensacionService.createCompensacionSP(this.compensacion)
      .subscribe((response) => {
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>REGISTRO</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            //Cargar compensaciones registrados
            this.getDetalleCompensacionSP();
          }
        });
      });
    }

    if(this.idBiometrico == 3) {
      this.compensacionService.createCompensacionScP(this.compensacion)
      .subscribe((response) => {
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>REGISTRO</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            //Cargar compensaciones registrados
            this.getDetalleCompensacionScP();
          }
        });
      });
    }

    if(this.idBiometrico == 4) {
      this.compensacionService.createCompensacionCB(this.compensacion)
      .subscribe((response) => {
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>REGISTRO</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            //Cargar compensaciones registrados
            this.getDetalleCompensacionCB();
          }
        });
      });
    }

    if(this.idBiometrico == 5) {
      this.compensacionService.createCompensacionTO(this.compensacion)
      .subscribe((response) => {
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>REGISTRO</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            //Cargar compensaciones registrados
            this.getDetalleCompensacionTO();
          }
        });
      });
    }
    
  }

  volver() {
    this.verHistorial = true;
    this.verDetalle = false;
  }

  aprobar() {
    swal.fire({
      title: 'Estás seguro?',
      text: `Se aprobara el justificativo.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Finalizar!'
    })
      .then((result) => {
        if (result.value) {
          if(this.idBiometrico == 1) {
            this.justificativoService.aprobarJustificativo(this.justificativo)
            .subscribe((response) => {
              swal.fire('Se aprobo la justificación!', `${response.mensaje}`, 'success');
              this.justificativo.estado = 'APROBADO';
              this.getJustificativosByPersonnel();
            });
          }

          if(this.idBiometrico == 2) {
            this.justificativoService.aprobarJustificativoSP(this.justificativo)
            .subscribe((response) => {
              swal.fire('Se aprobo la justificación!', `${response.mensaje}`, 'success');
              this.justificativo.estado = 'APROBADO';
              this.getJustificativosByPersonnelSP();
            });
          }

          if(this.idBiometrico == 3) {
            this.justificativoService.aprobarJustificativoScP(this.justificativo)
            .subscribe((response) => {
              swal.fire('Se aprobo la justificación!', `${response.mensaje}`, 'success');
              this.justificativo.estado = 'APROBADO';
              this.getJustificativosByPersonnelScP();
            });
          }

          if(this.idBiometrico == 4) {
            this.justificativoService.aprobarJustificativoCB(this.justificativo)
            .subscribe((response) => {
              swal.fire('Se aprobo la justificación!', `${response.mensaje}`, 'success');
              this.justificativo.estado = 'APROBADO';
              this.getJustificativosByPersonnelCB();
            });
          }

          if(this.idBiometrico == 5) {
            this.justificativoService.aprobarJustificativoTO(this.justificativo)
            .subscribe((response) => {
              swal.fire('Se aprobo la justificación!', `${response.mensaje}`, 'success');
              this.justificativo.estado = 'APROBADO';
              this.getJustificativosByPersonnelTO();
            });
          }
        }
      });
  }

  close(): void {
    this.ngModal.dismissAll();
    this.volver();
  }
}
