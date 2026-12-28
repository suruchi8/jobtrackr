import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { JobApplication, JobApplicationRequest, Page } from './model';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class ApplicationService {
  private http = inject(HttpClient);

  list(page: number, size: number, status: string, q: string): Observable<Page<JobApplication>> {
const params: Record<string, string | number> = {
      page,
      size,
    };

    if (status) {
      params['status'] = status;
    }
    if (q) {
      params['q'] = q;
    }
    return this.http.get<Page<JobApplication>>('/api/applications',{ params });
  }

  create(request: JobApplicationRequest): Observable<JobApplication>{
    return this.http.post<JobApplication>('/api/applications',request);
  }
}
