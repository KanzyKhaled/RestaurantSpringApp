import {Component, OnInit} from '@angular/core';
import {Routes} from "@angular/router";
import {ProductsComponent} from "../products/products.component";
import {CardDetailsComponent} from "../card-details/card-details.component";
import {ContactInfoComponent} from "../contact-info/contact-info.component";
import {ChefsComponent} from "../chefs/chefs.component";
import {CardService} from "../../../service/card.service";

@Component({
  selector: 'app-card',
  templateUrl: './card.component.html',
  styleUrls: ['./card.component.css']
})

export class CardComponent  implements OnInit {
  totalProductSize: number = 0;
  totalProductPrice: number = 0;
  routes: Routes = [];

  constructor(private cardService: CardService) {
  }

  ngOnInit() {

    this.getTotals();
  }

  getTotals(){
    this.cardService.totalPrice.subscribe(
      value => this.totalProductPrice = value
    )
    this.cardService.totalOrderSize.subscribe(
      value => this.totalProductSize = value
    )
  }
}
