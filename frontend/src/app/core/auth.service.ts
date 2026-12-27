import { HttpClient } from "@angular/common/http";
import {computed, inject, Injectable , signal} from "@angular/core";
import { Router } from '@angular/router';
import { Observable , tap} from "rxjs";
import { AuthResponse, LoginRequest, RegisterRequest, User } from "./model";


const SESSION_KEY = 'jobtrackr.session';
@Injectable({providedIn: 'root'})                //same as spring @service
export class AuthService {
    private http = inject(HttpClient);
    private router = inject(Router);
    private session = signal<AuthResponse | null>(loadSession());

    readonly user = computed(() => this.session()?.user ?? null);
    readonly isLoggedIn = computed(() => this.session() !== null);

    token(): string | null {
        return this.session()?.token ?? null;
    }

    register(request: RegisterRequest): Observable<User> {
        return this.http.post<User>('/api/auth/register', request);
    }
    login(request: LoginRequest): Observable<AuthResponse> {
        return this.http.post<AuthResponse>('/api/auth/login', request).pipe(
            tap((response) => {
                localStorage.setItem(SESSION_KEY, JSON.stringify(response));
                this.session.set(response);
            }),
        );
    }
    logout(): void {
        localStorage.removeItem(SESSION_KEY);
        this.session.set(null);
        this.router.navigate(['/login']);
    }
    
}

function loadSession(): AuthResponse | null {
    const saved = localStorage.getItem(SESSION_KEY);
    if (!saved) {
        return null;
    }
    const session: AuthResponse = JSON.parse(saved);
    if (new Date(session.expiresAt) <= new Date()) {
        localStorage.removeItem(SESSION_KEY);
        return null;
    }
    return session;
}

