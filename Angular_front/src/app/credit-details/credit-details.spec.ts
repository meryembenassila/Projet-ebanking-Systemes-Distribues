import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreditDetails } from './credit-details';

describe('CreditDetails', () => {
  let component: CreditDetails;
  let fixture: ComponentFixture<CreditDetails>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreditDetails],
    }).compileComponents();

    fixture = TestBed.createComponent(CreditDetails);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
