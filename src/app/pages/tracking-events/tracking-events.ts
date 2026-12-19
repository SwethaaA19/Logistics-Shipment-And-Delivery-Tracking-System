import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LogisticsApi } from '../../services/logistics-api';

@Component({
  selector: 'app-tracking-events',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './tracking-events.html',
  styleUrl: './tracking-events.css'
})
export class TrackingEvents implements OnInit {

  events: any[] = [];
  shipments: any[] = [];
  hubs: any[] = [];

  showForm = false;
  errorMessage = '';

  searchText = '';
  selectedStatus = '';

  eventForm: any = {};

  constructor(
  private api: LogisticsApi,
  private cdr: ChangeDetectorRef
) {}

  ngOnInit(): void {
    this.loadEvents();
    this.loadFormOptions();
    this.resetForm();
  }

  getCurrentDateTime(): string {
    const date = new Date();
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');

    return `${year}-${month}-${day}T${hours}:${minutes}`;
  }

  resetForm(): void {
    this.eventForm = {
      shipmentId: null,
      hubId: null,
      eventDateTime: this.getCurrentDateTime(),
      eventStatus: 'PICKED_UP',
      remarks: '',
      updatedBy: ''
    };
  }

  loadEvents(): void {
  this.api.getTrackingEvents().subscribe({
    next: (data) => {
      this.events = data;
      this.errorMessage = '';
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load tracking events. Check that the backend is running.';
      this.cdr.detectChanges();
    }
  });
}

  loadFormOptions(): void {
  this.api.getShipments().subscribe({
    next: (data) => {
      this.shipments = data;
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load shipments.';
      this.cdr.detectChanges();
    }
  });

  this.api.getHubs().subscribe({
    next: (data) => {
      this.hubs = data;
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load hubs.';
      this.cdr.detectChanges();
    }
  });
}

  openAddForm(): void {
    this.resetForm();
    this.showForm = true;
  }

  closeForm(): void {
    this.showForm = false;
  }

  saveEvent(): void {
    this.errorMessage = '';

    const data = {
      shipment: {
        shipmentId: Number(this.eventForm.shipmentId)
      },
      hub: this.eventForm.hubId
        ? { hubId: Number(this.eventForm.hubId) }
        : null,
      eventDateTime: this.eventForm.eventDateTime,
      eventStatus: this.eventForm.eventStatus,
      remarks: this.eventForm.remarks,
      updatedBy: this.eventForm.updatedBy
    };

    this.api.createTrackingEvent(data).subscribe({
      next: () => {
        this.closeForm();
        this.loadEvents();
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not save tracking event. Check the entered details.';
      }
    });
  }

  deleteEvent(id: number): void {
    if (!confirm('Are you sure you want to delete this tracking event?')) {
      return;
    }

    this.api.deleteTrackingEvent(id).subscribe({
      next: () => this.loadEvents(),
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not delete tracking event.';
      }
    });
  }

  get filteredEvents(): any[] {
    return this.events.filter(event => {
      const search = this.searchText.toLowerCase();

      const matchesSearch =
        !search ||
        event.shipment?.trackingNumber?.toLowerCase().includes(search) ||
        String(event.shipment?.shipmentId).includes(search) ||
        event.remarks?.toLowerCase().includes(search);

      const matchesStatus =
        !this.selectedStatus ||
        event.eventStatus === this.selectedStatus;

      return matchesSearch && matchesStatus;
    });
  }

  get inTransitCount(): number {
    return this.events.filter(
      e => e.eventStatus === 'IN_TRANSIT'
    ).length;
  }

  get pickedUpCount(): number {
    return this.events.filter(
      e => e.eventStatus === 'PICKED_UP'
    ).length;
  }

  get deliveredCount(): number {
    return this.events.filter(
      e => e.eventStatus === 'DELIVERED'
    ).length;
  }
}
