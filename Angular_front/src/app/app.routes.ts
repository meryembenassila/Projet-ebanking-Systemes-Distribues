import { Routes } from '@angular/router';

import { Accounts } from './accounts/accounts';
import { BotUi } from './bot-ui/bot-ui';
import { CreditRequestComponent } from './credit-request/credit-request';
import { MyRequests } from './my-requests/my-requests';
import { AllRequests } from './all-requests/all-requests';
import { DashboardConseiller } from './dashboard-conseiller/dashboard-conseiller';

import { ClientLayout } from './client-layout/client-layout';
import { ConseillerLayout } from './conseiller-layout/conseiller-layout';
import { TelegramLink } from './telegram-link/telegram-link';

import { AuthGuard } from './guards/auth-guard';
import { NotificationListComponent } from './notifications/components/notification-list/notification-list';

export const routes: Routes = [
  // Espace Client
  {
    path: 'client',
    component: ClientLayout,
    canActivate: [AuthGuard],
    data: { roles: ['CLIENT'] },
    children: [
      { path: 'credits/new', component: CreditRequestComponent },
      { path: 'my-requests', component: MyRequests },
      { path: 'bot', component: BotUi },
      { path: 'telegram', component: TelegramLink },
      { path: 'notifications', component: NotificationListComponent },
      { path: '', redirectTo: 'credits/new', pathMatch: 'full' },
    ],
  },

  // Espace Conseiller
  {
    path: 'conseiller',
    component: ConseillerLayout,
    canActivate: [AuthGuard],
    data: { roles: ['CONSEILLER'] },
    children: [
      { path: 'dashboard', component: DashboardConseiller },
      { path: 'requests', component: AllRequests },
      { path: 'accounts', component: Accounts },
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
    ],
  },

  // Route par défaut : AuthGuard redirige selon le rôle
  {
    path: '',
    pathMatch: 'full',
    canActivate: [AuthGuard],
    data: { redirectByRole: true },
    children: [],
  },

  // Route inconnue
  { path: '**', redirectTo: '' },
];
