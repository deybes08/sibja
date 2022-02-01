import { Component, OnInit } from '@angular/core';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { RegistroFacialBiometrica } from '../../../entities/registrofacialbiometrica';
import { FacialService } from './faciales.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-faciales',
  templateUrl: './faciales.component.html',
  styleUrls: []
})
export class FacialComponent implements OnInit {

  facial: RegistroFacialBiometrica;
  faciales: RegistroFacialBiometrica[];
  total: number;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;

  constructor(private facialService: FacialService, private ngModal: NgbModal) {
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'xl',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getAllFaciales();
  }

  getAllFaciales() {
    this.facialService.getAllFaciales()
    .subscribe((response) => {
      this.faciales = response;
      this.total = response.length;
    });
  }

  delete(facial) {
    //console.log("ID: " + facial.idfacial);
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
          this.facialService.deleteFacial(facial.idfacial)
            .subscribe((response) => {
              this.faciales = this.faciales.filter(dat => dat !== facial);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amFaciales(dfacial,am){
    this.ngModal.open(am,this.modalOptions);
    
    if(dfacial !== undefined){
      this.titulo='Edicion de registro facial';
      this.facial = dfacial;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo registro facial';
      this.facial = new RegistroFacialBiometrica();
      this.nuevo = true;
    }
  }

  create(form): void {
    if (form.form.valid) {
      this.facialService.createFacial(this.facial)
      .subscribe((response) => {
        this.getAllFaciales();
        this.ngModal.dismissAll();
        //swal.fire('Nuevo Faciales', `<b>${response.marcador.marcador}</b> : ${response.mensaje}`, 'success');
        swal.fire('Nuevo registro facial', `<b>Faciales</b> : ${response.mensaje}`, 'success');
      });
    }
    else {
      swal.fire('Atencion!', 'Algunos campos del formulario nos estan correctamente llenados', 'error');
    }
  }

  update(form): void {
    if (form.form.valid) {
      this.facialService.updateFacial(this.facial)
        .subscribe((response) => {
          this.getAllFaciales();
          this.nuevo = true;
          this.ngModal.dismissAll();
          //swal.fire('Actualizacion Faciales', `<b>${response.marcador.nombre}</b> : ${response.mensaje}`, 'success');
          swal.fire('Actualizacion registro facial', `<b>Registro facial</b> : ${response.mensaje}`, 'success');
        });

      }
    else {
      swal.fire('Atencion!', 'Algunos campos del formulario nos estan correctamente llenados', 'error');
    }
  }

  close() {
    this.ngModal.dismissAll();
  }
}
