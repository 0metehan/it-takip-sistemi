import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { BaseService } from '../core/baseService';
import { HttpClient } from '@angular/common/http';

@Injectable({ providedIn: 'root' })
export class SatisService extends BaseService {
    protected baseUrl = '/SatisGecmisi';

    constructor(http: HttpClient) {
        super(http);
    }

    filtre(): Observable<any[]> {
        return this.get<any[]>(`filtre`)
    }

    liste(malzemeAdi: string): Observable<any[]> {
        return this.get<any[]>(`liste?malzemeAdi=${encodeURIComponent(malzemeAdi)}`);
    }

    getir(): Observable<any[]> {
        return this.get<any[]>(`getir`)
    }

    ekle(data: any): Observable<any> {
        return this.post<any>(`ekle`, data)
    }

    sil(id: number): Observable<any> {
        return this.delete<any>(`sil?idSatisGecmisi=${id}`);
    }

    guncelle(idSatisGecmisi: number, data: any): Observable<any> {
        return this.put(`guncelle/${idSatisGecmisi}`, data)
    }



}