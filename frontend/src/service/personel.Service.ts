import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BaseService } from '../core/baseService';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class PersonelService extends BaseService {
  protected baseUrl = '/Personel';

  constructor(http: HttpClient) {
    super(http);
  }

  getir(): Observable<any[]> {
    return this.get<any[]>('getir');
  }

  ara(adSoyad: string): Observable<any[]> {
    return this.get<any[]>(`ara/${adSoyad}`);
  }

  sil(id: number): Observable<any[]> {
    return this.delete<any[]>(`sil?idPersonel=${id}`);
  }
  ekle(data: any): Observable<any> {
    return this.post<any>(`ekle`, data)
  }

  guncelle(data: any, idPersonel: number): Observable<any> {
    return this.put<any>(`guncelle/${idPersonel}`, data);
  }

  liste(): Observable<any[]>{
    return this.get<any[]>(`listele`)
  }

  departmanaGoreGetir(departman: string): Observable<any[]>{
    return this.get<any[]>(`filtrele/${departman}`)
  }
}