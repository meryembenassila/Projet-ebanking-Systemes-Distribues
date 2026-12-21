import { Component, signal } from '@angular/core';
import { KeycloakService } from 'keycloak-angular';
import {
  RouterOutlet,
  RouterLink,
  RouterLinkActive
} from '@angular/router';
import {TelegramService} from '../services/telegram';
@Component({
  selector: 'app-client-layout',
  imports: [ RouterOutlet,
    RouterLink,
    RouterLinkActive],
  templateUrl: './client-layout.html',
  styleUrl: './client-layout.css',
})
export class ClientLayout {
  username = signal('');

  constructor(private keycloak: KeycloakService) {}

  async ngOnInit() {
    if (await this.keycloak.isLoggedIn()) {
      const profile = await this.keycloak.loadUserProfile();
      this.username.set(
        [profile.firstName, profile.lastName].filter(Boolean).join(' ')
        || profile.username
        || ''
      );
    }
  }

  logout() {
    this.keycloak.logout(window.location.origin);
  }}
