import {RouterModule, Routes} from '@angular/router';
import {AppComponent} from './app.component';
import {NgModule} from '@angular/core';
import {ProductsComponent} from './componants/products/products.component';
import {HeaderComponent} from './componants/header/header.component';
import {CategoryComponent} from './componants/category/category.component';
import {CardDetailsComponent} from './componants/card-details/card-details.component';
import {CardComponent} from './componants/card/card.component';
import {BrowserModule} from '@angular/platform-browser';
import {FooterComponent} from './componants/footer/footer.component';
import { ChefsComponent } from './componants/chefs/chefs.component';
import { ContactInfoComponent } from './componants/contact-info/contact-info.component';
import {APP_BASE_HREF} from '@angular/common';
import {HTTP_INTERCEPTORS, HttpClientModule} from "@angular/common/http";
import { LoginComponent } from './componants/login/login.component';
import { SignupComponent } from './componants/signup/signup.component';
import {AuthInterceptor} from "../interceptors/auth.interceptor";
import { AuthGuard } from './guard/auth.guard';
import { LoginGuard } from './guard/login.guard';
import {NgbPaginationModule} from "@ng-bootstrap/ng-bootstrap";
import { OrderCodeComponent } from './componants/order-code/order-code.component';
// http://localhost:4200/
export const routes: Routes =[
  // Protected routes — require login
  { path: 'products', component: ProductsComponent, canActivate: [AuthGuard] },
  { path: 'category/:id', component: ProductsComponent, canActivate: [AuthGuard] },
  { path: 'products/:key', component: ProductsComponent, canActivate: [AuthGuard] },
  { path: 'cardDetails', component: CardDetailsComponent, canActivate: [AuthGuard] },
  { path: 'contact-info', component: ContactInfoComponent, canActivate: [AuthGuard] },
  { path: 'chefs', component: ChefsComponent, canActivate: [AuthGuard] },
  { path: 'order-code/:code', component: OrderCodeComponent, canActivate: [AuthGuard] },
  //  Public routes — no guard needed
  { path: 'login', component: LoginComponent, canActivate: [LoginGuard] },
  { path: 'signup', component: SignupComponent, canActivate: [LoginGuard] },

  //  Default redirect
  { path: '', redirectTo: '/login', pathMatch: 'full' },
  { path: '**', redirectTo: '/login', pathMatch: 'full' }
];


/*
*   // http://localhost:4200/
  {path: '', component:OrderItemsComponent}
* */
@NgModule({
  declarations: [
    AppComponent,
    ProductsComponent,
    HeaderComponent,
    CategoryComponent,
    CardDetailsComponent,
    CardComponent,
    FooterComponent,
    ChefsComponent,
    ContactInfoComponent,
    LoginComponent,
    SignupComponent,
    OrderCodeComponent
  ],
  imports: [
    RouterModule.forRoot(routes),
    BrowserModule,
    HttpClientModule,
    NgbPaginationModule
  ],
  providers: [{ provide: HTTP_INTERCEPTORS, useClass: AuthInterceptor, multi: true },
    { provide: APP_BASE_HREF, useValue: '/' }],
  bootstrap: [
    AppComponent
  ]
})
export class AppModule { }
