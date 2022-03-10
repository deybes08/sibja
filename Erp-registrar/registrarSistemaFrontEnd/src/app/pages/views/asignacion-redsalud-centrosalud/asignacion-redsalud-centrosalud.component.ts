import { Component, OnInit } from "@angular/core";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { Departamento } from "../../../entities/deparatmento";
import { RedSalud } from "../../../entities/red-salud";
import { DepartamentoService } from "../departamento/departamento.service";
import { RedSaludService } from "../red-salud/red-salud.service";

@Component({
  selector: "app-asignacion-redsalud-centrosalud",
  templateUrl: "./asignacion-redsalud-centrosalud.component.html",
})
export class AsignacionRedsaludCentrosaludComponent implements OnInit {

  tituloPanel: string = "CENTROS DE SALUD POR RED DE SALUD";
  verCmdRedSalud: boolean;

  departamentos: Departamento[];
  redesSalud: RedSalud[];

  modalOptions: NgbModalOptions;

  constructor(
    private departamentoService: DepartamentoService,
    private ngModal: NgbModal,
    private redSaludService: RedSaludService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.verCmdRedSalud = false;
    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService
      .getAllDepartamentosActivos()
      .subscribe((response) => {
        this.departamentos = response;
      });
  }

  getAllCentrosSaludByDepartamentoAndActivos(departamento) {
    this.redSaludService
      .getAllRedesSaludActivosByDepartamento(departamento)
      .subscribe((response) => {
        this.redesSalud = response;

        if( this.redesSalud.length > 0 ) {
          this.verCmdRedSalud = true;
        } else {
          this.verCmdRedSalud = false;
        }
      });
  }
}
