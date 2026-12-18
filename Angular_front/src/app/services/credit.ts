import { Injectable } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CreditRequest, DashboardStatistics } from '../../model/credit.model';
import { HttpClient, HttpParams } from "@angular/common/http";
import { Observable } from "rxjs";

@Injectable({
  providedIn: 'root',
})
export class CreditService {


  private apiUrl = 'http://localhost:8088/api/credits';

  constructor(private http: HttpClient) {}

  createCreditRequest(
    amount: number,
    duration: number,
    clientId: string,
    channel: string
  ): Observable<CreditRequest> {

    const params = new HttpParams()
      .set('amount', amount.toString())
      .set('duration', duration.toString())
      .set('clientId', clientId)
      .set('channel', channel);

    return this.http.post<CreditRequest>(
      this.apiUrl,
      null,
      { params }
    );
  }


// Récupérer les demandes d'un client
  getCreditRequestsByClientId(
    clientId: string
  ): Observable<CreditRequest[]> {

    return this.http.get<CreditRequest[]>(
      `${this.apiUrl}/client/${clientId}`
    );

  }

  getAllCreditRequests(): Observable<CreditRequest[]> {
    return this.http.get<CreditRequest[]>(this.apiUrl);
  }

  makeDecision(
    reference: string,
    status: string,
    motif: string
  ): Observable<CreditRequest> {

    const params = new HttpParams()
      .set('status', status)
      .set('motif', motif);

    return this.http.put<CreditRequest>(
      `${this.apiUrl}/${reference}/decision`,
      null,
      { params }
    );
  }


  getDashboardStatistics(
    startDate?: string,
    endDate?: string
  ): Observable<DashboardStatistics> {

    let params = new HttpParams();

    if (startDate && endDate) {
      params = params
        .set('startDate', startDate)
        .set('endDate', endDate);
    }

    return this.http.get<DashboardStatistics>(
      `${this.apiUrl}/dashboard`,
      { params }
    );
  }

}
