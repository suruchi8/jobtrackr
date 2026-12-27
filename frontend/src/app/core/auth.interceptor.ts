import { HttpInterceptorFn, HttpErrorResponse } from "@angular/common/http";
import { AuthService } from "./auth.service";
import { inject } from "@angular/core";
import { throwError } from "rxjs";
import { catchError } from "rxjs";

export const authInterceptor : HttpInterceptorFn = (req, next) => {

    const auth = inject(AuthService);
    const token = auth.token();

    const request = token
    ? req.clone({ setHeaders: { Authorization: `Bearer ${token}` } })
    : req;

    return next(request).pipe(
        catchError((err: HttpErrorResponse) => {
            if (err.status === 401 && token) {
                auth.logout();
            }
           return throwError(() => err);     } )
    );

}