import { Component, OnInit } from '@angular/core';
import { HistoricoSuppvService } from '../historico-suppv/historico-suppv.service';
import { PaqueteHabiltiadoSuppvHistorico } from '../../../entities/PaqueteHabiltiadoSuppvHistorico';

@Component({
  selector: 'app-detalle-paquete-historico',
  templateUrl: './detalle-paquete-historico.component.html',
  styleUrls: ['./detalle-paquete-historico.component.css']
})
export class DetallePaqueteHistoricoComponent implements OnInit {

  tituloPanel: string = 'Detalle de Registro de Paquete Entregado';

  paquetesHabilitados: PaqueteHabiltiadoSuppvHistorico[];

  constructor(
    private historicoSuppvService: HistoricoSuppvService,
  ) { }

  ngOnInit() {
    this.getAllPaquetesHabilitadosByUsuario();
  }

  getAllPaquetesHabilitadosByUsuario () {
    this.historicoSuppvService.getPaquetesHabilitadosByUsuario()
    .subscribe((response) => {
      this.paquetesHabilitados = response;
    });
  }

}
