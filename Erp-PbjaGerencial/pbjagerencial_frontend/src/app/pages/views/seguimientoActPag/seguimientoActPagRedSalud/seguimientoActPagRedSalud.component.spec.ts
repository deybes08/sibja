/* tslint:disable:no-unused-variable */
import { async, ComponentFixture, TestBed } from '@angular/core/testing';
import { By } from '@angular/platform-browser';
import { DebugElement } from '@angular/core';

import { SeguimientoActPagRedSaludComponent } from './seguimientoActPagRedSalud.component';

describe('SeguimientoActPagRedSaludComponent', () => {
  let component: SeguimientoActPagRedSaludComponent;
  let fixture: ComponentFixture<SeguimientoActPagRedSaludComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SeguimientoActPagRedSaludComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SeguimientoActPagRedSaludComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
