import { Injectable } from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {map} from "rxjs/operators";

@Injectable({
  providedIn: 'root'
})
export class RequestOrderService {
  private baseUrl = 'http://localhost:9090/api/orders';  //

  constructor(private http: HttpClient) { }

  createOrder(productIds: number[], userId: number, code: string): Observable<any> {
    const body = {
      userId,
      code,
      productIds
    };
    return this.http.post<any>(this.baseUrl, body);
  }
  getOrdersByUserId(userId: number): Observable<any> {
    return this.http.get<any>(`${this.baseUrl}/user/${userId}`);
  }
}
