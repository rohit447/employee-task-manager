import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { EmployeeService } from '../services/employee.service';

@Component({
  selector: 'app-employees',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <h2>Employees</h2>

    <form (ngSubmit)="addEmployee()">
      <input type="text" placeholder="Name" [(ngModel)]="name" name="name" />
      <input type="text" placeholder="Email" [(ngModel)]="email" name="email" />
      <input type="text" placeholder="Role" [(ngModel)]="role" name="role" />
      <button type="submit">Add</button>
    </form>

    <hr />
    <ul>
      <li *ngFor="let e of employees">
        {{ e.name }} ({{ e.role }}) — {{ e.email }}
        <button (click)="deleteEmployee(e.id)">Delete</button>
      </li>
    </ul>
  `
})
export class EmployeesComponent implements OnInit {
  employees: any[] = [];
  name = '';
  email = '';
  role = '';

  constructor(private service: EmployeeService) {}

  ngOnInit() {
    this.loadEmployees();
  }

  loadEmployees() {
    this.service.getAll().subscribe({
      next: (res) => this.employees = res,
      error: (err) => console.error('Failed to load', err)
    });
  }

  addEmployee() {
    const newEmp = { name: this.name, email: this.email, role: this.role };
    this.service.create(newEmp).subscribe({
      next: () => {
        this.loadEmployees();
        this.name = this.email = this.role = '';
      },
      error: (err) => alert('Error adding employee')
    });
  }

  deleteEmployee(id: number) {
    this.service.delete(id).subscribe({
      next: () => this.loadEmployees(),
      error: (err) => alert('Delete failed')
    });
  }
}
