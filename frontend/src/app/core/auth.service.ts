import { HttpClient } from "@angular/common/http";
import { inject, Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { AuthResponse, LoginRequest, RegisterRequest, User } from "./model";

@Injectable({providedIn: 'root'})                //same as spring @service
export class AuthService {
    private http = inject(HttpClient);

    register(request: RegisterRequest): Observable<User> {
        return this.http.post<User>('/api/auth/register', request);
    }
    login(request: LoginRequest): Observable<AuthResponse> {
        return this.http.post<AuthResponse>('/api/auth/login', request);
    }
    
}

