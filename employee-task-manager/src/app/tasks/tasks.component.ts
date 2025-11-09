import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { TaskService } from '../services/task.service';

@Component({
  selector: 'app-tasks',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <h2>Tasks</h2>

    <form (ngSubmit)="addTask()">
      <input type="text" placeholder="Title" [(ngModel)]="title" name="title" />
      <input type="text" placeholder="Description" [(ngModel)]="description" name="description" />
      <input type="text" placeholder="Status" [(ngModel)]="status" name="status" />
      <input type="number" placeholder="Employee ID" [(ngModel)]="employeeId" name="employeeId" />
      <button type="submit">Add Task</button>
    </form>

    <hr />
    <ul>
      <li *ngFor="let t of tasks">
        {{ t.title }} - {{ t.status }} (Emp ID: {{ t.employeeId }})
        <button (click)="deleteTask(t.id)">Delete</button>
      </li>
    </ul>
  `
})
export class TasksComponent implements OnInit {
  tasks: any[] = [];
  title = '';
  description = '';
  status = '';
  employeeId: number | null = null;

  constructor(private service: TaskService) {}

  ngOnInit() {
    this.loadTasks();
  }

  loadTasks() {
    this.service.getAll().subscribe({
      next: (res) => this.tasks = res,
      error: (err) => console.error('Failed to load', err)
    });
  }

  addTask() {
    const newTask = {
      title: this.title,
      description: this.description,
      status: this.status,
      employee: { id: this.employeeId }
    };
    this.service.create(newTask).subscribe({
      next: () => {
        this.loadTasks();
        this.title = this.description = this.status = '';
        this.employeeId = null;
      },
      error: (err) => alert('Error adding task')
    });
  }

  deleteTask(id: number) {
    this.service.delete(id).subscribe({
      next: () => this.loadTasks(),
      error: (err) => alert('Delete failed')
    });
  }
}
