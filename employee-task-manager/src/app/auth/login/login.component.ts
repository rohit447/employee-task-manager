import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, CommonModule],
  template: `
    <h2>Login</h2>
    <form (ngSubmit)="onLogin()">
      <label>Username</label>
      <input type="text" [(ngModel)]="username" name="username" /><br />

      <label>Password</label>
      <input type="password" [(ngModel)]="password" name="password" /><br />

      <button type="submit">Login</button>
    </form>
  `,
})
export class LoginComponent {
  username = '';
  password = '';

  constructor(private auth: AuthService, private router: Router) {}

  onLogin() {
    this.auth.login(this.username, this.password).subscribe({
      next: (res) => {
        console.log('Login Success', res);
        // ✅ Save token (if backend sends one)
        localStorage.setItem('token', res.token);
        // ✅ Redirect after login
        this.router.navigate(['/employees']);
      },
      error: (err) => {
        console.error('Login Failed', err);
        alert('Login Failed! Please check username/password.');
      }
    });
  }
}
