import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-support',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './support.html',
  styleUrl: './support.css'
})
export class Support {

  supportTopics = [
    {
      icon: '📦',
      title: 'Shipment Management',
      description: 'Learn how to manage shipment records and delivery operations.'
    },
    {
      icon: '🚚',
      title: 'Driver Management',
      description: 'Understand driver information and assignment management.'
    },
    {
      icon: '📍',
      title: 'Shipment Tracking',
      description: 'Learn about shipment movement and tracking events.'
    },
    {
      icon: '🏢',
      title: 'Hub Management',
      description: 'Explore logistics locations and distribution centres.'
    },
    {
      icon: '🔔',
      title: 'Alerts & Notifications',
      description: 'Understand notifications and operational alerts.'
    },
    {
      icon: '📊',
      title: 'Analytics & Reports',
      description: 'Learn how to interpret logistics performance reports.'
    }
  ];

}