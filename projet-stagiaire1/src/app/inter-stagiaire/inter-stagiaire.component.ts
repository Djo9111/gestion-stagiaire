import { Component } from '@angular/core';
import {NavigationEnd, Router} from "@angular/router";

@Component({
  selector: 'app-inter-stagiaire',
  templateUrl: './inter-stagiaire.component.html',
  styleUrl: './inter-stagiaire.component.css'
})
export class InterStagiaireComponent {

  isHome = false;
  constructor(private router: Router) {
    this.router.events.subscribe(e => {
      if (e instanceof NavigationEnd) {
        this.isHome = e.urlAfterRedirects === '/interStagiaire';
      }
    });
  }

}
