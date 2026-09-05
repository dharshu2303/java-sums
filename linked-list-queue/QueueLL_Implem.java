import java.util.*;
class Node{
    int data;
    Node next;
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class Queue{
    Node front;
    Node rear;
    
    void enqueue(int data){
        Node newNode=new Node(data);
        
        if(front==null){
            front=newNode;
            rear=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;
    }
    
    int dequeue(){
        if(front==null){
            return -1;
        }
        int value=front.data;
        front=front.next;
        if(front==null){
            rear=null;
        }
        return value;
        
    }
    
    int peek(){
        if(front==null){
            System.out.println("queue empty");
            return -1;
        }
        
        return front.data;
        
    }
    void display(){
        if(front==null){
            return;
        }
        Node current=front;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
    
    public boolean isEmpty(){
        return front==null;
    }
}
public class QueueLL_Implem{
    public static void main(String... args){
        Queue q=new Queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("display");
        q.display();
        System.out.println("peek"+q.peek());
        q.enqueue(40);
        System.out.println("dequeu element:"+q.dequeue());
        System.out.println(q.isEmpty());
        System.out.println("final");
        q.display();
    
    }
}