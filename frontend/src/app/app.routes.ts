import { Routes } from '@angular/router';

export const routes: Routes = [

  {
    path: '',
    redirectTo: 'dashboard',
    pathMatch: 'full'
  },

  {
    path: 'dashboard',
    loadComponent: () =>
      import('./pages/dashboard/dashboard')
        .then(m => m.Dashboard)
  },

  {
    path: 'shipments',
    loadComponent: () =>
      import('./pages/shipments/shipments')
        .then(m => m.Shipments)
  },

  {
    path: 'drivers',
    loadComponent: () =>
      import('./pages/drivers/drivers')
        .then(m => m.Drivers)
  },

  {
    path: 'customers',
    loadComponent: () =>
      import('./pages/customers/customers')
        .then(m => m.Customers)
  },

  {
    path: 'hubs',
    loadComponent: () =>
      import('./pages/hubs/hubs')
        .then(m => m.Hubs)
  },

  {
    path: 'tracking-events',
    loadComponent: () =>
      import('./pages/tracking-events/tracking-events')
        .then(m => m.TrackingEvents)
  },

  {
    path: 'alerts',
    loadComponent: () =>
      import('./pages/alerts/alerts')
        .then(m => m.Alerts)
  },

  {
    path: 'analytics',
    loadComponent: () =>
      import('./pages/analytics/analytics')
        .then(m => m.Analytics)
  },

  {
    path: 'support',
    loadComponent: () =>
      import('./pages/support/support')
        .then(m => m.Support)
  },

  {
    path: '**',
    redirectTo: 'dashboard'
  }

];
