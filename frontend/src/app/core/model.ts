export interface User {
  id: number;
  email: string;
  fullName: string;
}

export interface RegisterRequest {
  email: string;
  password: string;
  fullName: string;
}
export interface LoginRequest {
  email: string;
  password: string;
}

export interface AuthResponse {
  token: string;
  expiresAt: string;
  user: User;
}
export type ApplicationStatus = 'WISHLIST' | 'APPLIED' | 'INTERVIEW' | 'OFFER' | 'REJECTED' | 'GHOSTED';

export interface JobApplication {
  id: number;
  company: string;
  position: string;
  location: string | null;
  jobUrl: string | null;
  salaryRange: string | null;
  status: ApplicationStatus;
  appliedDate: string;
  notes: string | null;
  createdAt: string;
  updatedAt: string;
}
export interface Page<T> {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
}
export interface JobApplicationRequest{
  company: string;
  position: string;
  location: string | null;
  jobUrl: string | null;
  salaryRange: string | null;
  status: ApplicationStatus;
  appliedDate: string | null;
  notes: string | null;
}
