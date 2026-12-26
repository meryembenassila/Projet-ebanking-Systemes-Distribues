import { Injectable } from '@angular/core';
import {
  ActivatedRouteSnapshot,
  Router,
  RouterStateSnapshot
} from '@angular/router';
import { KeycloakAuthGuard, KeycloakService } from 'keycloak-angular';

@Injectable({
  providedIn: 'root',
})
export class AuthGuard extends KeycloakAuthGuard {
  constructor(
    protected override readonly router: Router,
    protected readonly keycloak: KeycloakService,
  ) {
    super(router, keycloak);
  }

  public async isAccessAllowed(route: ActivatedRouteSnapshot, state: RouterStateSnapshot) {
    if (!this.authenticated) {
      await this.keycloak.login({
        redirectUri: window.location.origin + state.url,
      });
      return false;
    }

    // route par défaut : orienter selon le rôle
    if (route.data['redirectByRole']) {
      return this.router.parseUrl(this.roles.includes('CONSEILLER') ? '/conseiller' : '/client');
    }

    const requiredRoles = route.data['roles'];
    if (!Array.isArray(requiredRoles) || requiredRoles.length === 0) {
      return true;
    }

    // mauvais espace : retour vers '/', qui redirige selon le rôle
    return requiredRoles.every((role) => this.roles.includes(role)) || this.router.parseUrl('/');
  }
}
