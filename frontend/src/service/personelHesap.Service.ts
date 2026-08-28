import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BaseService } from '../core/baseService';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class PersonelHesapService extends BaseService {
  protected baseUrl = '/PersonelHesap';

  constructor(http: HttpClient) {
    super(http);
  }

  getir(): Observable<any[]> {
    return this.get<any[]>('getir');
  }

  ara(adSoyad: string): Observable<any[]> {
    return this.get<any[]>(`ara/${adSoyad}`)
  }
  sil(id: number): Observable<any[]> {
    return this.delete<any[]>(`sil?idPersonelHesap=${id}`);
  }
  ekle(data: any): Observable<any> {
    return this.post<any>(`ekle`, data)
  }
  guncelle(data: any, idPersonelHesap: number): Observable<any> {
    return this.put<any>(`guncelle/${idPersonelHesap}`, data);
  }
  liste(): Observable<any[]> {
    return this.get<any[]>(`hesap`)
  }
  filtre(hesapAdi: string):Observable<any[]>{
    return this.get<any[]>(`filtre/${hesapAdi}`)
  }
}