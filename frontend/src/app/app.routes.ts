import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', loadComponent: () => import('./pages/dashboard.page').then(m => m.DashboardPage) },
  { path: 'login', loadComponent: () => import('./pages/login.page').then(m => m.LoginPage) },
  { path: 'usuario', loadComponent: () => import('./pages/usuario.page').then(m => m.UsuarioPage) },
  { path: 'producto', loadComponent: () => import('./pages/producto.page').then(m => m.ProductoPage) },
  { path: 'subasta', loadComponent: () => import('./pages/subasta.page').then(m => m.SubastaPage) },
  { path: 'oferta', loadComponent: () => import('./pages/oferta.page').then(m => m.OfertaPage) },
  { path: 'ganador', loadComponent: () => import('./pages/ganador.page').then(m => m.GanadorPage) },
  { path: 'pago', loadComponent: () => import('./pages/pago.page').then(m => m.PagoPage) },
  { path: '**', redirectTo: 'dashboard' }
];
