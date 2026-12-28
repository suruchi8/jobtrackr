import { Component, inject, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { ApplicationService } from '../../core/application.service';
import { ApplicationStatus, JobApplicationRequest } from '../../core/model';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-application-form',
  styleUrl: './application-form.scss',
  templateUrl: './application-form.html',
})
export class ApplicationForm {
 private fb = inject(FormBuilder);
 private applicationService = inject(ApplicationService);
 private router = inject(Router);
 
 protected readonly statuses : ApplicationStatus[] = ['WISHLIST','APPLIED','INTERVIEW','OFFER','REJECTED','GHOSTED'];

   protected form = this.fb.nonNullable.group({
    company: ['', [Validators.required, Validators.maxLength(150)]],
    position: ['', [Validators.required, Validators.maxLength(150)]],
    location: ['', Validators.maxLength(150)],
    jobUrl: ['', Validators.maxLength(500)],
    salaryRange: ['', Validators.maxLength(100)],
    status: this.fb.nonNullable.control<ApplicationStatus>('APPLIED', Validators.required),
    appliedDate: [''],
    notes: ['', Validators.maxLength(5000)],
  });

    protected saving = signal(false);
  protected error = signal<string | null>(null);

  protected submit() : void{
     if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
  }
 this.saving.set(true);
    this.error.set(null);

      const v = this.form.getRawValue();
    const request: JobApplicationRequest = {
      company: v.company.trim(),
      position: v.position.trim(),
      location: v.location || null,
      jobUrl: v.jobUrl || null,
      salaryRange: v.salaryRange || null,
      status: v.status,
      appliedDate: v.appliedDate || null,
      notes: v.notes || null,
    };

       this.applicationService.create(request).subscribe({
      next: () => this.router.navigate(['/applications']),
      error: () => {
        this.saving.set(false);
        this.error.set('Could not save the application. Please check the fields.');
      },
    });
}
}
