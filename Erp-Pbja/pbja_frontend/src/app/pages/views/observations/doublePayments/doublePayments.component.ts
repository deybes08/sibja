import { DoublePaymentsDto } from './../../../../entities/Dto/doublePaymentsDto';
import { Component, OnInit, Input } from '@angular/core';
import { PaymentsService } from '../../services/payments/payments.service';
import { HolderService } from '../../services/holder/holder.service';
import { PaymentsDto } from '../../../../entities/Dto/paymentsDto';
import { HolderDto } from '../../../../entities/Dto/holderDto';

@Component({
  selector: 'app-doublePayments',
  templateUrl: './doublePayments.component.html'
})
export class DoublePaymentsComponent implements OnInit {

  @Input() identityDocument: string;

  dPaymentsDto: PaymentsDto[];
  dDoublePaymentsDto: DoublePaymentsDto[];
  dHolderDto: HolderDto[];
  loadPayments: boolean = false;
  loadDoublePayments: boolean = false;
  loadObservationIEC: boolean = false;
  
  constructor(private paymentsService: PaymentsService, private holderService: HolderService) { }

  ngOnInit() {
    this.getlistBeneficiaryPayments(this.identityDocument);
    this.getlistDoubleBeneficiaryPayments(this.identityDocument);
    this.getlistObservationBeneficiaryHistoryIEC(this.identityDocument);
  }

  getlistBeneficiaryPayments(ci:string){
    this.loadPayments = true;
    this.paymentsService.getlistBeneficiaryPayments(ci)
    .subscribe((response) => {
      this.loadPayments = false;
      this.dPaymentsDto = response;
    });
  }

  getlistDoubleBeneficiaryPayments(ci:string){
    this.loadDoublePayments = true;
    this.paymentsService.getlistDoubleBeneficiaryPayments(ci)
    .subscribe((response) => {
      this.loadDoublePayments = false;
      this.dDoublePaymentsDto = response;
    });
  }

  getlistObservationBeneficiaryHistoryIEC(ci:string){
    this.loadObservationIEC = true;
    this.holderService.getlistObservationBeneficiaryHistoryIEC(ci)
    .subscribe((response) => {
      this.loadObservationIEC = false;
      this.dHolderDto = response;
    });
  }
  

}
