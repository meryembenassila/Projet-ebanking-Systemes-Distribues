
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { CreditRequest } from '../../model/credit.model';
import { CreditService } from '../services/credit';

@Component({
  selector: 'app-all-requests',
  imports: [CommonModule, FormsModule],
  templateUrl: './all-requests.html',
  styleUrl: './all-requests.css'
})
export class AllRequests implements OnInit {

  requests: CreditRequest[] = [];

  loading = false;
  errorMessage = '';

  // Gestion des modals
  selectedRequest: CreditRequest | null = null;

  selectedAction: 'ACCEPTER' | 'REFUSER' | null = null;

  refusalMotif = '';

  // Éviter plusieurs décisions simultanées
  processingReference: string | null = null;

  constructor(
    private creditService: CreditService,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    this.loadAllRequests();
  }

  // Charger toutes les demandes
  loadAllRequests(): void {

    this.loading = true;
    this.errorMessage = '';

    this.creditService.getAllCreditRequests().subscribe({

      next: (data) => {
        this.requests = data;
        this.loading = false;
        this.cdr.detectChanges();
      },

      error: (error) => {
        console.error(error);

        this.errorMessage =
          'Impossible de récupérer les demandes de crédit.';

        this.loading = false;
        this.cdr.detectChanges();
      }

    });
  }

  // Statistiques

  get pendingRequests(): number {
    return this.requests.filter(
      request => request.status === 'EN_ATTENTE'
    ).length;
  }

  get acceptedRequests(): number {
    return this.requests.filter(
      request => request.status === 'ACCEPTEE'
    ).length;
  }

  get refusedRequests(): number {
    return this.requests.filter(
      request => request.status === 'REFUSEE'
    ).length;
  }

  // Couleur du statut
  getStatusClass(status?: string): string {

    switch (status) {

      case 'EN_ATTENTE':
        return 'bg-warning-subtle text-warning-emphasis';

      case 'ACCEPTEE':
        return 'bg-success-subtle text-success-emphasis';

      case 'REFUSEE':
        return 'bg-danger-subtle text-danger-emphasis';

      default:
        return 'bg-secondary-subtle text-secondary-emphasis';
    }
  }

  // Ouvrir la modal d'acceptation
  openAcceptModal(request: CreditRequest): void {

    this.selectedRequest = request;
    this.selectedAction = 'ACCEPTER';
  }

  // Ouvrir la modal de refus
  openRefusalModal(request: CreditRequest): void {

    this.selectedRequest = request;
    this.selectedAction = 'REFUSER';
    this.refusalMotif = '';
  }

  // Fermer la modal
  closeModal(): void {

    this.selectedRequest = null;
    this.selectedAction = null;
    this.refusalMotif = '';
    this.cdr.detectChanges();
  }

  // Accepter une demande
  acceptRequest(): void {

    if (
      !this.selectedRequest ||
      !this.selectedRequest.reference ||
      this.processingReference
    ) {
      return;
    }

    const reference = this.selectedRequest.reference;

    this.processingReference = reference;

    this.creditService.makeDecision(
      reference,
      'ACCEPTEE',
      'Demande acceptée'
    ).subscribe({

      next: (updatedRequest) => {

        this.updateRequestInList(updatedRequest);

        this.processingReference = null;

        this.closeModal();
      },

      error: (error) => {

        console.error(error);

        this.processingReference = null;

        this.cdr.detectChanges();

        alert('Erreur lors de l’acceptation de la demande.');
      }

    });
  }

  // Refuser une demande
  refuseRequest(): void {

    if (
      !this.selectedRequest ||
      !this.selectedRequest.reference ||
      !this.refusalMotif.trim() ||
      this.processingReference
    ) {
      return;
    }

    const reference = this.selectedRequest.reference;

    this.processingReference = reference;

    this.creditService.makeDecision(
      reference,
      'REFUSEE',
      this.refusalMotif.trim()
    ).subscribe({

      next: (updatedRequest) => {

        this.updateRequestInList(updatedRequest);

        this.processingReference = null;

        this.closeModal();
      },

      error: (error) => {

        console.error(error);

        this.processingReference = null;

        this.cdr.detectChanges();

        alert('Erreur lors du refus de la demande.');
      }

    });
  }

  // Mettre à jour la demande dans le tableau
  updateRequestInList(updatedRequest: CreditRequest): void {

    this.requests = this.requests.map(request =>
      request.reference === updatedRequest.reference
        ? updatedRequest
        : request
    );

    this.cdr.detectChanges();
  }

}
