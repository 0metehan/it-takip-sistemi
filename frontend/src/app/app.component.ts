import { Component, OnInit } from '@angular/core';
import { MenuItem } from 'primeng/api';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  menuItems: MenuItem[] = [];

  ngOnInit(): void {
    this.menuItems = [
      { label: 'Personel', icon: 'pi pi-users', routerLink: '/personel' },
      { label: 'Zimmet', icon: 'pi pi-desktop', routerLink: '/zimmet' },
      { label: 'Personel Hesap', icon: 'pi pi-id-card', routerLink: '/personel-hesap' },
      { label: 'Kamera', icon: 'pi pi-video', routerLink: '/kamera' },
      { label: 'Satis', icon: 'pi pi-shopping-cart', routerLink: '/satis-gecmisi' },
    ];
  }
}