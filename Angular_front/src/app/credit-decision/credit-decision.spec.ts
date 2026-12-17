import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CreditDecision } from './credit-decision';

describe('CreditDecision', () => {
  let component: CreditDecision;
  let fixture: ComponentFixture<CreditDecision>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CreditDecision],
    }).compileComponents();

    fixture = TestBed.createComponent(CreditDecision);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
