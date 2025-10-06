/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mancoqueuearray;

/**
 *
 * @author User
 */
public class EmployeeQueue {
    private Employee[] queue;
    private int front;
    private int rear;
    private int size;

    public EmployeeQueue(int capacity) {
        queue = new Employee[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public boolean isFull() {
        return size == queue.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void enqueue(Employee emp) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        rear = (rear + 1) % queue.length;
        queue[rear] = emp;
        size++;
    }

    public Employee dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;
        }
        Employee emp = queue[front];
        front = (front + 1) % queue.length;
        size--;
        return emp;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Queue contents:");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % queue.length;
            System.out.println(queue[index]);
        }
    }
}
