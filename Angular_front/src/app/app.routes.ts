import { Routes } from '@angular/router';
import {Accounts} from './accounts/accounts';
import {BotUi} from './bot-ui/bot-ui';
import {CreditRequestComponent} from './credit-request/credit-request';
import {MyRequests} from './my-requests/my-requests';


export const routes: Routes = [
  {path : "accounts", component : Accounts},
  {path : "bot", component : BotUi},
  {
    path: 'credits/new',
    component: CreditRequestComponent
  },
  {
    path: 'my-requests',
    component: MyRequests
  }
];
