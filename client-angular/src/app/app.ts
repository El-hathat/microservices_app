import { Component } from '@angular/core';

import {ApiService} from './services/api.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.html',
  styleUrls: ['./app.css']
})
export class AppComponent {   // Must match the class you bootstrap
  customers: any[] = [];
  bill: any | null = null;

  constructor(private api: ApiService) {
    this.api.getCustomers().subscribe((data: any[]) => this.customers = data);
    this.api.getBill(1).subscribe((data: any) => this.bill = data);
  }
}
