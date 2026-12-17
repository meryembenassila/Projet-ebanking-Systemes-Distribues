import {ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CreditRequest } from "../../model/credit.model";
import { CreditService } from "../services/credit";
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { finalize } from 'rxjs';
@Component({
  selector: 'app-my-requests',
  imports: [
    CommonModule,
    RouterLink
  ],
  templateUrl: './my-requests.html',
  styleUrl: './my-requests.css',
})
export class MyRequests implements OnInit {

  requests: CreditRequest[] = [];

  loading = false;
  errorMessage = '';

  // Identifiant temporaire en attendant Keycloak
  clientId = '1';

  constructor(
    private creditService: CreditService,
    private cdr: ChangeDetectorRef
  ) {}
  ngOnInit(): void {
    this.loadMyRequests();
  }

  // Charger les demandes du client


  loadMyRequests(): void {

    this.loading = true;
    this.errorMessage = '';

    console.log('Début');

    this.creditService
      .getCreditRequestsByClientId(this.clientId)
      .subscribe({

        next: (data) => {

          this.requests = data;
          this.loading = false;

          this.cdr.detectChanges();

          console.log(this.requests);
        },

        error: (error) => {

          this.errorMessage =
            'Impossible de récupérer vos demandes de crédit.';

          this.loading = false;

          this.cdr.detectChanges();
        }

      });

  }



  // Déterminer la couleur du badge selon le statut
  getStatusClass(status?: string): string {
    switch (status) {
      case 'EN_ATTENTE':
        return 'bg-light text-dark border';

      case 'ACCEPTEE':
        return 'bg-success-subtle text-success-emphasis';

      case 'REFUSEE':
        return 'bg-danger-subtle text-danger-emphasis';

      default:
        return 'bg-light text-secondary border';
    }
  }

}
