import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet],
  template: `
    <div class="container">
      <h1>Employee Task Manager</h1>
      <router-outlet></router-outlet>
    </div>
  `,
  styles: [`
    .container { padding: 20px; font-family: Arial; }
  `]
})
export class AppComponent {}
