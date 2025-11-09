import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { AuthService } from '../../services/auth.service';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="container">
      <h2>Register</h2>
      <form (ngSubmit)="onRegister()">
        <label>Username:</label>
        <input type="text" [(ngModel)]="username" name="username" required />

        <label>Password:</label>
        <input type="password" [(ngModel)]="password" name="password" required />

        <button type="submit">Register</button>
      </form>
      <p>Already have an account? <a routerLink="/login">Login</a></p>
      <p *ngIf="message" style="color: green">{{ message }}</p>
      <p *ngIf="error" style="color: red">{{ error }}</p>
    </div>
  `,
  styles: [`
    .container {
      width: 300px;
      margin: 100px auto;
      padding: 20px;
      border: 1px solid #ddd;
      border-radius: 8px;
      text-align: center;
    }
    input, button {
      width: 100%;
      margin-top: 10px;
      padding: 8px;
    }
  `]
})
export class RegisterComponent {
  username = '';
  password = '';
  message = '';
  error = '';

  constructor(private authService: AuthService, private router: Router) {}

  onRegister() {
    this.authService.register(this.username, this.password).subscribe({
      next: () => {
        this.message = 'Registration successful! Redirecting to login...';
        this.error = '';
        setTimeout(() => this.router.navigate(['/login']), 1500);
      },
      error: (err) => {
        console.error('Registration error:', err);
        this.error = 'Registration failed. Try another username.';
        this.message = '';
      }
    });
  }
}
