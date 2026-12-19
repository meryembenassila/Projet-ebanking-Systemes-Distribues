import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConseillerLayout } from './conseiller-layout';

describe('ConseillerLayout', () => {
  let component: ConseillerLayout;
  let fixture: ComponentFixture<ConseillerLayout>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ConseillerLayout],
    }).compileComponents();

    fixture = TestBed.createComponent(ConseillerLayout);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
