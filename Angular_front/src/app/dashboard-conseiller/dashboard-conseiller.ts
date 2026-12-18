
import { Component,ChangeDetectorRef, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DashboardStatistics } from "../../model/credit.model";
import { CreditService } from "../services/credit";


@Component({
  selector: 'app-dashboard-conseiller',
  imports: [CommonModule, FormsModule],
  templateUrl: './dashboard-conseiller.html',
  styleUrl: './dashboard-conseiller.css'
})
export class DashboardConseiller implements OnInit {

  // Statistiques
  statistics: DashboardStatistics = {
    pendingRequests: 0,
    acceptedRequests: 0,
    refusedRequests: 0,
    averageDecisionTimeDays: 0
  };

  // Filtre de période
  startDate = '';
  endDate = '';

  loading = false;
  errorMessage = '';

  constructor(
    private creditService: CreditService,
    private cdr: ChangeDetectorRef

  ) {}

  ngOnInit(): void {
    this.loadDashboard();
  }

  // Charger les statistiques
  loadDashboard(): void {

    this.loading = true;
    this.errorMessage = '';

    this.creditService.getDashboardStatistics(
      this.startDate || undefined,
      this.endDate || undefined
    ).subscribe({

      next: (data) => {

        this.statistics = data;
        this.loading = false;
        this.cdr.detectChanges();

      },

      error: (error) => {

        console.error(error);

        this.errorMessage =
          'Impossible de charger les statistiques.';

        this.loading = false;

      }

    });
  }

  // Appliquer le filtre
  applyFilter(): void {

    if (!this.startDate || !this.endDate) {
      this.errorMessage =
        'Veuillez sélectionner les deux dates.';
      return;
    }

    if (this.endDate < this.startDate) {
      this.errorMessage =
        'La date de fin doit être supérieure à la date de début.';
      return;
    }

    this.loadDashboard();
  }

  // Réinitialiser le filtre
  resetFilter(): void {

    this.startDate = '';
    this.endDate = '';

    this.loadDashboard();
  }

}
