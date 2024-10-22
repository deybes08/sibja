import { Component, OnInit } from '@angular/core';
import { PersonaBjaDto } from '../../../entities/Dto/PersonaBjaDto';
import { SintesisService } from '../sintesis/titulares/sintesis.service';
import { PersonaTitularDto } from '../../../entities/Dto/PersonaTitularDto';

@Component({
  selector: 'app-beneficios',
  templateUrl: './beneficios.component.html',
  styleUrls: ['./beneficios.component.css']
})
export class BeneficiosComponent implements OnInit {

  tituloPanel: String = 'Generar archivo .txt para sintesis TITULARES';
  nroDocumento: String;
  personas: PersonaTitularDto[];
  persona: PersonaTitularDto = new PersonaTitularDto();
  cargando: boolean = true;
  mostrarMensaje: boolean = false;
  mostrarTabla: boolean = false;
  mensajeBusqueda: String;
  
  constructor(
    private sintesisService: SintesisService,
  ) { }

  ngOnInit() {
  }

  getSearchPersonaBja() {
    this.mostrarTabla = false;
    this.cargando = false;
    this.mostrarMensaje = false;
    this.persona = new PersonaTitularDto();

    this.sintesisService.getSearchPersonaTitularBja(this.nroDocumento).subscribe((response) => {

      this.personas = response.personas;
      console.log('Datos: ', this.personas);

      if(this.personas != null) {
        this.mostrarTabla = true;
      } else {
        this.mostrarTabla = false;
      }

      this.cargando = true;
    }, (e) => {
      this.cargando = true;
      this.mostrarMensaje = true;
      this.mensajeBusqueda = e;
    });
  }

  downloadTxtFileTitular(persona): void {
    this.persona = persona;
    console.log(this.persona);
    this.sintesisService.exportTxtTitular(this.persona).subscribe(response => {
      this.downloadFile(response);
    });
  }

  downloadFile(data: string): void {
    const blob = new Blob([data], { type: 'text/plain' });
    const url = window.URL.createObjectURL(blob);
    const anchor = document.createElement('a');
    anchor.href = url;
    anchor.download = 'data.txt'; // Nombre del archivo
    anchor.click();
    window.URL.revokeObjectURL(url);
  }
}
