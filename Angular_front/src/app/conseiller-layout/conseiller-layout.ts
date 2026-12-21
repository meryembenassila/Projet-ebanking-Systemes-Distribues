import { Component, signal } from '@angular/core';
import { KeycloakService } from 'keycloak-angular';
import {
  RouterOutlet,
  RouterLink,
  RouterLinkActive
} from '@angular/router';
@Component({
  selector: 'app-conseiller-layout',
  imports: [ RouterOutlet,
    RouterLink,
    RouterLinkActive],
  templateUrl: './conseiller-layout.html',
  styleUrl: './conseiller-layout.css',
})
export class ConseillerLayout {
  username = signal('');

  constructor(private keycloak: KeycloakService) {
  }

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
  }
}
