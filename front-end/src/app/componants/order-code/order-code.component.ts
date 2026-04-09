import { Component, OnInit } from '@angular/core';
import {ActivatedRoute, Router} from "@angular/router";

@Component({
  selector: 'app-order-code',
  templateUrl: './order-code.component.html',
  styleUrls: ['./order-code.component.css']
})
export class OrderCodeComponent implements OnInit {

  code: string = '';

  constructor(private activatedRoute: ActivatedRoute, private router: Router) {}

  ngOnInit(): void {
    const hasCode = this.activatedRoute.snapshot.paramMap.has('code');
    this.code = hasCode
      ? this.activatedRoute.snapshot.paramMap.get('code')
      : 'No code found — please create an order';
  }


}
