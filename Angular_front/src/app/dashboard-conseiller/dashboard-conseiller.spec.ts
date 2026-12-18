import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DashboardConseiller } from './dashboard-conseiller';

describe('DashboardConseiller', () => {
  let component: DashboardConseiller;
  let fixture: ComponentFixture<DashboardConseiller>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DashboardConseiller],
    }).compileComponents();

    fixture = TestBed.createComponent(DashboardConseiller);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
