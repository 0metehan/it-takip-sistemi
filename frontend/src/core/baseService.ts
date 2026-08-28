import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export abstract class BaseService {
  protected abstract baseUrl: string;

  constructor(protected http: HttpClient) {}

  protected get<R>(path: string = ''): Observable<R> {
    return this.http.get<R>(`${this.baseUrl}/${path}`);
  }

  protected post<R>(path: string, body: any): Observable<R> {
    return this.http.post<R>(`${this.baseUrl}/${path}`, body);
  }

  protected put<R>(path: string, body: any): Observable<R> {
    return this.http.put<R>(`${this.baseUrl}/${path}`, body);
  }

  protected delete<R>(path: string): Observable<R> {
    return this.http.delete<R>(`${this.baseUrl}/${path}`);
  }
}