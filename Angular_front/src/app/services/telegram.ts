import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';


export interface TelegramLinkResponse {
  token: string;
  expiresAt: string;
}

@Injectable({
  providedIn: 'root'
})
export class TelegramService {

  private apiUrl = 'http://localhost:8088/credits/telegram';

  constructor(private http: HttpClient) {}

  generateLinkToken(clientId: string): Observable<TelegramLinkResponse> {

    return this.http.post<TelegramLinkResponse>(
      `${this.apiUrl}/link-token`,
      { clientId }
    );
  }
}
