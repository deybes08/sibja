import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import * as L from 'leaflet';
import { icon, latLng, Map, MapOptions, Marker, tileLayer } from 'leaflet';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Infraestructura } from '../../../entities/infraestructura';
import { InfraestructuraService } from './infraestructura.service';

@Component({
  selector: 'app-infraestructura',
  templateUrl: './infraestructura.component.html',
  styles: []
})
export class InfraestructuraComponent implements OnInit {

  dinfraestructura: Infraestructura;
  dinfraestructuras: Infraestructura[];
  total: number = 0;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;
  tituloPanel: String = "INFRAESTRUCTURAS";


  map: Map;
  mapOptions: MapOptions;
  marcador:Marker = new Marker([0,0]);

  constructor(private infraestructuraService: InfraestructuraService, private ngModal: NgbModal) { 
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getall();
  }

  initializeMapOptions() {
    this.mapOptions = {
      center: latLng(-16.4966348012818 , -68.1274974346161),
      zoom: 17,
      layers: [
        tileLayer(
          'http://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',
          {
            maxZoom: 18,
            attribution: 'Map data © OpenStreetMap contributors'
          })
      ],
    };
  }

  onMapReady(map: Map) {
    this.map = map;
  }

  onClickMap(map) {
    let latlong = map.latlng;
    this.dinfraestructura.latitud = latlong.lat;
    this.dinfraestructura.longitud = latlong.lng;
    this.addMarker(latlong.lat,latlong.lng);
  }

  addMarker(latitud,longitud) {
    this.marcador.remove();
    this.marcador = new Marker([latitud,longitud])
      .setIcon(
        icon({
          iconSize: [25, 41],
          iconAnchor: [13, 41],
          iconUrl: environment.recurso + 'img/icon/marker-icon.png'
        }));
    this.marcador.addTo(this.map);
    this.map.panTo(new L.LatLng(parseFloat(latitud),parseFloat(longitud)));
  }

  getall() {
    this.infraestructuraService.getAllInfraestructura()
      .subscribe((response) => {
        this.dinfraestructuras = response;
        this.total = response.length;
      })
  }

  delete(infraestructura) {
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
          this.infraestructuraService.deleteInfraestructura(infraestructura.idInfraestructura)
            .subscribe((response) => {
              this.dinfraestructuras = this.dinfraestructuras.filter(dat => dat !== infraestructura);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amInfraestructura(infraestructura,am){
    this.ngModal.open(am,this.modalOptions);
    this.initializeMapOptions();
    if(infraestructura !== undefined){
      this.titulo='Edicion de Infraestructura';
      setTimeout(()=>{
        this.addMarker(this.dinfraestructura.latitud,this.dinfraestructura.longitud);
      }, 500 ); 
      this.dinfraestructura = infraestructura;
      this.nuevo = false;
    }else{
      this.titulo='Nueva Infraestructura';
      this.dinfraestructura = new Infraestructura();
      this.nuevo = true;
    }
  }

  create(): void {
    if(this.dinfraestructura.latitud == null || this.dinfraestructura.longitud == null) {
      swal.fire('Alerta', `<b>Debe</b> : Seleccionar hubicacion en el mapa`, 'warning');
    }else{
      this.infraestructuraService.createInfraestructura(this.dinfraestructura)
      .subscribe((response) => {
        this.getall();
        this.ngModal.dismissAll();
        swal.fire('Nueva Infraestructura', `<b>${response.infraestructura.descripcion}</b> : ${response.mensaje}`, 'success');
      });
    }
  }

  update(): void {
    this.infraestructuraService.updateInfraestructura(this.dinfraestructura)
    .subscribe((response) => {
      this.getall();
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Infraestructura', `<b>${response.infraestructura.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  close() {
    this.ngModal.dismissAll();
  }

}
