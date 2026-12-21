import {
  ApplicationConfig,
  APP_INITIALIZER,
  PLATFORM_ID,
  provideBrowserGlobalErrorListeners,
} from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { provideRouter } from '@angular/router';
import {
  HTTP_INTERCEPTORS,
  provideHttpClient,
  withInterceptors,
  withInterceptorsFromDi,
} from '@angular/common/http';
import { provideMarkdown } from 'ngx-markdown';
import { KeycloakBearerInterceptor, KeycloakService } from 'keycloak-angular';

import { routes } from './app.routes';
import { loadingInterceptorInterceptor } from './interceptors/loading-interceptor-interceptor';

// initialise Keycloak dans Angular
function initializeKeycloak(keycloak: KeycloakService, platformId: object) {
  return () =>
    isPlatformBrowser(platformId)
      ? keycloak.init({
        config: {
          url: 'http://localhost:8080',
          realm: 'glsid-realme-enset',
          clientId: 'app-test',
        },
        initOptions: {
          onLoad: 'check-sso',
          silentCheckSsoRedirectUri: window.location.origin + '/assets/silent-check-sso.html',
        },
      })
      : Promise.resolve(true); // côté serveur (SSR) : on ne fait rien
}

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes),
    provideMarkdown(), // pour utiliser le markdown installé via npm

    // intercepteur fonctionnel (loading) + intercepteurs à base de classe (Keycloak)
    provideHttpClient(
      withInterceptors([loadingInterceptorInterceptor]),
      withInterceptorsFromDi()
    ),

    // --- Keycloak ---
    KeycloakService,
    {
      provide: APP_INITIALIZER,
      useFactory: initializeKeycloak,
      multi: true,
      deps: [KeycloakService, PLATFORM_ID],
    },
    {
      provide: HTTP_INTERCEPTORS,
      useClass: KeycloakBearerInterceptor,
      multi: true,
    },
  ],
};
