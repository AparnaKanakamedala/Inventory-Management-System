import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  imports: [RouterLink],
  selector: 'app-sidebar',
  styleUrl: './sidebar.scss',
  templateUrl: './sidebar.html',
})
export class Sidebar {
  navItems = [
    {label: 'Dashboard', route: '/dashboard', icon:'📊'},
    {label: 'Products', route: '/products', icon:'📦'},
    {label: 'Inventory', route: '/inventory', icon:'🏷️'},
    {label: 'Suppliers', route: '/suppliers', icon:'🏭'},
    {label: 'Orders', route: '/orders', icon:'🛒'},
  ];
}
