import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LogisticsApi } from '../../services/logistics-api';

@Component({
  selector: 'app-hubs',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './hubs.html',
  styleUrl: './hubs.css'
})
export class Hubs implements OnInit {

  hubs: any[] = [];

  showForm = false;
  editingHubId: number | null = null;
  errorMessage = '';

  searchText = '';

  hubForm: any = {
    hubCode: '',
    hubName: '',
    city: '',
    address: '',
    contactNumber: ''
  };

  constructor(
  private api: LogisticsApi,
  private cdr: ChangeDetectorRef
) {}

  ngOnInit(): void {
    this.loadHubs();
  }

  loadHubs(): void {
  this.api.getHubs().subscribe({
    next: (data) => {
      this.hubs = data;
      this.errorMessage = '';
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load hubs. Check that the backend is running.';
      this.cdr.detectChanges();
    }
  });
}

  openAddForm(): void {
    this.editingHubId = null;

    this.hubForm = {
      hubCode: '',
      hubName: '',
      city: '',
      address: '',
      contactNumber: ''
    };

    this.showForm = true;
  }

  openEditForm(hub: any): void {
    this.editingHubId = hub.hubId;
    this.hubForm = { ...hub };
    this.showForm = true;
  }

  closeForm(): void {
    this.showForm = false;
    this.editingHubId = null;
  }

  saveHub(): void {
    this.errorMessage = '';

    const request = this.editingHubId
      ? this.api.updateHub(this.editingHubId, this.hubForm)
      : this.api.createHub(this.hubForm);

    request.subscribe({
      next: () => {
        this.closeForm();
        this.loadHubs();
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not save hub. Check the entered details.';
      }
    });
  }

  deleteHub(id: number): void {
    if (!confirm('Are you sure you want to delete this hub?')) {
      return;
    }

    this.api.deleteHub(id).subscribe({
      next: () => this.loadHubs(),
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not delete hub.';
      }
    });
  }

  get filteredHubs(): any[] {
    return this.hubs.filter(hub => {
      const search = this.searchText.toLowerCase();

      return (
        !search ||
        hub.hubName?.toLowerCase().includes(search) ||
        hub.hubCode?.toLowerCase().includes(search) ||
        hub.city?.toLowerCase().includes(search) ||
        String(hub.hubId).includes(search)
      );
    });
  }

  get citiesCovered(): number {
    return new Set(
      this.hubs.map(hub => hub.city).filter(Boolean)
    ).size;
  }

  get hubsWithContact(): number {
    return this.hubs.filter(hub => hub.contactNumber).length;
  }
}
