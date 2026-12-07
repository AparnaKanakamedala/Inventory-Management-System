import { Routes } from '@angular/router';
import {Dashboard} from './features/dashboard/dashboard'
import {Products} from './features/products/products'

export const routes: Routes = [
    { path: '', redirectTo: 'dashboard', pathMatch: 'full'},
    { path: 'dashboard', component: Dashboard },
    { path: 'products', component: Products }

];
