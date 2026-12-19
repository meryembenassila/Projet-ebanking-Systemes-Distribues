import { Component } from '@angular/core';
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
export class ConseillerLayout {}
