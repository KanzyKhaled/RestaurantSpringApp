import {Component, OnInit} from '@angular/core';
import {Product} from "../../../model/product";
import {ProductService} from "../../../service/product.service";
import {ActivatedRoute} from "@angular/router";
import {CardService} from "../../../service/card.service";
import {ProductOrder} from "../../../model/product-order";

@Component({
  selector: 'app-products',
  templateUrl: './products.component.html',
  styleUrls: ['./products.component.css']
})

export class ProductsComponent  implements OnInit {

  products: Product[] = [];
  message: string = '';
  pageNumber: number = 1;
  pageSize: number = 20;
  totalProductSize: number = 0;

  constructor(private productService: ProductService, private activatedRoute: ActivatedRoute, private cardService: CardService) {

  }

  ngOnInit(): void {
    this.activatedRoute.paramMap.subscribe(
      () => this.loadProducts(this.pageNumber)
    )
  }

  // http://localhost:4200/products
  // http://localhost:4200/category/1
  // http://localhost:4200/search/rice
  loadProducts(pageNum) {
    // check
    let hasCategoryId = this.activatedRoute.snapshot.paramMap.has('id');
    let hasKey = this.activatedRoute.snapshot.paramMap.has('key');
    if (hasCategoryId) {
      let categoryId = this.activatedRoute.snapshot.paramMap.get('id');
      this.getProductByCategoryId(categoryId, pageNum);
      return;
    } else if (hasKey) {
      let key = this.activatedRoute.snapshot.paramMap.get('key');
      this.searchByKey(key,pageNum);
      return;
    }

    this.getProducts(pageNum);
  }


  getProducts(pageNum) {
    this.productService.getProducts(pageNum, this.pageSize).subscribe(
      response => {
        this.products = response.products;//  extract products
        this.totalProductSize = response.totalProducts;//  extract total
      }
    );
  }

  getProductByCategoryId(id, pageNum) {
    this.productService.getProductsByCategoryId(id, pageNum, this.pageSize).subscribe({
      next: (response) => {
        this.products = response.products;              //  extract products
        this.totalProductSize = response.totalProducts; //  extract total

        if (this.products.length === 0) {
          this.message = 'No products in this category, we will add new items soon!';
        } else {
          this.message = ''; //  clear message when products exist
        }
      },
      error: (err) => console.error(err)
    });
  }


  // tslint:disable-next-line:typedef
  searchByKey(key, pageNum) {
    this.productService.search(key, pageNum , this.pageSize).subscribe(
      response => {
        this.products = response.products;//  extract products
        this.totalProductSize = response.totalProducts;//  extract total
      }
    );
  }

  pagination(){
    this.loadProducts(this.pageNumber);
  }

  changePageSize(event: Event){
    this.pageSize = +(<HTMLInputElement>event.target).value;
    this.loadProducts(this.pageNumber);

  }

  addProduct(product: Product){
    let productOrder = new ProductOrder(product);
    this.cardService.addProductToOrder(productOrder);
  }

}
