import { ComponentFixture, TestBed } from '@angular/core/testing';
import { TrackingEvents } from './tracking-events';

describe('TrackingEvents', () => {
  let component: TrackingEvents;
  let fixture: ComponentFixture<TrackingEvents>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [TrackingEvents],
    }).compileComponents();

    fixture = TestBed.createComponent(TrackingEvents);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
