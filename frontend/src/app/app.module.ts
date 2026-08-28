import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { PersonelHesapComponent } from './personel-hesap/personel-hesap.component';
import { SHARED_IMPORTS } from '../shared/shared-imports';
import { PersonelComponent } from './personel/personel.component';
import { ZimmetComponent } from './zimmet/zimmet.component';
import { ConfirmationService, MessageService } from 'primeng/api';
import { KameraComponent } from './kamera/kamera.component';
import { SatisGecmisiComponent } from './satis-gecmisi/satis-gecmisi.component';

@NgModule({
  declarations: [
    AppComponent,
    PersonelHesapComponent,
    PersonelComponent,
    ZimmetComponent,
    KameraComponent,
    SatisGecmisiComponent,
  ],
  imports: [
    BrowserModule,
    BrowserAnimationsModule,
    HttpClientModule,
    SHARED_IMPORTS,
    AppRoutingModule
  ],
  providers: [ConfirmationService, MessageService],
  bootstrap: [AppComponent]
})
export class AppModule { }
