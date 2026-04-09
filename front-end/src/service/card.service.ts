import { Injectable } from '@angular/core';
import {BehaviorSubject, Subject} from 'rxjs';
import {ProductOrder} from '../model/product-order';
import {isEmpty} from 'rxjs/operators';

@Injectable({
  providedIn: 'root'
})
export class CardService {
  productOrders: ProductOrder[] = [];
  totalPrice: Subject<number> = new BehaviorSubject<number>(0);
  totalOrderSize: Subject<number> = new BehaviorSubject<number>(0);

  constructor() { }

  // case 1 : productOrders for first one quantity = 1
  // case 2 : productOrders is not for first one
  // tslint:disable-next-line:typedef
  addProductToOrder(product: ProductOrder)
  {
    let isExist = false;
    let existedProduct: ProductOrder;
    if (this.productOrders.length > 0){
      existedProduct =  this.productOrders.find(productOrder => productOrder.id === product.id);
    }
    isExist = (existedProduct !== undefined);
    if (isExist){
      existedProduct.quantity++;
    }else{
      this.productOrders.push(product);
    }
    this.calculateTotals();
  }

// tslint:disable-next-line:typedef
  calculateTotals()
  {
    let totalElementPrice: number = 0;
    let totalElementSize: number = 0;

    for (const order of this.productOrders){
      totalElementPrice += order.quantity * order.price;
      totalElementSize += order.quantity;
    }
    this.totalPrice.next(totalElementPrice);
    this.totalOrderSize.next(totalElementSize);
  }

  removeProduct(product: ProductOrder){
    product.quantity--;
    if(product.quantity === 0){
      this.remove(product);
    }else {
      this.calculateTotals();
    }
  }

  remove(product: ProductOrder){
    let index = this.productOrders.findIndex(productOrder => productOrder.id === product.id);
    if(index > -1){
      this.productOrders.splice(index, 1);
    }
    this.calculateTotals();
  }
}
