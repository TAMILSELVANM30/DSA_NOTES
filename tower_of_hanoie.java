class Main{
public static void towerofHenoi(int n,String s,String d,String h){
    if (n==0){
        return ;
    }
    towerofHenoi(n-1,s,h,d);
    System.out.println("move a disc from "+s+" to "+d);
    towerofHenoi(n-1,h,d,s);
}
public static void main(String[] args){
    towerofHenoi(2,"source","destination","helper");
}
    
}