import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { LogisticsApi } from '../../services/logistics-api';

@Component({
  selector: 'app-customers',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './customers.html',
  styleUrl: './customers.css'
})
export class Customers implements OnInit {

  customers: any[] = [];

  showForm = false;
  editingCustomerId: number | null = null;
  errorMessage = '';

  customerForm: any = {
    customerCode: '',
    name: '',
    phone: '',
    email: '',
    customerType: 'INDIVIDUAL'
  };

  constructor(
  private api: LogisticsApi,
  private cdr: ChangeDetectorRef
) {}

  ngOnInit(): void {
    this.loadCustomers();
  }

  loadCustomers(): void {
  this.api.getCustomers().subscribe({
    next: (data) => {
      this.customers = data;
      this.errorMessage = '';
      this.cdr.detectChanges();
    },
    error: () => {
      this.errorMessage = 'Could not load customers. Check that the backend is running.';
      this.cdr.detectChanges();
    }
  });
}

  openAddForm(): void {
    this.editingCustomerId = null;
    this.customerForm = {
      customerCode: '',
      name: '',
      phone: '',
      email: '',
      customerType: 'INDIVIDUAL'
    };
    this.showForm = true;
  }

  openEditForm(customer: any): void {
    this.editingCustomerId = customer.customerId;
    this.customerForm = { ...customer };
    this.showForm = true;
  }

  closeForm(): void {
    this.showForm = false;
    this.editingCustomerId = null;
  }

  saveCustomer(): void {
    this.errorMessage = '';

    const request = this.editingCustomerId
      ? this.api.updateCustomer(this.editingCustomerId, this.customerForm)
      : this.api.createCustomer(this.customerForm);

    request.subscribe({
      next: () => {
        this.closeForm();
        this.loadCustomers();
      },
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not save customer. Check the entered details.';
      }
    });
  }

  deleteCustomer(id: number): void {
    if (!confirm('Are you sure you want to delete this customer?')) {
      return;
    }

    this.api.deleteCustomer(id).subscribe({
      next: () => this.loadCustomers(),
      error: (error) => {
        this.errorMessage =
          error.error?.message || 'Could not delete customer.';
      }
    });
  }


  searchText = '';
  selectedType = '';

  countByType(type: string): number {
    return this.customers.filter(
      customer => customer.customerType === type
    ).length;
  }

  get filteredCustomers(): any[] {
    return this.customers.filter(customer => {
      const matchesSearch =
        !this.searchText ||
        customer.name?.toLowerCase().includes(this.searchText.toLowerCase()) ||
        customer.email?.toLowerCase().includes(this.searchText.toLowerCase()) ||
        String(customer.customerId).includes(this.searchText);

      const matchesType =
        !this.selectedType ||
        customer.customerType === this.selectedType;

      return matchesSearch && matchesType;
    });
  }

}
