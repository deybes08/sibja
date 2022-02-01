import { Component, OnInit } from '@angular/core';
import { Piso } from '../../../entities/piso';
import { Infraestructura } from '../../../entities/infraestructura';
import { PisoService } from './piso.service';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import swal from 'sweetalert2';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-piso',
  templateUrl: './piso.component.html',
  styles: []
})
export class PisoComponent implements OnInit {

  dpiso: Piso;
  dpisos: Piso[];
  dinfraestructuras: Infraestructura[];
  dinfraestructura: Infraestructura = new Infraestructura();
  total: number = 0;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;
  tituloPanel: String = "PISOS";


  constructor(private infraestructuraService: InfraestructuraService, private pisoService: PisoService, private ngModal: NgbModal) { 
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'lg',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getAllInfraestructura();
  }

  getAllPiso(infraestructura) {
    this.pisoService.getAllPiso(infraestructura)
    .subscribe((response) => {
      this.dpisos = response;
      this.total=response.length;

    });
  }

  getAllInfraestructura() {
    this.infraestructuraService.getAllInfraestructura()
    .subscribe((response) => {
      this.dinfraestructuras = response;
    });
  }

  delete(piso) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
      .then((result) => {
        if (result.value) {
          this.pisoService.deletePiso(piso.idPiso)
            .subscribe((response) => {
              this.dpisos = this.dpisos.filter(dat => dat !== piso);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amPiso(piso,am){
    this.ngModal.open(am,this.modalOptions);

    if(piso !== undefined){
      this.titulo='Edición de Piso';
      this.dpiso = piso;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo Piso';
      this.dpiso = new Piso();
      this.nuevo = true;
    }
  }

  create(form): void {
    if (form.form.valid) {
      this.dpiso.infraestructura = this.dinfraestructura;
      this.pisoService.createPiso(this.dpiso)
      .subscribe((response) => {
        this.getAllPiso(this.dinfraestructura);
        this.ngModal.dismissAll();
        swal.fire('Nuevo Piso', `<b>${response.piso.nombre}</b> : ${response.mensaje}`, 'success');
      });
    }
    else {
      swal.fire('Atencion!', 'Algunos campos del formulario nos estan correctamente llenados', 'error');
    }
  }

  update(form): void {
    if (form.form.valid) {
      
      this.pisoService.updatePiso(this.dpiso)
        .subscribe((response) => {
        //  this.getall();
          this.getAllPiso(this.dpiso.infraestructura);
          this.ngModal.dismissAll();
          swal.fire('Actualizacion Piso', `<b>${response.piso.nombre}</b> : ${response.mensaje}`, 'success');
        });

      }
    else {
      swal.fire('Atencion!', 'Algunos campos del formulario nos estan correctamente llenados', 'error');
    }
  }

  close() {
    this.ngModal.dismissAll();
  }

  isEmptyObject(obj) {
    return (obj && (Object.keys(obj).length === 0));
  }
}
