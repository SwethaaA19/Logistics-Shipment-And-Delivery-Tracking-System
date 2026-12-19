
import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { LogisticsApi } from '../../services/logistics-api';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class Dashboard implements OnInit {

  constructor(
  private api: LogisticsApi,
  private cdr: ChangeDetectorRef
) {}

  overviewCards: {
  title: string;
  value: string | number;
  icon: string;
  color: string;
  route: string;
  note: string;
}[] = [
    {
      title: 'Total Shipments',
      value: '--',
      icon: '📦',
      color: 'green',
      route: '/shipments',
      note: 'Loading shipment data...'
    },
    {
      title: 'Total Drivers',
      value: '--',
      icon: '🚚',
      color: 'blue',
      route: '/drivers',
      note: 'Loading driver data...'
    },
    {
      title: 'Delivery Hubs',
      value: '--',
      icon: '🏢',
      color: 'orange',
      route: '/hubs',
      note: 'Loading hub data...'
    },
    {
      title: 'Overdue Shipments',
      value: '--',
      icon: '🔔',
      color: 'red',
      route: '/shipments',
      note: 'Loading overdue data...'
    }
  ];

  quickLinks = [
    {
      title: 'Shipments',
      description: 'Manage and monitor shipments',
      icon: '📦',
      route: '/shipments'
    },
    {
      title: 'Drivers',
      description: 'View driver information',
      icon: '🚚',
      route: '/drivers'
    },
    {
      title: 'Customers',
      description: 'Manage customer information',
      icon: '👥',
      route: '/customers'
    },
    {
      title: 'Delivery Hubs',
      description: 'Explore your logistics hubs',
      icon: '🏢',
      route: '/hubs'
    },
    {
      title: 'Tracking Events',
      description: 'Monitor shipment tracking events',
      icon: '📍',
      route: '/tracking-events'
    },
    {
      title: 'Analytics',
      description: 'View logistics performance',
      icon: '📊',
      route: '/analytics'
    }
  ];

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {

    // Load dashboard summary
    this.api.getDashboardSummary().subscribe({
      next: (data: any) => {
        console.log('Dashboard summary:', data);

        this.overviewCards[0].value = data.totalShipments;
        this.overviewCards[0].note =
          'Registered shipments';

        this.overviewCards[3].value = data.overdueShipmentCount;
        this.overviewCards[3].note =
          'Shipments past expected delivery date';

        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading dashboard summary:', error);
        this.overviewCards[0].note = 'Unable to load data';
        this.overviewCards[3].note = 'Unable to load data';
      }
    });

    // Load driver count
    this.api.getDrivers().subscribe({
      next: (drivers) => {
        console.log('Drivers:', drivers);
        this.overviewCards[1].value = drivers.length;
        this.overviewCards[1].note = 'Registered drivers';
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading drivers:', error);
        this.overviewCards[1].note = 'Unable to load data';
      }
    });

    // Load hub count
    this.api.getHubs().subscribe({
      next: (hubs) => {
        console.log('Hubs:', hubs);
        this.overviewCards[2].value = hubs.length;
        this.overviewCards[2].note = 'Registered delivery hubs';
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Error loading hubs:', error);
        this.overviewCards[2].note = 'Unable to load data';
      }
    });

  }

}
