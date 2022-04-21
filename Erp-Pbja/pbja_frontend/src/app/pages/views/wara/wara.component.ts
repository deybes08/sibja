import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { environment } from '../../../../environments/environment';
import { LoginService } from '../login/login.service';

@Component({
  selector: 'app-wara',
  templateUrl: './wara.component.html'
})
export class WaraComponent implements OnInit {

  tokenWara: string;
  datostoken: string;
  tituloPanel :String = "VERIFICADOR INGRESO WARA";

  constructor(private activatedRoute: ActivatedRoute, private loginService: LoginService) { }

  ngOnInit() {
    this.activatedRoute.paramMap.subscribe(params => {
      this.tokenWara = params.get('token');      
    });

    if(this.tokenWara != null){
      this.loginService.guardarUsuarioWara(this.tokenWara);
      this.loginService.guardarcliente();
      window.location.href= environment.host_login;
    }
  }

}
