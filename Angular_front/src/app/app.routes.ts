import { Routes } from '@angular/router';

import { Accounts } from './accounts/accounts';
import { BotUi } from './bot-ui/bot-ui';
import { CreditRequestComponent } from './credit-request/credit-request';
import { MyRequests } from './my-requests/my-requests';
import { AllRequests } from './all-requests/all-requests';
import { DashboardConseiller } from './dashboard-conseiller/dashboard-conseiller';

import { ClientLayout } from './client-layout/client-layout';
import { ConseillerLayout } from './conseiller-layout/conseiller-layout';
import {TelegramLink} from './telegram-link/telegram-link';

export const routes: Routes = [

  // Espace Client
  {
    path: 'client',
    component: ClientLayout,
    children: [

      {
        path: 'credits/new',
        component: CreditRequestComponent
      },

      {
        path: 'my-requests',
        component: MyRequests
      },

      {
        path: 'bot',
        component: BotUi
      },
      {
        path: 'telegram',
        component: TelegramLink
      },


      {
        path: '',
        redirectTo: 'credits/new',
        pathMatch: 'full'
      }

    ]
  },

  // Espace Conseiller
  {
    path: 'conseiller',
    component: ConseillerLayout,
    children: [

      {
        path: 'dashboard',
        component: DashboardConseiller
      },

      {
        path: 'requests',
        component: AllRequests
      },

      {
        path: 'accounts',
        component: Accounts
      },

      {
        path: '',
        redirectTo: 'dashboard',
        pathMatch: 'full'
      }

    ]
  },

  // Route par défaut
  {
    path: '',
    redirectTo: 'client',
    pathMatch: 'full'
  },

  // Route inconnue
  {
    path: '**',
    redirectTo: 'client'
  }

];
