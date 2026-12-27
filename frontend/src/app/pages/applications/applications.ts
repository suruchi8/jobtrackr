import { DatePipe } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { ApplicationService } from '../../core/application.service';
import { JobApplication, Page } from '../../core/model';

@Component({
  imports: [DatePipe],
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

  ngOnInit(): void {
    this.load();
  }

  protected load(): void {
    this.loading.set(true);
    this.error.set(null);

    this.applicationService.list(this.currentPage(), this.pageSize).subscribe({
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
}
