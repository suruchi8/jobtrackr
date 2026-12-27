import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { JobApplication, Page } from './model';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class ApplicationService {
  private http = inject(HttpClient);

  list(page: number, size: number): Observable<Page<JobApplication>> {
    return this.http.get<Page<JobApplication>>('/api/applications',{ params: { page, size } });
  }
}
