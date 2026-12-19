import { Component } from '@angular/core';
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


}
