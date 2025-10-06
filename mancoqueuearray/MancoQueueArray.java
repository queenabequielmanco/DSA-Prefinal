/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mancoqueuearray;

/**
 *
 * @author User
 */
public class MancoQueueArray {
    public static void main(String[] args) {
        
        EmployeeQueue eq = new EmployeeQueue(5);

        eq.enqueue(new Employee("Abe", 101,5000));
        eq.enqueue(new Employee("Angel", 102,2000));
        eq.enqueue(new Employee("Charlie", 103,1000));

        eq.display();

        System.out.println("Dequeued: " + eq.dequeue());
        eq.display();
    }
}

        
    
    


   
   