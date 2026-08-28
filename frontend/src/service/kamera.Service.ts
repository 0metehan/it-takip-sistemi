import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BaseService } from '../core/baseService';
import { HttpClient } from '@angular/common/http';
import { HttpParams } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class KameraService extends BaseService {
  protected baseUrl = '/Kamera';

  constructor(http: HttpClient) {
    super(http);
  }

  getir(): Observable<any[]>{
    return this.get<any[]>(`getir`)
  }

  sil(idKamera :number): Observable<any[]>{
    return this.delete<any[]>(`sil/${idKamera}`)
  }

  ekle(data: any): Observable<any>{
    return this.post<any>(`ekle`, data)
  }

  guncelle(idKamera :number , data: any): Observable<any>{
    return this.put<any>(`guncelle/${idKamera}`, data)
  }

  filtrele(arama: string): Observable<any[]> {
  return this.get<any[]>(`filtrele?arama=${encodeURIComponent(arama)}`);
}

durumGetir(kameraDurum: string): Observable<any[]> {
  return this.get<any[]>(`durum/${encodeURIComponent(kameraDurum)}`);
}
  
}