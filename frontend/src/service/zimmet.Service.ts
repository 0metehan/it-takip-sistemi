import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BaseService } from '../core/baseService';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class ZimmetService extends BaseService {
  protected baseUrl = '/Zimmet';

  constructor(http: HttpClient) {
    super(http);
  }

  getir(): Observable<any[]> {
    return this.get<any[]>('getir');
  }

  ara(adSoyad: string): Observable<any[]> {
    return this.get<any[]>(`ara/${adSoyad}`)
  }

  sil(id: number): Observable<any> {
    return this.delete<any>(`sil?idZimmet=${id}`);
  }

  ekle(data: any): Observable<any> {
    return this.post<any>(`ekle`, data)
  }

  guncelle(data: any, idZimmet: number): Observable<any> {
    return this.put<any>(`guncelle/${idZimmet}`, data);
  }

  liste(): Observable<any[]>{
    return this.get<any[]>(`cihazTuru`)
  }

  filtre(cihazTuru: string): Observable<any[]>{
    return this.get<any[]>(`filtre/${cihazTuru}`)
  }
}