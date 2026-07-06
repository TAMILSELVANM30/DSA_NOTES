import java.util.*;
//import java.util.Queue;
public class Queue{
public static void main(String[] args) {
    Queue<Integer> queue = new LinkedList<>();
    queue.offer(1);   
    queue.offer(2);
    queue.offer(3);
    queue.offer(4);
    queue.offer(5);//enqueue elements
    System.out.println("Initial Queue: " + queue);//print initial queue
    int size = queue.size();
    System.out.println("Size of Queue: " + size);//print size of queue
    int removedElement = queue.poll(); //dequeue element    
    System.out.println("Removed Element: " + removedElement);//print removed element
    System.out.println("Queue after Dequeue: " + queue);//print queue after dequeue  

    }

}                