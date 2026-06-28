import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatMenuModule } from '@angular/material/menu';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule,
    MatToolbarModule,
    MatButtonModule,
    MatIconModule,
    MatMenuModule,
  ],
  template: `
    <mat-toolbar color="primary" class="navbar">
      <span class="logo">📊 Contabilidad App</span>
      <span class="spacer"></span>

      <!-- Menú según rol -->
      <ng-container *ngIf="authService.getCurrentUser() as user">
        <!-- ADMIN -->
        <ng-container *ngIf="user.rol === 'ADMIN'">
          <a mat-button routerLink="/admin/clientes">
            <mat-icon>people</mat-icon> Clientes
          </a>
          <a mat-button routerLink="/admin/facturas">
            <mat-icon>receipt</mat-icon> Facturas
          </a>
          <a mat-button routerLink="/admin/cobros">
            <mat-icon>payments</mat-icon> Cobros
          </a>
        </ng-container>

        <!-- CONTADOR -->
        <ng-container *ngIf="user.rol === 'CONTADOR'">
          <a mat-button routerLink="/contador/revision">
            <mat-icon>fact_check</mat-icon> Revisar Comprobantes
          </a>
        </ng-container>

        <!-- USUARIO -->
        <ng-container *ngIf="user.rol === 'USUARIO'">
          <a mat-button routerLink="/portal/perfil">
            <mat-icon>account_circle</mat-icon> Mi Perfil
          </a>
          <a mat-button routerLink="/portal/mis-facturas">
            <mat-icon>receipt_long</mat-icon> Mis Facturas
          </a>
          <a mat-button routerLink="/portal/subir-comprobante">
            <mat-icon>upload_file</mat-icon> Subir Comprobante
          </a>
        </ng-container>

        <!-- Usuario y Logout -->
        <button mat-button [matMenuTriggerFor]="menu" class="user-menu">
          <mat-icon>account_circle</mat-icon>
          {{ user.email }}
          <mat-icon>arrow_drop_down</mat-icon>
        </button>
        <mat-menu #menu="matMenu">
          <button mat-menu-item (click)="logout()">
            <mat-icon>logout</mat-icon> Cerrar Sesión
          </button>
        </mat-menu>
      </ng-container>
    </mat-toolbar>
  `,
  styles: [`
    .navbar {
      display: flex;
      align-items: center;
      padding: 0 20px;
      box-shadow: 0 2px 5px rgba(0,0,0,0.2);
      position: sticky;
      top: 0;
      z-index: 1000;
    }
    .logo {
      font-weight: 500;
      font-size: 1.2rem;
      margin-right: 30px;
    }
    .spacer {
      flex: 1 1 auto;
    }
    a[mat-button] {
      color: white;
      margin: 0 5px;
    }
    a[mat-button]:hover {
      background: rgba(255,255,255,0.1);
    }
    .user-menu {
      color: white;
      margin-left: 10px;
    }
    .user-menu:hover {
      background: rgba(255,255,255,0.1);
    }
    mat-icon {
      margin-right: 5px;
    }
  `]
})
export class NavbarComponent {
  authService = inject(AuthService);

  logout() {
    this.authService.logout();
    window.location.href = '/login';
  }
}
