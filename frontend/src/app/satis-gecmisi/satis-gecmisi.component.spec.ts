import { ComponentFixture, TestBed } from '@angular/core/testing';

import { SatisGecmisiComponent } from './satis-gecmisi.component';

describe('SatisGecmisiComponent', () => {
  let component: SatisGecmisiComponent;
  let fixture: ComponentFixture<SatisGecmisiComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [SatisGecmisiComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(SatisGecmisiComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
