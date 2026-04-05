import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {Category} from "../model/category";
import {map} from "rxjs/operators";
import {Product} from "../model/product";

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  baseUrl = 'http://localhost:9090/api/product';
  constructor(private http: HttpClient) {
  }

  getProducts(page, size): Observable<any> {
    return this.http.get<Product[]>(this.baseUrl + '?page=' + page + '&size=' + size).pipe(
      map(
        response => response
      )
    );
  }

  getProductsByCategoryId(id, page, size): Observable<any> {
    return this.http.get<Product[]>(this.baseUrl + '/searchByCategoryId/' + id + '?page=' + page + '&size=' + size).pipe(
      map(
        response => response
      )
    );
  }

  search(key, page, size): Observable<any> {
    return this.http.get<Product[]>(this.baseUrl + '/search?key=' + key + '&page=' + page + '&size=' + size).pipe(
      map(
        response => response
      )
    );
  }
}
