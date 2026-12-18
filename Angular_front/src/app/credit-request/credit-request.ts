
import {ChangeDetectorRef, Component} from '@angular/core';
import { CommonModule } from '@angular/common';
import {FormBuilder, FormGroup, Validators,ReactiveFormsModule } from "@angular/forms";
import { CreditService } from "../services/credit";

import { CreditRequest } from "../../model/credit.model";

@Component({
  selector: 'app-credit-request',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule

  ],
  templateUrl: './credit-request.html',
  styleUrl: './credit-request.css',
})
export class CreditRequestComponent  {
  creditForm: FormGroup;

  showConfirmation = false;
  loading = false;

  creditResponse?: CreditRequest;
  errorMessage = '';

  // Identifiant fictif pour les premiers tests.
  // Il sera remplacé par l'identité du client connecté avec Keycloak.
  clientId = '1';

  constructor(
    private fb: FormBuilder,
    private creditService: CreditService,
    private cdr: ChangeDetectorRef
  ) {

    this.creditForm = this.fb.group({
      amount: [
        null,
        [
          Validators.required,
          Validators.min(1)
        ]
      ],

      duration: [
        null,
        [
          Validators.required,
          Validators.min(1),
          Validators.max(360)
        ]
      ]
    });

  }

  // Première étape : vérifier les informations
  verifyRequest() {

    if (this.creditForm.invalid) {
      this.creditForm.markAllAsTouched();
      return;
    }

    this.showConfirmation = true;
  }

  // Deuxième étape : confirmer et envoyer au backend
  confirmRequest() {

    if (this.creditForm.invalid) {
      return;
    }

    const amount = this.creditForm.value.amount;
    const duration = this.creditForm.value.duration;

    this.loading = true;
    this.errorMessage = '';

    this.creditService.createCreditRequest(
      amount,
      duration,
      this.clientId,
      'ANGULAR'
    ).subscribe({

      next: (response) => {
        this.creditResponse = response;
        this.loading = false;
        this.showConfirmation = false;
        this.creditForm.reset();
        this.cdr.detectChanges();
      },

      error: (error) => {
        console.error(error);

        this.errorMessage =
          error.error?.message ||
          'Une erreur est survenue lors de la création de votre demande.';

        this.loading = false;
      }

    });

  }

  // Retour à la saisie
  cancelConfirmation() {
    this.showConfirmation = false;
  }

  // Nouvelle demande
  newRequest() {
    this.creditResponse = undefined;
    this.errorMessage = '';
    this.creditForm.reset();
  }

}



