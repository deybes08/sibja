import { TestBed } from '@angular/core/testing';

import { PRUEBVAService } from './pruebva.service';

describe('PRUEBVAService', () => {
  beforeEach(() => TestBed.configureTestingModule({}));

  it('should be created', () => {
    const service: PRUEBVAService = TestBed.get(PRUEBVAService);
    expect(service).toBeTruthy();
  });
});
