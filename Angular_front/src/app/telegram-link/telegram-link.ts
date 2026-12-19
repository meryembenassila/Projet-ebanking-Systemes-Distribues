import { Component, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TelegramService } from '../services/telegram';

@Component({
  selector: 'app-telegram-link',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './telegram-link.html',
  styleUrl: './telegram-link.css',
})
export class TelegramLink {

  clientId = '1';

  loading = false;
  telegramUrl = '';
  errorMessage = '';

  constructor(
    private telegramService: TelegramService,
    private cdr: ChangeDetectorRef
  ) {}

  generateLink(): void {

    this.loading = true;
    this.errorMessage = '';
    this.telegramUrl = '';

    this.telegramService.generateLinkToken(this.clientId)
      .subscribe({

        next: (response) => {


            this.telegramUrl = `https://t.me/EbankMiryBot?start=${response.token}`;

          this.loading = false;
          this.cdr.detectChanges();
        },

        error: (error) => {

          console.error(error);

          this.errorMessage =
            'Erreur lors de la génération du lien';

          this.loading = false;
          this.cdr.detectChanges();
        }
      });
  }
}
