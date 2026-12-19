
import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

const API_URL = 'http://localhost:8080/api';

@Injectable({
  providedIn: 'root'
})
export class LogisticsApi {

  constructor(private http: HttpClient) {}

  // CUSTOMER APIs

  getCustomers(): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/customers`);
  }

  createCustomer(data: any): Observable<any> {
    return this.http.post(`${API_URL}/customers`, data);
  }

  updateCustomer(id: number, data: any): Observable<any> {
    return this.http.put(`${API_URL}/customers/${id}`, data);
  }

  deleteCustomer(id: number): Observable<any> {
    return this.http.delete(`${API_URL}/customers/${id}`);
  }


  // DRIVER APIs

  getDrivers(): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/drivers`);
  }

  createDriver(data: any): Observable<any> {
    return this.http.post(`${API_URL}/drivers`, data);
  }

  updateDriver(id: number, data: any): Observable<any> {
    return this.http.put(`${API_URL}/drivers/${id}`, data);
  }

  deleteDriver(id: number): Observable<any> {
    return this.http.delete(`${API_URL}/drivers/${id}`);
  }


  // HUB APIs

  getHubs(): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/hubs`);
  }

  createHub(data: any): Observable<any> {
    return this.http.post(`${API_URL}/hubs`, data);
  }

  updateHub(id: number, data: any): Observable<any> {
    return this.http.put(`${API_URL}/hubs/${id}`, data);
  }

  deleteHub(id: number): Observable<any> {
    return this.http.delete(`${API_URL}/hubs/${id}`);
  }


  // SHIPMENT APIs

  getShipments(): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/shipments`);
  }

  createShipment(data: any): Observable<any> {
    return this.http.post(`${API_URL}/shipments`, data);
  }

  updateShipment(id: number, data: any): Observable<any> {
    return this.http.put(`${API_URL}/shipments/${id}`, data);
  }

  deleteShipment(id: number): Observable<any> {
    return this.http.delete(`${API_URL}/shipments/${id}`);
  }

  getShipmentByTrackingNumber(trackingNumber: string): Observable<any> {
    return this.http.get(
      `${API_URL}/shipments/tracking/${trackingNumber}`
    );
  }

  getShipmentTimeline(trackingNumber: string): Observable<any[]> {
    return this.http.get<any[]>(
      `${API_URL}/shipments/tracking/${trackingNumber}/timeline`
    );
  }

  assignDriver(shipmentId: number, driverId: number): Observable<any> {
    return this.http.put(
      `${API_URL}/shipments/${shipmentId}/assign-driver/${driverId}`,
      {}
    );
  }


  // TRACKING EVENT APIs

  getTrackingEvents(): Observable<any[]> {
    return this.http.get<any[]>(`${API_URL}/tracking-events`);
  }

  getEventsByShipment(shipmentId: number): Observable<any[]> {
    return this.http.get<any[]>(
      `${API_URL}/tracking-events/shipment/${shipmentId}`
    );
  }

  createTrackingEvent(data: any): Observable<any> {
    return this.http.post(`${API_URL}/tracking-events`, data);
  }

  updateTrackingEvent(id: number, data: any): Observable<any> {
    return this.http.put(`${API_URL}/tracking-events/${id}`, data);
  }

  deleteTrackingEvent(id: number): Observable<any> {
    return this.http.delete(`${API_URL}/tracking-events/${id}`);
  }


  // DASHBOARD API

  getDashboardSummary(): Observable<any> {
    return this.http.get(`${API_URL}/dashboard/summary`);
  }
}
