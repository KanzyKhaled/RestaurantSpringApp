import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {map} from "rxjs/operators";

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl = 'http://localhost:9090/auth';  // login   signup
  constructor(private http: HttpClient) {
  }


  createAccount(username, password): Observable<any> {
    return this.http.post<any>(this.baseUrl + "/signup", {username, password}).pipe(
      map(
        response => response
      )
    )
  }

  login(userName, password): Observable<any> {
    return this.http.post<any>(this.baseUrl + '/login', {username: userName, password}).pipe(
      map(response => {
        sessionStorage.setItem('token', response.token);
        //  decode JWT payload — claim name is "userId"
        const payload = JSON.parse(atob(response.token.split('.')[1]));
        sessionStorage.setItem('userId', payload.userId); // matches jwtBuilder.claim("userId", ...)
        return response;
      })
    );
  }

  isUserLogin(): boolean {
    return sessionStorage.getItem("token") != null &&
                     sessionStorage.getItem("token") != undefined;
  }

  logOut() {
    sessionStorage.removeItem("token")
  }


}
