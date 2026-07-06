
import java.util.*;
class Main {
    int top;
    int[] arr;
    public Stack(int n){
        arr=new int[n];
        top=-1;
    public void push(int a {
        if (top!=arr.length){
            top++;
            arr[top]=a
        }else{
            System.out.println("Stack size is full");

        }
        
    }
    public int peek(){
        if (top!=arr.length)
            return arr[top]
        else
            return -1;


    }
    public void pop(){
        if (top==-1){
            System.out.println("cannot delete from empty")
        }else{
            top--;
            
        }
    }
    public int size(){
        return top+1;

    }
    public boolean isEmpty(){
         return(top==-1);
    }

}
public class Main() {
    
}