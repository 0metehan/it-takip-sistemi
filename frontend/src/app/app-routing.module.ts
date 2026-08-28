import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { PersonelComponent } from './personel/personel.component';
import { ZimmetComponent } from './zimmet/zimmet.component';
import { PersonelHesapComponent } from './personel-hesap/personel-hesap.component';
import { KameraComponent } from './kamera/kamera.component';
import { SatisGecmisiComponent } from './satis-gecmisi/satis-gecmisi.component';

const routes: Routes = [
  { path: '', redirectTo: 'personel', pathMatch: 'full' },
  { path: 'personel', component: PersonelComponent },
  { path: 'zimmet', component: ZimmetComponent },
  { path: 'personel-hesap', component: PersonelHesapComponent },
  { path: 'kamera' , component: KameraComponent},
  { path: 'satis-gecmisi', component: SatisGecmisiComponent},
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }