import { DatePipe, TitleCasePipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { ApplicationService } from '../../core/application.service';
import { ApplicationStatus, JobApplication, Page } from '../../core/model';
import { RouterLink } from '@angular/router';

@Component({
  imports: [DatePipe, RouterLink, TitleCasePipe],
  selector: 'app-applications',
  styleUrl: './applications.scss',
  templateUrl: './applications.html',
})
export class Applications implements OnInit {
  private applicationService = inject(ApplicationService);

  protected loading = signal(true);
  protected error = signal<string | null>(null);
  protected page = signal<Page<JobApplication> | null>(null);
  protected currentPage = signal(0);
  protected readonly pageSize = 5;

  protected status = signal('');
  protected q = signal('');

  ngOnInit(): void {
    this.load();
  }

  protected load(): void {
    this.loading.set(true);
    this.error.set(null);

    this.applicationService.list(this.currentPage(), this.pageSize, this.status(), this.q()).subscribe({
      next: (page) => {
        this.page.set(page);
        this.loading.set(false);
      },
      error: () => {
        this.error.set('Failed to load applications');
        this.loading.set(false);
      },
    });
  }
  protected previous(): void {
    this.currentPage.set(this.currentPage() - 1);
    this.load();
  }

  protected next(): void {
    this.currentPage.set(this.currentPage() + 1);
    this.load();
  }

  protected setStatus(value: string): void{
    this.status.set(value);
    this.currentPage.set(0); 
    this.load();
  }
  protected setQuery(value: string): void {
    this.q.set(value.trim());
    this.currentPage.set(0); 
    this.load();
  }
    protected readonly statuses: ApplicationStatus[] = ['WISHLIST', 'APPLIED', 'INTERVIEW', 'OFFER', 'REJECTED', 'GHOSTED'];
}
