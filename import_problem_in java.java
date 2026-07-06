import java.util.*;
class TrieNode{
    TrieNode[] child = new TrieNode[26];
    boolean EOW=false;
}       
public class Main
{
    public static void insert(TrieNode root, String str){
        TrieNode temp = root;
        for (int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if (temp.child[c-'a']==null)
                temp.child[c-'a']= new TrieNode();
            temp =temp.child[c-'a'];
        }
        temp.EOW=true;  
    }
    public static boolean search(TrieNode root, String str) {
        TrieNode temp = root;
        for (int i = 0; i < str.length(); i++) {
            int index = str.charAt(i) - 'a';
            if (temp.child[index] == null)
                return false;
            temp = temp.child[index];
        }
        return temp.EOW;
    }
public static void main(String[] args) {
TrieNode root = new TrieNode();
insert(root,"apple");
insert(root,"apply");
insert(root,"application");
insert(root,"app");
System.out.println(search(root,"apple"));
}
}
// print all words that start with given prefix
// public static void printWords(TrieNode root, String prefix)

