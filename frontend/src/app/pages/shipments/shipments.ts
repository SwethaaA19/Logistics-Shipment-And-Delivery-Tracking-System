import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LogisticsApi } from '../../services/logistics-api';

@Component({
  selector: 'app-shipments',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './shipments.html',
  styleUrl: './shipments.css'
})
export class Shipments implements OnInit {

  shipments: any[] = [];
  customers: any[] = [];
  hubs: any[] = [];
  drivers: any[] = [];

  showForm = false;
  editingShipmentId: number | null = null;
  errorMessage = '';

  searchText = '';
  selectedStatus = '';

  selectedDrivers: { [key: number]: number | null } = {};

  shipmentForm: any = {};

  constructor(
  private api: LogisticsApi,
  private cdr: ChangeDetectorRef
) {}

  ngOnInit(): void {
    this.loadShipments();
    this.loadFormOptions();
  }

  getToday(): string {
    const date = new Date();
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${year}-${month}-${day}`;
  }

  resetForm(): void {
    this.shipmentForm = {
      trackingNumber: '',
      customerId: null,
      originHubId: null,
      destinationAddress: '',
      destinationCity: '',
      createdDate: this.getToday(),
      expectedDeliveryDate: '',
      shipmentStatus: 'CREATED',
      weight: null
    };
  }

  loadShipments(): void {
  this.api.getShipments().subscribe({
    next: (data) => {
      this.shipments = data;
      this.errorMessage = '';
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load shipments. Check that the backend is running.';
      this.cdr.detectChanges();
    }
  });
}

  loadFormOptions(): void {
  this.api.getCustomers().subscribe({
    next: (data) => {
      this.customers = data;
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load customers.';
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

  this.api.getDrivers().subscribe({
    next: (data) => {
      this.drivers = data;
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load drivers.';
      this.cdr.detectChanges();
    }
  });
}

  openAddForm(): void {
    this.editingShipmentId = null;
    this.resetForm();
    this.showForm = true;
  }

  openEditForm(shipment: any): void {
    this.editingShipmentId = shipment.shipmentId;

    this.shipmentForm = {
      trackingNumber: shipment.trackingNumber,
      customerId: shipment.customer?.customerId,
      originHubId: shipment.originHub?.hubId,
      destinationAddress: shipment.destinationAddress,
      destinationCity: shipment.destinationCity,
      createdDate: shipment.createdDate?.slice(0, 10),
      expectedDeliveryDate: shipment.expectedDeliveryDate?.slice(0, 10),
      shipmentStatus: shipment.shipmentStatus,
      weight: shipment.weight
    };

    this.showForm = true;
  }

  closeForm(): void {
    this.showForm = false;
    this.editingShipmentId = null;
  }

  saveShipment(): void {
    this.errorMessage = '';

    const data: any = {
      trackingNumber: this.shipmentForm.trackingNumber,
      customer: {
        customerId: Number(this.shipmentForm.customerId)
      },
      originHub: {
        hubId: Number(this.shipmentForm.originHubId)
      },
      destinationAddress: this.shipmentForm.destinationAddress,
      destinationCity: this.shipmentForm.destinationCity,
      createdDate: this.shipmentForm.createdDate,
      expectedDeliveryDate: this.shipmentForm.expectedDeliveryDate,
      shipmentStatus: this.shipmentForm.shipmentStatus,
      weight: Number(this.shipmentForm.weight)
    };

    if (this.editingShipmentId) {
      const existing = this.shipments.find(
        s => s.shipmentId === this.editingShipmentId
      );

      if (existing?.driver?.driverId) {
        data.driver = { driverId: existing.driver.driverId };
      }
    }

    const request = this.editingShipmentId
      ? this.api.updateShipment(this.editingShipmentId, data)
      : this.api.createShipment(data);

    request.subscribe({
      next: () => {
        this.closeForm();
        this.loadShipments();
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not save shipment. Check the entered details.';
      }
    });
  }

  deleteShipment(id: number): void {
    if (!confirm('Are you sure you want to delete this shipment?')) {
      return;
    }

    this.api.deleteShipment(id).subscribe({
      next: () => this.loadShipments(),
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not delete shipment.';
      }
    });
  }

  assignDriver(shipmentId: number): void {
    const driverId = this.selectedDrivers[shipmentId];

    if (!driverId) {
      this.errorMessage = 'Please select a driver first.';
      return;
    }

    this.api.assignDriver(shipmentId, driverId).subscribe({
      next: () => {
        this.errorMessage = '';
        this.loadShipments();
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not assign driver.';
      }
    });
  }

  get filteredShipments(): any[] {
    return this.shipments.filter(shipment => {
      const search = this.searchText.toLowerCase();

      const matchesSearch =
        !search ||
        shipment.trackingNumber?.toLowerCase().includes(search) ||
        shipment.customer?.name?.toLowerCase().includes(search) ||
        shipment.destinationCity?.toLowerCase().includes(search) ||
        String(shipment.shipmentId).includes(search);

      const matchesStatus =
        !this.selectedStatus ||
        shipment.shipmentStatus === this.selectedStatus;

      return matchesSearch && matchesStatus;
    });
  }

  get inTransitCount(): number {
    return this.shipments.filter(
      s => s.shipmentStatus === 'IN_TRANSIT'
    ).length;
  }

  get pendingCount(): number {
    return this.shipments.filter(
      s => s.shipmentStatus === 'CREATED'
    ).length;
  }

  get deliveredCount(): number {
    return this.shipments.filter(
      s => s.shipmentStatus === 'DELIVERED'
    ).length;
  }
}
