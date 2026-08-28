import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PersonelHesapComponent } from './personel-hesap.component';

describe('PersonelHesapComponent', () => {
  let component: PersonelHesapComponent;
  let fixture: ComponentFixture<PersonelHesapComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [PersonelHesapComponent]
    })
    .compileComponents();
    
    fixture = TestBed.createComponent(PersonelHesapComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
