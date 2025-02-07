import { Component, OnInit } from '@angular/core';
import { PersonnelEmployee } from '../../../entities/PersonnelEmployee';
import { PersonnelEmployeeService } from '../personnel-employee/personnel-employee.service';
import { HoraIngresoService } from '../hora-ingreso/hora-ingreso.service';
import { HoraIngreso } from '../../../entities/HoraIngreso';

@Component({
  selector: 'app-justificativo',
  templateUrl: './justificativo.component.html',
  styleUrls: ['./justificativo.component.css']
})
export class JustificativoComponent implements OnInit {

  tituloPanel: string = 'Registro de justificativos';
  idBiometrico: number;

  personas: PersonnelEmployee[];
  tipoHorarios: HoraIngreso[];

  constructor(
    private personnelEmployeeService: PersonnelEmployeeService,
    private horaIngresoService: HoraIngresoService,
  ) { }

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
}
