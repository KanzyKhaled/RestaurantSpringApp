import { Component } from '@angular/core';
import {RequestOrderService} from "../../../service/request-order.service";
import {ProductOrder} from "../../../model/product-order";
import {CardService} from "../../../service/card.service";
import {Router} from "@angular/router";

@Component({
  selector: 'app-card-details',
  templateUrl: './card-details.component.html',
  styleUrls: ['./card-details.component.css']
})
export class CardDetailsComponent {

  productOrders: ProductOrder[] = [];
  totalProductSize: number = 0;
  totalProductPrice: number = 0;

  constructor(private cardService: CardService, private requestOrderService: RequestOrderService, private router: Router) {

  }

  ngOnInit() {
    this.productOrders = this.cardService.productOrders;
    this.cardService.totalOrderSize.subscribe(
      value => this.totalProductSize = value
    );
    this.cardService.totalPrice.subscribe(
      value => this.totalProductPrice = value
    );
  }

  addProduct(productOrder: ProductOrder){
    this.cardService.addProductToOrder(productOrder);
  }

  removeSelectedProduct(productOrder: ProductOrder){
    this.cardService.removeProduct(productOrder);
  }

  removeFullProduct(productOrder: ProductOrder){
    this.cardService.remove(productOrder);
  }

  createOrder() {
    const productIds = this.cardService.productOrders.map(or => or.id);
    const userId = Number(sessionStorage.getItem('userId'));
    const code = 'ORD-' + Date.now();

    console.log('userId:', userId);
    console.log('productIds:', productIds); 

    this.requestOrderService.createOrder(productIds, userId, code).subscribe({
      next: (response) => {
        this.cardService.productOrders = [];
        this.cardService.totalOrderSize.next(0);
        this.cardService.totalPrice.next(0);
        this.router.navigateByUrl('/order-code/' + response.code);
      },
      error: (err) => console.error(err)
    });
  }
}
