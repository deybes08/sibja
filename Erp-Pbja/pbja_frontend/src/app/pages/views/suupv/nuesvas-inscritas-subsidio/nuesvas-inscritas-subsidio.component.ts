import { Component, OnInit } from "@angular/core";
import { CentroSaludService } from "../../services/centro-salud/centro-salud.service";
import { CentroSalud } from "../../../../entities/centroSalud";
import { MunicipioService } from "../../services/municipio/municipio.service";
import { Municipio } from "../../../../entities/municipio";

@Component({
  selector: "app-nuesvas-inscritas-subsidio",
  templateUrl: "./nuesvas-inscritas-subsidio.component.html",
  styleUrls: ["./nuesvas-inscritas-subsidio.component.css"],
})
export class NuesvasInscritasSubsidioComponent implements OnInit {
  centrosSalud: CentroSalud[];
  centroSalud: CentroSalud;
  municipios: Municipio[];
  municipio: Municipio;

  tituloPanel: string = "REPORTE DE NUEVAS INSCRITAS AL SUBSIDIO";

  constructor(
    private centroSaludService: CentroSaludService,
    private municipioService: MunicipioService
  ) {}

  ngOnInit() {
    this.getMunicipiosAsignados();
  }

  getMunicipiosAsignados() {
    this.municipioService.getAllMunicipiosAsignados().subscribe((response) => {
      this.municipios = response;
    });
  }

  getEstablecimientosSaludAsignados() {
    this.centroSaludService
      .getAllCentrosSaludByMedicoReporte(this.municipio.idMunicipio)
      .subscribe((response) => {
        this.centrosSalud = response;
      });
  }
}
