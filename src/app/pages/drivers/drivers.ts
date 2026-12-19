import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LogisticsApi } from '../../services/logistics-api';

@Component({
  selector: 'app-drivers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './drivers.html',
  styleUrl: './drivers.css'
})
export class Drivers implements OnInit {

  drivers: any[] = [];

  showForm = false;
  editingDriverId: number | null = null;
  errorMessage = '';

  searchText = '';
  selectedStatus = '';

  driverForm: any = {
    driverCode: '',
    fullName: '',
    phone: '',
    licenceNumber: '',
    availabilityStatus: ''
  };

  constructor(
  private api: LogisticsApi,
  private cdr: ChangeDetectorRef
) {}

  ngOnInit(): void {
    this.loadDrivers();
  }

  loadDrivers(): void {
  this.api.getDrivers().subscribe({
    next: (data) => {
      this.drivers = data;
      this.errorMessage = '';
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load drivers. Check that the backend is running.';
      this.cdr.detectChanges();
    }
  });
}

  openAddForm(): void {
    this.editingDriverId = null;

    this.driverForm = {
      driverCode: '',
      fullName: '',
      phone: '',
      licenceNumber: '',
      availabilityStatus: ''
    };

    this.showForm = true;
  }

  openEditForm(driver: any): void {
    this.editingDriverId = driver.driverId;
    this.driverForm = { ...driver };
    this.showForm = true;
  }

  closeForm(): void {
    this.showForm = false;
    this.editingDriverId = null;
  }

  saveDriver(): void {
    this.errorMessage = '';

    const request = this.editingDriverId
      ? this.api.updateDriver(this.editingDriverId, this.driverForm)
      : this.api.createDriver(this.driverForm);

    request.subscribe({
      next: () => {
        this.closeForm();
        this.loadDrivers();
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not save driver. Check the entered details.';
      }
    });
  }

  deleteDriver(id: number): void {
    if (!confirm('Are you sure you want to delete this driver?')) {
      return;
    }

    this.api.deleteDriver(id).subscribe({
      next: () => this.loadDrivers(),
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not delete driver.';
      }
    });
  }

  get filteredDrivers(): any[] {
    return this.drivers.filter(driver => {
      const search = this.searchText.toLowerCase();

      const matchesSearch =
        !search ||
        driver.fullName?.toLowerCase().includes(search) ||
        driver.driverCode?.toLowerCase().includes(search) ||
        String(driver.driverId).includes(search);

      const matchesStatus =
        !this.selectedStatus ||
        driver.availabilityStatus === this.selectedStatus;

      return matchesSearch && matchesStatus;
    });
  }

  get driversWithLicence(): number {
    return this.drivers.filter(driver => driver.licenceNumber).length;
  }

  get driversWithPhone(): number {
    return this.drivers.filter(driver => driver.phone).length;
  }
}
